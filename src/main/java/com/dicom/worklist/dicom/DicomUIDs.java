package com.dicom.worklist.dicom;

/**
 * DICOM UID Constants
 * Refer to DICOM Standard Part 5 Data Structures
 */
public class DicomUIDs {

    // Storage SOP Classes
    public static final String CTImageStorage = "1.2.840.10008.5.1.4.1.1.2";
    public static final String MRImageStorage = "1.2.840.10008.5.1.4.1.1.4";
    public static final String EnhancedCTImageStorage = "1.2.840.10008.5.1.4.1.1.2.1";
    public static final String EnhancedMRImageStorage = "1.2.840.10008.5.1.4.1.1.4.1";

    // Query/Retrieve SOP Classes
    public static final String PatientRootQueryRetrieveFind = "1.2.840.10008.5.1.4.1.2.1.1";
    public static final String PatientRootQueryRetrieveMove = "1.2.840.10008.5.1.4.1.2.1.2";
    public static final String PatientRootQueryRetrieveGet = "1.2.840.10008.5.1.4.1.2.1.3";

    public static final String StudyRootQueryRetrieveFind = "1.2.840.10008.5.1.4.1.2.2.1";
    public static final String StudyRootQueryRetrieveMove = "1.2.840.10008.5.1.4.1.2.2.2";
    public static final String StudyRootQueryRetrieveGet = "1.2.840.10008.5.1.4.1.2.2.3";

    // Modality Worklist SOP Class
    public static final String ModalityWorklistInformationModelFind = "1.2.840.10008.5.1.4.31";

    // Verification SOP Class
    public static final String VerificationSOPClass = "1.2.840.10008.1.1";

    // Transfer Syntaxes
    public static final String ImplicitVRLittleEndian = "1.2.840.10008.1.2";
    public static final String ExplicitVRLittleEndian = "1.2.840.10008.1.2.1";
    public static final String ExplicitVRBigEndian = "1.2.840.10008.1.2.4";

    // Well-known SOP Instances
    public static final String VerificationSOPInstance = "1.2.840.10008.1.1.1";

    private DicomUIDs() {
    }
}
