package com.dicom.worklist.controller;

import com.dicom.worklist.dicom.MwlScpService;
import com.dicom.worklist.entity.MwlItem;
import com.dicom.worklist.service.MwlItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * MWL REST Controller
 * Provides HTTP API for MWL management
 */
@Slf4j
@RestController
@RequestMapping("/api/mwl")
public class MwlController {

    @Autowired
    private MwlItemService mwlItemService;

    @Autowired
    private MwlScpService mwlScpService;

    /**
     * Query MWL items
     */
    @GetMapping("/items")
    public ResponseEntity<List<MwlItem>> queryMwlItems(
            @RequestParam(required = false) String patientId,
            @RequestParam(required = false) String accessionNumber,
            @RequestParam(required = false) String modality,
            @RequestParam(required = false) String stationAeTitle,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        List<MwlItem> items = mwlItemService.queryMwlItems(
                patientId, accessionNumber, modality, stationAeTitle, startDate, endDate);
        return ResponseEntity.ok(items);
    }

    /**
     * Get MWL item by ID
     */
    @GetMapping("/items/{id}")
    public ResponseEntity<MwlItem> getMwlItem(@PathVariable Long id) {
        MwlItem item = mwlItemService.getById(id);
        if (item == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(item);
    }

    /**
     * Create MWL item
     */
    @PostMapping("/items")
    public ResponseEntity<Map<String, Object>> createMwlItem(@RequestBody MwlItem item) {
        Map<String, Object> result = new HashMap<>();

        // Generate SOP Instance UID if not provided
        if (item.getSopInstanceUid() == null || item.getSopInstanceUid().isEmpty()) {
            item.setSopInstanceUid(UUID.randomUUID().toString());
        }

        boolean success = mwlItemService.saveMwlItem(item);
        result.put("success", success);
        result.put("message", success ? "MWL item created successfully" : "Failed to create MWL item");

        if (success) {
            result.put("data", item);
        }

        return ResponseEntity.ok(result);
    }

    /**
     * Update MWL item
     */
    @PutMapping("/items/{id}")
    public ResponseEntity<Map<String, Object>> updateMwlItem(
            @PathVariable Long id,
            @RequestBody MwlItem item) {
        Map<String, Object> result = new HashMap<>();
        item.setId(id);

        boolean success = mwlItemService.updateMwlItem(item);
        result.put("success", success);
        result.put("message", success ? "MWL item updated successfully" : "Failed to update MWL item");

        if (success) {
            result.put("data", item);
        }

        return ResponseEntity.ok(result);
    }

    /**
     * Delete MWL item (logical delete)
     */
    @DeleteMapping("/items/{id}")
    public ResponseEntity<Map<String, Object>> deleteMwlItem(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = mwlItemService.deleteMwlItem(id);
        result.put("success", success);
        result.put("message", success ? "MWL item deleted successfully" : "Failed to delete MWL item");
        return ResponseEntity.ok(result);
    }

    /**
     * Get DICOM SCP status
     */
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        Map<String, Object> result = new HashMap<>();
        result.put("running", mwlScpService.isRunning());
        result.put("timestamp", new Date());
        return ResponseEntity.ok(result);
    }

    /**
     * Start DICOM SCP
     */
    @PostMapping("/start")
    public ResponseEntity<Map<String, Object>> startServer() {
        Map<String, Object> result = new HashMap<>();
        try {
            mwlScpService.startServer();
            result.put("success", true);
            result.put("message", "DICOM MWL SCP started successfully");
        } catch (Exception e) {
            log.error("Failed to start DICOM SCP", e);
            result.put("success", false);
            result.put("message", "Failed to start DICOM SCP: " + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }

    /**
     * Stop DICOM SCP
     */
    @PostMapping("/stop")
    public ResponseEntity<Map<String, Object>> stopServer() {
        Map<String, Object> result = new HashMap<>();
        try {
            mwlScpService.stopServer();
            result.put("success", true);
            result.put("message", "DICOM MWL SCP stopped successfully");
        } catch (Exception e) {
            log.error("Failed to stop DICOM SCP", e);
            result.put("success", false);
            result.put("message", "Failed to stop DICOM SCP: " + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }
}
