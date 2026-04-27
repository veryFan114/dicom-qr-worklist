package com.dicom.worklist.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dicom.worklist.entity.MwlItem;

import java.util.List;

/**
 * Modality Worklist Service Interface
 */
public interface MwlItemService extends IService<MwlItem> {

    /**
     * Query MWL items with filtering conditions
     */
    List<MwlItem> queryMwlItems(String patientId, String accessionNumber, String modality,
                                 String scheduledStationAeTitle, String startDate, String endDate);

    /**
     * Query MWL items by Scheduled Station AE Title and date range
     */
    List<MwlItem> queryByStationAndDate(String stationAeTitle, String startDate, String endDate);

    /**
     * Save MWL item
     */
    boolean saveMwlItem(MwlItem mwlItem);

    /**
     * Update MWL item
     */
    boolean updateMwlItem(MwlItem mwlItem);

    /**
     * Delete MWL item (logical delete)
     */
    boolean deleteMwlItem(Long id);
}
