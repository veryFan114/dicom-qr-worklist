package com.dicom.worklist.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UidGenerator Test
 */
class UidGeneratorTest {

    @Test
    void testGenerateUid() {
        String uid = UidGenerator.generateUid();
        assertNotNull(uid);
        assertTrue(UidGenerator.isValidUid(uid));
        assertTrue(uid.startsWith("1.2.826.0.1.3680043.9.7433"));
    }

    @Test
    void testGenerateSopInstanceUid() {
        String uid1 = UidGenerator.generateSopInstanceUid();
        String uid2 = UidGenerator.generateSopInstanceUid();
        assertNotEquals(uid1, uid2);
    }

    @Test
    void testIsValidUid() {
        assertTrue(UidGenerator.isValidUid("1.2.826.0.1.3680043.9.7433"));
        assertFalse(UidGenerator.isValidUid(null));
        assertFalse(UidGenerator.isValidUid(""));
        assertFalse(UidGenerator.isValidUid("invalid-uid"));
    }
}
