package DBUtils;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jamesnoble
 */
public class ActivityDBUtil {

    public static DefaultTableModel getActivityByPatient(Connection conn, int patientID) throws SQLException {

        String query
                = "SELECT ActivityToleranceID, ATDate, ATTime, Activity, DecreasedTolerance, ActivityQty "
                + "FROM ActivityTolerance "
                + "WHERE PatientID = ? AND Deleted = FALSE "
                + "ORDER BY ATDate DESC";

        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setInt(1, patientID);

        ResultSet rs = stmt.executeQuery();

        String[] columns = {
            "ID", "Date", "Time", "Activity", "Decreased Tolerance", "Qty"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        while (rs.next()) {
            Object activityObj = rs.getObject("Activity");
            String activity = (activityObj == null) ? "" : activityObj.toString();
            
            Object qtyObj = rs.getObject("ActivityQty");
            int qty = (qtyObj == null) ? 0 : (Integer) qtyObj;

            Object[] row = {
                rs.getInt("ActivityToleranceID"),
                rs.getDate("ATDate"),
                rs.getTime("ATTime"),
                activity,
                rs.getBoolean("DecreasedTolerance"),
                qty
            };

            model.addRow(row);
        }

        return model;
    }

    public static int manageActivity(
            Connection conn,
            String action,
            Integer id,
            Integer patientID,
            Date atDate,
            Time atTime,
            String activity,
            Boolean decreasedTolerance,
            Integer qty
    ) throws SQLException {

        CallableStatement stmt
                = conn.prepareCall("{CALL ManageActivity(?, ?, ?, ?, ?, ?, ?, ?)}");

        // ACTION
        stmt.setString(1, action);

        // ID
        if (id == null) {
            stmt.setNull(2, Types.INTEGER);
        } else {
            stmt.setInt(2, id);
        }

        // PATIENT ID
        if (patientID == null) {
            stmt.setNull(3, Types.INTEGER);
        } else {
            stmt.setInt(3, patientID);
        }

        // DATE
        if (atDate == null) {
            stmt.setNull(4, Types.DATE);
        } else {
            stmt.setDate(4, atDate);
        }

        // TIME
        if (atTime == null) {
            stmt.setNull(5, Types.TIME);
        } else {
            stmt.setTime(5, atTime);
        }

        // ACTIVITY (VARCHAR)
        if (activity == null) {
            stmt.setNull(6, Types.VARCHAR);
        } else {
            stmt.setString(6, activity);
        }

        // BOOLEAN
        if (decreasedTolerance == null) {
            stmt.setNull(7, Types.BOOLEAN);
        } else {
            stmt.setBoolean(7, decreasedTolerance);
        }

        // QTY
        if (qty == null) {
            stmt.setNull(8, Types.INTEGER);
        } else {
            stmt.setInt(8, qty);
        }

        // INSERT RETURN ID
        if (action.equalsIgnoreCase("INSERT")) {

            boolean hasResult = stmt.execute();

            if (hasResult) {
                ResultSet rs = stmt.getResultSet();
                if (rs != null && rs.next()) {
                    return rs.getInt("ActivityToleranceID");
                }
            }

            return -1;

        } else {
            stmt.executeUpdate();
        }

        return -1;
    }
}