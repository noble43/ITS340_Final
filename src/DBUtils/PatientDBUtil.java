package DBUtils;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.table.DefaultTableModel;

/**
 * PatientDBUtil 
 * Handles database operations related to the //
 *  Patient table including:
 *   Inserting, Updating patients, Deleting, Retrieving, and 
 *   Searching basic patient records
 * ITS 340
 * @author jamesnoble
 */
public class PatientDBUtil {

    // managePatient
    // Executes INSERT, UPDATE, or DELETE operations 
    //  using the ManagePatient stored procedure
    public static void managePatient(Connection conn, String action,
            int patientID, String lastName,
            String firstName, Date dob) throws SQLException {

        CallableStatement stmt = conn.prepareCall("{CALL ManagePatient(?, ?, ?, ?, ?)}");

        stmt.setString(1, action);
        stmt.setInt(2, patientID);
        stmt.setString(3, lastName);
        stmt.setString(4, firstName);
        stmt.setDate(5, dob);

        stmt.execute();
    }
    
    // getAllPatients
    // Retrieves all non-deleted basic patient records
    // Returns a DefaultTableModel for the JTable to display
    public static DefaultTableModel getAllPatients(Connection conn) throws SQLException {

        String query = "SELECT PatientID, PtLastName, PtFirstName, DOB FROM patienttable WHERE Deleted = FALSE";

        PreparedStatement stmt = conn.prepareStatement(query);
        ResultSet rs = stmt.executeQuery();

        String[] columns = {"PID", "Last Name", "First Name", "DOB"};
        DefaultTableModel model = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        while (rs.next()) {
            Timestamp dob = rs.getTimestamp("DOB");
            String formattedDOB = new SimpleDateFormat("yyyy-MM-dd").format(dob);

            Object[] row = {
                rs.getInt("PatientID"),
                rs.getString("PtLastName"),
                rs.getString("PtFirstName"),
                formattedDOB
            };
            model.addRow(row);
        }
        
        return model;
    }

    // searchPatients
    // Searches patient records by last name
    // RETURNS a DefaultTableModel for the JTable to display
    public static DefaultTableModel searchPatients(Connection conn, String lastName) throws SQLException {

        String query = "SELECT PatientID, PtLastName, PtFirstName, DOB FROM patienttable WHERE PtLastName LIKE ? AND Deleted = FALSE";

        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setString(1, "%" + lastName + "%");

        ResultSet rs = stmt.executeQuery();

        String[] columns = {"PID", "Last Name", "First Name", "DOB"};
        DefaultTableModel model = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        while (rs.next()) {
            Timestamp dob = rs.getTimestamp("DOB");
            String formattedDOB = new SimpleDateFormat("yyyy-MM-dd").format(dob);

            Object[] row = {
                rs.getInt("PatientID"),
                rs.getString("PtLastName"),
                rs.getString("PtFirstName"),
                formattedDOB
            };
            model.addRow(row);
        }

        return model;
    }
}
