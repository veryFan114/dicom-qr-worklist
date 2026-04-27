package com.dicom.worklist.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * DICOM QR Configuration Properties
 */
@Data
@Component
@ConfigurationProperties(prefix = "dicom.qr")
public class DicomQrConfig {

    /**
     * DICOM AE Title
     */
    private String aeTitle = "DICOM_QR_WORKLIST";

    /**
     * Port for receiving DICOM connections
     */
    private int port = 11112;

    /**
     * Connection timeout in milliseconds
     */
    private int connectionTimeout = 30000;

    /**
     * Accept timeout in milliseconds
     */
    private int acceptTimeout = 60000;

    /**
     * Storage path for DICOM files
     */
    private String storagePath = "D:/dicom/worklist/storage";

    /**
     * Maximum PDU length
     */
    private int maxPduLength = 262144;
}
