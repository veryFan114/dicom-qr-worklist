package com.dicom.worklist.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dicom.worklist.entity.MwlItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * Modality Worklist Item Mapper
 */
@Mapper
public interface MwlItemMapper extends BaseMapper<MwlItem> {
}
