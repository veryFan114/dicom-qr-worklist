package com.dicom.worklist.util;

import java.util.UUID;

/**
 * DICOM UID Generator
 * Generates unique SOP Instance UIDs
 */
public class UidGenerator {

    private static final String DICOM_UID_PREFIX = "1.2.826.0.1.3680043.9.7433";

    /**
     * Generate unique DICOM UID
     */
    public static String generateUid() {
        return DICOM_UID_PREFIX + "." + System.currentTimeMillis() + "." +
                UUID.randomUUID().toString().replace("-", "").substring(0, 8);
    }

    /**
     * Generate unique SOP Instance UID
     */
    public static String generateSopInstanceUid() {
        return generateUid();
    }

    /**
     * Generate Study Instance UID
     */
    public static String generateStudyInstanceUid() {
        return generateUid();
    }

    /**
     * Validate DICOM UID format
     */
    public static boolean isValidUid(String uid) {
        if (uid == null || uid.isEmpty()) {
            return false;
        }
        return uid.matches("^[0-9.]+$");
    }

    private UidGenerator() {
    }
}
