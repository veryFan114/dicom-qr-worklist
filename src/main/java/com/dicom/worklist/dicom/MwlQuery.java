package com.dicom.worklist.dicom;

import lombok.Data;

/**
 * DICOM MWL Query Parameters
 * Used for C-FIND request filtering
 */
@Data
public class MwlQuery {

    /**
     * Scheduled Station AE Title
     */
    private String scheduledStationAeTitle;

    /**
     * Scheduled Procedure Step Start Date (Range)
     */
    private String scheduledProcedureStepStartDate;

    /**
     * Scheduled Procedure Step End Date (Range)
     */
    private String scheduledProcedureStepEndDate;

    /**
     * Modality
     */
    private String modality;

    /**
     * Patient ID
     */
    private String patientId;

    /**
     * Patient Name
     */
    private String patientName;

    /**
     * Accession Number
     */
    private String accessionNumber;

    /**
     * Requested Procedure ID
     */
    private String requestedProcedureId;
}
