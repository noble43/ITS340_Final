package DBUtils;

/**
 * Session
 * Stores globally accessible session data
 *  for the currently selected patient.
 * Allows forms to share patient ID
 * ITS 340
 * @author jamesnoble
 */
public class Session {

    // Global selected patient ID
    public static int currentPatientID = -1;

    // Store selected patient
    public static String currentPatientName = "";
}
