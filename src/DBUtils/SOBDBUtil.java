package DBUtils;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 * SOBDBUtil
 * Handles database operations related to the 
 *  Shortness Of Breath (SOB) table including:
 *   Retrieving, Inserting, Updating, and Deleting SOB records
 * ITS 340
 * @author jamesnoble
 */
public class SOBDBUtil {

    // getSOBByPatient
    // Retrieves all non-deleted SOB records for a specific patient
    // RETURNS a DefaultTableModel for the JTable to display
    public static DefaultTableModel getSOBByPatient(Connection conn, int patientID) throws SQLException {

        String query = "SELECT SOBID, SOBDate, SOBTime, ShortnessOfBreath, SeverityLevel, MoreShortThanYesterday "
                + "FROM ShortnessOfBreath WHERE PatientID = ? AND Deleted = FALSE ORDER BY SOBDate DESC";

        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setInt(1, patientID);

        ResultSet rs = stmt.executeQuery();

        String[] columns = {"SOBID", "Date", "Time", "SOB", "Severity", "More Than Yesterday"};

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        while (rs.next()) {
            
            Object severityObj = rs.getObject("SeverityLevel");
            String severity = (severityObj == null) ? "" : severityObj.toString();

            Object[] row = {
                rs.getInt("SOBID"),
                rs.getDate("SOBDate"),
                rs.getTime("SOBTime"),
                rs.getBoolean("ShortnessOfBreath"),
                severity,
                rs.getBoolean("MoreShortThanYesterday")
            };

            model.addRow(row);
        }

        return model;
    }
    
    // manageSOB
    // Executes INSERT, UPDATE, or DELETE operations
    //  using the ManageSOB stored procedure
    // INSERT returns new SOBID
    // UPDATE/DELETE returns -1
    public static int manageSOB(Connection conn,
            String action,
            Integer sobID,
            Integer patientID,
            Date sobDate,
            Time sobTime,
            Boolean sob,
            String severity,
            Boolean more) throws SQLException {

        CallableStatement stmt = conn.prepareCall("{CALL ManageSOB(?, ?, ?, ?, ?, ?, ?, ?)}");

        // ACTION
        stmt.setString(1, action);

        // SOBID
        if (sobID == null) {
            stmt.setNull(2, Types.INTEGER);
        } else {
            stmt.setInt(2, sobID);
        }

        // PATIENT ID
        if (patientID == null) {
            stmt.setNull(3, Types.INTEGER);
        } else {
            stmt.setInt(3, patientID);
        }

        // DATE
        if (sobDate == null) {
            stmt.setNull(4, Types.DATE);
        } else {
            stmt.setDate(4, sobDate);
        }

        // TIME
        if (sobTime == null) {
            stmt.setNull(5, Types.TIME);
        } else {
            stmt.setTime(5, sobTime);
        }

        // SOB BOOLEAN → TINYINT
        if (sob == null) {
            stmt.setNull(6, Types.BOOLEAN);
        } else {
            stmt.setBoolean(6, sob);
        }

        stmt.setString(7, severity);

        // MORE THAN YESTERDAY
        if (more == null) {
            stmt.setNull(8, Types.BOOLEAN);
        } else {
            stmt.setBoolean(8, more);
        }

        // INSERT returns SOBID
        if (action.equalsIgnoreCase("INSERT")) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("SOBID");
            }
        } else {
            stmt.execute();
        }

        return -1;
    }
}