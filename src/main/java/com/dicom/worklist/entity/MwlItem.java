package com.dicom.worklist.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * Modality Worklist Item Entity
 * Corresponds to DICOM MWL (Modality Worklist) C-FIND RSP
 */
@Data
@TableName("mwl_item")
public class MwlItem implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Primary Key - Auto Increment
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * DICOM SOP Instance UID
     */
    @TableField("sop_instance_uid")
    private String sopInstanceUid;

    /**
     * Scheduled Procedure Step Sequence
     */
    @TableField("scheduled_station_ae_title")
    private String scheduledStationAeTitle;

    @TableField("scheduled_procedure_step_start_date")
    private String scheduledProcedureStepStartDate;

    @TableField("scheduled_procedure_step_start_time")
    private String scheduledProcedureStepStartTime;

    @TableField("scheduled_procedure_step_end_time")
    private String scheduledProcedureStepEndTime;

    @TableField("scheduled_procedure_step_description")
    private String scheduledProcedureStepDescription;

    @TableField("scheduled_procedure_step_location")
    private String scheduledProcedureStepLocation;

    @TableField("scheduled_procedure_step_id")
    private String scheduledProcedureStepId;

    @TableField("modality")
    private String modality;

    @TableField("requested_procedure_id")
    private String requestedProcedureId;

    @TableField("requested_procedure_description")
    private String requestedProcedureDescription;

    @TableField("requested_procedure_priority")
    private String requestedProcedurePriority;

    /**
     * Patient Information
     */
    @TableField("patient_id")
    private String patientId;

    @TableField("patient_name")
    private String patientName;

    @TableField("patient_birth_date")
    private String patientBirthDate;

    @TableField("patient_sex")
    private String patientSex;

    @TableField("patient_age")
    private String patientAge;

    @TableField("patient_weight")
    private Float patientWeight;

    /**
     * Visiting Information
     */
    @TableField("accession_number")
    private String accessionNumber;

    @TableField("referring_physician_name")
    private String referringPhysicianName;

    @TableField("study_instance_uid")
    private String studyInstanceUid;

    /**
     * Order Information
     */
    @TableField("order_number")
    private String orderNumber;

    /**
     * Study Date
     */
    @TableField("study_date")
    private String studyDate;

    @TableField("study_time")
    private String studyTime;

    /**
     * Performing Physician
     */
    @TableField("performing_physician_name")
    private String performingPhysicianName;

    /**
     * Logical deletion flag
     */
    @TableField("deleted")
    @TableLogic
    private Integer deleted;

    /**
     * Creation time
     */
    @TableField("create_time")
    private Date createTime;

    /**
     * Update time
     */
    @TableField("update_time")
    private Date updateTime;
}
