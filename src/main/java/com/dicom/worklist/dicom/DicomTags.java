package com.dicom.worklist.dicom;

/**
 * DICOM Tag Constants
 * Refer to DICOM Standard Part 6 Data Elements
 */
public class DicomTags {

    // Patient Information
    public static final int PatientName = 0x00100010;
    public static final int PatientID = 0x00100020;
    public static final int PatientBirthDate = 0x00100030;
    public static final int PatientSex = 0x00100040;
    public static final int PatientAge = 0x00101010;
    public static final int PatientWeight = 0x00101030;

    // Visit Information
    public static final int AccessionNumber = 0x00080050;
    public static final int ReferringPhysicianName = 0x00080090;
    public static final int StudyInstanceUID = 0x0020000D;
    public static final int StudyDate = 0x00080020;
    public static final int StudyTime = 0x00080030;

    // Scheduled Procedure Information
    public static final int ScheduledProcedureStepStartDate = 0x00400002;
    public static final int ScheduledProcedureStepStartTime = 0x00400003;
    public static final int ScheduledProcedureStepEndTime = 0x00400004;
    public static final int ScheduledProcedureStepDescription = 0x00400007;
    public static final int ScheduledProcedureStepLocation = 0x00400011;
    public static final int ScheduledProcedureStepID = 0x00400009;
    public static final int ScheduledStationAeTitle = 0x00400001;
    public static final int Modality = 0x00080060;

    // Requested Procedure
    public static final int RequestedProcedureID = 0x00401001;
    public static final int RequestedProcedureDescription = 0x00321060;
    public static final int RequestedProcedurePriority = 0x00401003;

    // Order Information
    public static final int OrderNumber = 0x00400050;

    // Performing Physician
    public static final int PerformingPhysicianName = 0x00081050;

    // SOP Common
    public static final int SOPClassUID = 0x00080016;
    public static final int SOPInstanceUID = 0x00080018;

    // Specific Character Set
    public static final int SpecificCharacterSet = 0x00080005;

    private DicomTags() {
    }
}
