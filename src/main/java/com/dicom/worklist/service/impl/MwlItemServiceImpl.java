package com.dicom.worklist.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dicom.worklist.entity.MwlItem;
import com.dicom.worklist.mapper.MwlItemMapper;
import com.dicom.worklist.service.MwlItemService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * Modality Worklist Service Implementation
 */
@Service
public class MwlItemServiceImpl extends ServiceImpl<MwlItemMapper, MwlItem> implements MwlItemService {

    @Override
    public List<MwlItem> queryMwlItems(String patientId, String accessionNumber, String modality,
                                        String scheduledStationAeTitle, String startDate, String endDate) {
        LambdaQueryWrapper<MwlItem> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(patientId)) {
            wrapper.eq(MwlItem::getPatientId, patientId);
        }
        if (StringUtils.hasText(accessionNumber)) {
            wrapper.eq(MwlItem::getAccessionNumber, accessionNumber);
        }
        if (StringUtils.hasText(modality)) {
            wrapper.eq(MwlItem::getModality, modality);
        }
        if (StringUtils.hasText(scheduledStationAeTitle)) {
            wrapper.eq(MwlItem::getScheduledStationAeTitle, scheduledStationAeTitle);
        }
        if (StringUtils.hasText(startDate)) {
            wrapper.ge(MwlItem::getScheduledProcedureStepStartDate, startDate);
        }
        if (StringUtils.hasText(endDate)) {
            wrapper.le(MwlItem::getScheduledProcedureStepStartDate, endDate);
        }

        wrapper.orderByAsc(MwlItem::getScheduledProcedureStepStartDate,
                MwlItem::getScheduledProcedureStepStartTime);

        return this.list(wrapper);
    }

    @Override
    public List<MwlItem> queryByStationAndDate(String stationAeTitle, String startDate, String endDate) {
        LambdaQueryWrapper<MwlItem> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(stationAeTitle)) {
            wrapper.eq(MwlItem::getScheduledStationAeTitle, stationAeTitle);
        }
        if (StringUtils.hasText(startDate)) {
            wrapper.ge(MwlItem::getScheduledProcedureStepStartDate, startDate);
        }
        if (StringUtils.hasText(endDate)) {
            wrapper.le(MwlItem::getScheduledProcedureStepStartDate, endDate);
        }

        wrapper.orderByAsc(MwlItem::getScheduledProcedureStepStartDate,
                MwlItem::getScheduledProcedureStepStartTime);

        return this.list(wrapper);
    }

    @Override
    public boolean saveMwlItem(MwlItem mwlItem) {
        return this.save(mwlItem);
    }

    @Override
    public boolean updateMwlItem(MwlItem mwlItem) {
        return this.updateById(mwlItem);
    }

    @Override
    public boolean deleteMwlItem(Long id) {
        return this.removeById(id);
    }
}
