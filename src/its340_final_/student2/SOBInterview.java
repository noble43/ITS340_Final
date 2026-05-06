package its340_final_.student2;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import DBUtils.DBConnection;
import DBUtils.Session;

/**
 *
 * @author jamesnoble
 */
public class SOBInterview extends JFrame {

    // ================= GUI =================
    private JLabel lblQuestion;
    private JButton btnYes, btnNo;
    private JButton btnOK;

    // ================= DB =================
    private Connection conn;
    private int sobId;
    private final int patientId = Session.currentPatientID;

    // ================= TREE =================
    private class Node {

        String question;
        Node yes, no;

        Integer sobValue;
        String severityLevel;
        Boolean moreThanYesterday;

        boolean isEnd;

        Node(String q) {
            question = q;
        }
    }

    private Node root, current;

    public SOBInterview() {
        initDB();
        buildTree();
        initGUI();
        startInterview();
    }

    // ================= DATABASE =================
    private void initDB() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Failed: " + e.getMessage());
        }
    }

    private int createSOBRecord() {
        try {
            String sql = "INSERT INTO shortnessofbreath (PatientID, SOBDate, SOBTime, ShortnessOfBreath, SeverityLevel, MoreShortThanYesterday) "
                    + "VALUES (?, CURDATE(), CURTIME(), 0, 0, 0)";

            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, patientId);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Insert failed: " + e.getMessage());
        }
        return -1;
    }

    private void updateRecord(Integer sobValue, String severity, Boolean moreThanYesterday) {

        try {

            String sql
                    = "UPDATE shortnessofbreath SET "
                    + "ShortnessOfBreath = COALESCE(?, ShortnessOfBreath), "
                    + "SeverityLevel = COALESCE(?, SeverityLevel), "
                    + "MoreShortThanYesterday = COALESCE(?, MoreShortThanYesterday) "
                    + "WHERE SOBID = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            // ===== SOB VALUE (TINYINT / INT) =====
            if (sobValue == null) {
                ps.setNull(1, Types.INTEGER);
            } else {
                ps.setInt(1, sobValue);
            }

            // ===== SEVERITY =====
            // SEVERITY (VARCHAR)
            if (severity == null) {
                ps.setNull(2, Types.VARCHAR);
            } else {
                ps.setString(2, severity);
            }

            // ===== BOOLEAN → TINYINT (0/1) =====
            if (moreThanYesterday == null) {
                ps.setNull(3, Types.TINYINT);
            } else {
                ps.setInt(3, moreThanYesterday ? 1 : 0);
            }

            ps.setInt(4, sobId);

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // ================= TREE BUILD =================
    private void buildTree() {

        Node q1 = new Node("Did you have shortness of breath today?");
        Node q2 = new Node("Is your SOB mild (1–3)?");
        Node q3 = new Node("Is your SOB severe (4–5)?");
        Node q4 = new Node("Is it worse than yesterday?");

        Node noSOB = new Node("No SOB recorded");
        noSOB.sobValue = 0;
        noSOB.severityLevel = "None";
        noSOB.isEnd = true;

        Node mild = new Node("Mild SOB recorded");
        mild.sobValue = 1;
        mild.severityLevel = "Mild";
        mild.isEnd = true;

        Node unsure = new Node("SOB recorded");
        unsure.sobValue = 1;
        unsure.severityLevel = "Unsure";
        unsure.isEnd = true;

        Node end = new Node("Interview Complete");
        end.isEnd = true;

        // ===== TREE LINKS =====
        q1.yes = q2;
        q1.no = noSOB;

        q2.yes = mild;
        q2.no = q3;

        q3.yes = q4;
        q3.no = unsure;

        q4.yes = end;
        q4.no = end;

        root = q1;
    }

    // ================= GUI =================
    private void initGUI() {

        setTitle("SOB Interview");
        setSize(500, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        lblQuestion = new JLabel("", SwingConstants.CENTER);
        lblQuestion.setFont(new Font("Arial", Font.BOLD, 16));

        btnYes = new JButton("YES");
        btnNo = new JButton("NO");

        JPanel panel = new JPanel();
        panel.add(btnYes);
        panel.add(btnNo);

        add(lblQuestion, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        btnYes.addActionListener(e -> handleAnswer(true));
        btnNo.addActionListener(e -> handleAnswer(false));
        
        btnOK = new JButton("OK");
        btnOK.setEnabled(false);

        panel.add(btnOK);
        
        btnOK.addActionListener(e -> finishInterview());
    }

    // ================= INTERVIEW FLOW =================
    private void startInterview() {

        sobId = createSOBRecord();
        current = root;

        btnYes.setEnabled(true);
        btnNo.setEnabled(true);

        showNode();
    }

    private void handleAnswer(boolean answer) {

        if (current == null) {
            return;
        }

        // STEP 1: CAPTURE ANSWER INTO NODE IF NEEDED
        if (current.question.contains("worse than yesterday")) {
            current.moreThanYesterday = answer;
            current.sobValue = 1;
            current.severityLevel = "Severe";
        }

        // STEP 2: SAVE CURRENT NODE
        updateRecord(
                current.sobValue,
                current.severityLevel,
                current.moreThanYesterday
        );

        // STEP 3: MOVE TREE
        current = answer ? current.yes : current.no;

        showNode();
    }
    
    private void showNode() {

        if (current == null) {
            return;
        }

        lblQuestion.setText(current.question);

        boolean isEnd = current.isEnd;

        btnYes.setEnabled(!isEnd);
        btnNo.setEnabled(!isEnd);
        btnOK.setEnabled(isEnd);
    }
    
    private void finishInterview() {
        if (current != null) {
            updateRecord(current.sobValue, current.severityLevel, current.moreThanYesterday);
        }
        dispose();
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SOBInterview().setVisible(true);
        });
    }
}
