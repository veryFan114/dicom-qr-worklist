package com.dicom.worklist.controller;

import com.dicom.worklist.config.DataSourceContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * DataSource Management Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/datasource")
public class DataSourceController {

    /**
     * Switch data source
     */
    @PostMapping("/switch/{dsKey}")
    public ResponseEntity<Map<String, Object>> switchDataSource(@PathVariable String dsKey) {
        Map<String, Object> result = new HashMap<>();

        try {
            switch (dsKey) {
                case "primary":
                    DataSourceContextHolder.usePrimaryDataSource();
                    break;
                case "secondary":
                    DataSourceContextHolder.useSecondaryDataSource();
                    break;
                default:
                    result.put("success", false);
                    result.put("message", "Unknown data source key: " + dsKey);
                    return ResponseEntity.badRequest().body(result);
            }

            result.put("success", true);
            result.put("message", "Switched to " + dsKey + " data source");
            result.put("currentDataSource", dsKey);
        } catch (Exception e) {
            log.error("Failed to switch data source", e);
            result.put("success", false);
            result.put("message", "Failed to switch data source: " + e.getMessage());
        }

        return ResponseEntity.ok(result);
    }

    /**
     * Get current data source
     */
    @GetMapping("/current")
    public ResponseEntity<Map<String, Object>> getCurrentDataSource() {
        Map<String, Object> result = new HashMap<>();
        result.put("currentDataSource", DataSourceContextHolder.getDataSourceKey());
        result.put("dbType", "Oracle");
        return ResponseEntity.ok(result);
    }
}
