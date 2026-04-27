package com.dicom.worklist.service;

import com.dicom.worklist.entity.MwlItem;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * MwlItemService Test
 */
@SpringBootTest
class MwlItemServiceTest {

    @Autowired
    private MwlItemService mwlItemService;

    @Test
    void testSaveMwlItem() {
        MwlItem item = new MwlItem();
        item.setSopInstanceUid(UUID.randomUUID().toString());
        item.setScheduledStationAeTitle("TEST_SCANNER");
        item.setScheduledProcedureStepStartDate("20260427");
        item.setScheduledProcedureStepStartTime("080000");
        item.setModality("CT");
        item.setPatientId("TEST001");
        item.setPatientName("Test^Patient");
        item.setPatientSex("M");

        boolean result = mwlItemService.saveMwlItem(item);
        assertTrue(result);
        assertNotNull(item.getId());
    }

    @Test
    void testQueryMwlItems() {
        List<MwlItem> items = mwlItemService.queryMwlItems(null, null, "CT", null, null, null);
        assertNotNull(items);
    }

    @Test
    void testQueryByStationAndDate() {
        List<MwlItem> items = mwlItemService.queryByStationAndDate("CT_SCANNER01", "20260427", "20260427");
        assertNotNull(items);
    }
}
