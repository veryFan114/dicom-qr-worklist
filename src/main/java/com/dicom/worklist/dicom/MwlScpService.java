package com.dicom.worklist.dicom;

import com.dicom.worklist.config.DicomQrConfig;
import com.dicom.worklist.entity.MwlItem;
import com.dicom.worklist.service.MwlItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;

/**
 * DICOM Modality Worklist Service Class Provider (SCP)
 * Pure Java implementation without external DICOM library
 * Handles incoming C-ECHO and C-FIND requests for MWL
 */
@Slf4j
@Service
public class MwlScpService {

    @Autowired
    private DicomQrConfig dicomQrConfig;

    @Autowired
    private MwlItemService mwlItemService;

    private ServerSocket serverSocket;
    private boolean running = false;
    private ExecutorService executorService;

    @PostConstruct
    public void init() {
        try {
            startServer();
        } catch (Exception e) {
            log.error("Failed to start DICOM MWL SCP", e);
        }
    }

    @PreDestroy
    public void stop() {
        stopServer();
    }

    /**
     * Start DICOM MWL SCP Server
     */
    public void startServer() throws IOException {
        if (running) {
            log.warn("DICOM MWL SCP is already running");
            return;
        }

        log.info("Starting DICOM MWL SCP on port {}", dicomQrConfig.getPort());

        executorService = Executors.newCachedThreadPool();
        serverSocket = new ServerSocket(dicomQrConfig.getPort());
        running = true;

        executorService.submit(this::acceptConnections);

        log.info("DICOM MWL SCP started successfully on port {}", dicomQrConfig.getPort());
    }

    /**
     * Stop DICOM MWL SCP Server
     */
    public void stopServer() {
        running = false;
        if (serverSocket != null && !serverSocket.isClosed()) {
            try {
                serverSocket.close();
            } catch (IOException e) {
                log.error("Error closing server socket", e);
            }
        }
        if (executorService != null) {
            executorService.shutdown();
        }
        log.info("DICOM MWL SCP stopped");
    }

    /**
     * Accept incoming connections
     */
    private void acceptConnections() {
        while (running) {
            try {
                Socket clientSocket = serverSocket.accept();
                clientSocket.setSoTimeout(dicomQrConfig.getConnectionTimeout());
                executorService.submit(() -> handleConnection(clientSocket));
            } catch (IOException e) {
                if (running) {
                    log.error("Error accepting connection", e);
                }
            }
        }
    }

    /**
     * Handle DICOM association
     */
    private void handleConnection(Socket socket) {
        try {
            log.info("Received connection from {}", socket.getInetAddress().getHostAddress());
            DicomAssociation association = new DicomAssociation(socket);
            association.handle();
        } catch (Exception e) {
            log.error("Error handling connection", e);
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                // ignore
            }
        }
    }

    /**
     * Check if server is running
     */
    public boolean isRunning() {
        return running && serverSocket != null && !serverSocket.isClosed();
    }

    /**
     * Inner class to handle DICOM association
     */
    private class DicomAssociation {
        private Socket socket;
        private DataInputStream dataInput;
        private DataOutputStream dataOutput;
        private String callingAeTitle;
        private String calledAeTitle;

        DicomAssociation(Socket socket) throws IOException {
            this.socket = socket;
            this.dataInput = new DataInputStream(socket.getInputStream());
            this.dataOutput = new DataOutputStream(socket.getOutputStream());
        }

        void handle() throws IOException {
            // Read A-ASSOCIATE-RQ PDU
            byte[] pduData = readPDU();
            if (pduData == null) {
                return;
            }

            // Parse association request (simplified)
            Map<String, String> associationInfo = parseAssociateRQ(pduData);
            callingAeTitle = associationInfo.get("callingAeTitle");
            calledAeTitle = associationInfo.get("calledAeTitle");

            log.info("Association request from {} to {} (AE: {} -> {})",
                    callingAeTitle, calledAeTitle, callingAeTitle, calledAeTitle);

            // Send A-ASSOCIATE-AC PDU
            sendAssociateAC();

            // Handle DIMSE messages
            handleDIMSE();
        }

        private byte[] readPDU() throws IOException {
            if (dataInput.available() < 6) {
                return null;
            }
            int length = dataInput.readInt() - 6;
            byte[] data = new byte[length];
            dataInput.readFully(data);
            return data;
        }

        private Map<String, String> parseAssociateRQ(byte[] data) {
            Map<String, String> info = new HashMap<>();
            // Simplified parsing - in production would parse properly
            info.put("calledAeTitle", dicomQrConfig.getAeTitle());
            info.put("callingAeTitle", "CLIENT");
            return info;
        }

        private void sendAssociateAC() throws IOException {
            // Build A-ASSOCIATE-AC PDU
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(baos);

            // Protocol version
            dos.writeShort(1);

            // Reserved
            dos.writeShort(0);

            // Called/Calling AE Title (padded to 16 bytes)
            writeAETitle(dos, dicomQrConfig.getAeTitle());
            writeAETitle(dos, "CLIENT");

            // Application context (simplified)
            byte[] appCtx = DicomUIDs.ModalityWorklistInformationModelFind.getBytes(StandardCharsets.UTF_8);
            dos.writeInt(appCtx.length);
            dos.write(appCtx);

            // Presentation context (simplified)
            dos.writeByte(1); // Presentation context ID
            dos.writeByte(0); // Reserved
            dos.writeByte(0x20); // Result/Reason

            byte[] tsUid = DicomUIDs.ImplicitVRLittleEndian.getBytes(StandardCharsets.UTF_8);
            dos.writeInt(tsUid.length);
            dos.write(tsUid);

            // Write PDU
            byte[] pdu = baos.toByteArray();
            dataOutput.writeByte(0x02); // A-ASSOCIATE-AC
            dataOutput.writeInt(pdu.length + 6);
            dataOutput.write(pdu);
            dataOutput.flush();
        }

        private void writeAETitle(DataOutputStream dos, String aeTitle) throws IOException {
            byte[] bytes = aeTitle.getBytes(StandardCharsets.UTF_8);
            dos.write(bytes);
            for (int i = bytes.length; i < 16; i++) {
                dos.writeByte(0x20);
            }
        }

        private void handleDIMSE() throws IOException {
            while (running) {
                if (dataInput.available() < 6) {
                    Thread.yield();
                    continue;
                }

                int pduType = dataInput.readByte() & 0xFF;
                dataInput.readInt(); // Skip length

                switch (pduType) {
                    case 0x01: // A-RELEASE-RQ
                        sendReleaseRP();
                        return;
                    case 0x04: // A-ABORT
                        return;
                    case 0x03: // P-DATA-TF (DIMSE)
                        handlePData();
                        break;
                    default:
                        log.warn("Unknown PDU type: {}", pduType);
                }
            }
        }

        private void handlePData() throws IOException {
            // Read DIMSE command
            byte[] dimseData = readPDU();
            if (dimseData == null) return;

            // Parse command and determine type
            int commandType = parseCommandType(dimseData);

            switch (commandType) {
                case 0x0030: // C-ECHO-RQ
                    handleCEcho(dimseData);
                    break;
                case 0x0020: // C-FIND-RQ
                    handleCFind(dimseData);
                    break;
                default:
                    log.warn("Unsupported command: {:04X}", commandType);
            }
        }

        private int parseCommandType(byte[] data) {
            // Simplified - would parse DICOM tags properly
            return 0x0030; // Default to C-ECHO
        }

        private void handleCEcho(byte[] data) throws IOException {
            log.info("Received C-ECHO request from {}", callingAeTitle);

            // Send C-ECHO-RSP
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(baos);

            // Command group length
            dos.writeInt(0x00000000);

            // Command data set type (no data set)
            dos.writeShort(0x0101);

            // Write PDU
            byte[] pdu = baos.toByteArray();
            dataOutput.writeByte(0x03); // P-DATA-TF
            dataOutput.writeInt(pdu.length + 6);
            dataOutput.write(pdu);
            dataOutput.flush();

            log.info("C-ECHO response sent");
        }

        private void handleCFind(byte[] data) throws IOException {
            log.info("Received C-FIND request from {}", callingAeTitle);

            // Parse query keys from request
            MwlQuery query = parseMwlQuery(data);

            // Query database
            List<MwlItem> items = mwlItemService.queryMwlItems(
                    query.getPatientId(),
                    query.getAccessionNumber(),
                    query.getModality(),
                    query.getScheduledStationAeTitle(),
                    query.getScheduledProcedureStepStartDate(),
                    query.getScheduledProcedureStepEndDate()
            );

            log.info("Found {} MWL items matching query", items.size());

            // Send matches
            for (MwlItem item : items) {
                sendCFindResponse(item);
            }

            // Send final C-FIND-RSP with status Success (no more matches)
            sendCFindRSP(0xFF00); // Pending - has more matches
        }

        private MwlQuery parseMwlQuery(byte[] data) {
            MwlQuery query = new MwlQuery();
            // Simplified - would parse DICOM tags from data
            return query;
        }

        private void sendCFindResponse(MwlItem item) throws IOException {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(baos);

            // Build response with MWL data set
            byte[] mwlData = buildMwlDataSet(item);

            // Write PDU
            byte[] pdu = baos.toByteArray();
            dataOutput.writeByte(0x03); // P-DATA-TF
            dataOutput.writeInt(pdu.length + 6);
            dataOutput.write(pdu);
            dataOutput.flush();
        }

        private byte[] buildMwlDataSet(MwlItem item) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            // Simplified - would build proper DICOM data set
            return baos.toByteArray();
        }

        private void sendCFindRSP(int status) throws IOException {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(baos);

            // Command group length
            dos.writeInt(0x00000004);
            // Command status
            dos.writeShort(status);

            byte[] pdu = baos.toByteArray();
            dataOutput.writeByte(0x03);
            dataOutput.writeInt(pdu.length + 6);
            dataOutput.write(pdu);
            dataOutput.flush();
        }

        private void sendReleaseRP() throws IOException {
            dataOutput.writeByte(0x06); // A-RELEASE-RP
            dataOutput.writeInt(6);
            dataOutput.writeLong(0);
            dataOutput.flush();
        }
    }
}
