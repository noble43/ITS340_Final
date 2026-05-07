package its340_final_.student2;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import DBUtils.DBConnection;
import DBUtils.Session;

/**
 * SOBInterview 
 * Conducts a Shortness Of Breath (SOB) interview
 *  using a binary tree structure.
 * Records interview responses into the
 *  database and updates SOB patient data.
 * ITS 340
 * @author jamesnoble
 */
public class SOBInterview extends JFrame {

    // GUI
    private JLabel lblQuestion;
    private JButton btnYes, btnNo;
    private JButton btnOK;

    // DB
    private Connection conn;
    private int sobId;
    private final int patientId = Session.currentPatientID;

    // INNER NODE CLASS
    // Represents each interview question node
    //  within the binary tree structure
    private class Node {

        String question;
        Node yes, no;

        Integer sobValue;
        String severityLevel;
        Boolean moreThanYesterday;

        boolean isEnd;

        // Node constructor
        Node(String q) {
            question = q;
        }
    }

    // Root node of interview tree 
    //  and current active node
    private Node root, current;

    // CONSTRUCTOR
    // Initializes database, interview tree,
    //  GUI components, and starts interview
    public SOBInterview() {
        initDB();
        buildTree();
        initGUI();
        startInterview();
    }

    // DATABASE initialization
    private void initDB() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Failed: " + e.getMessage());
        }
    }

    // createSOBRecord
    // Creates initial SOB database record
    // RETURNS a new generated SOBID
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

    // updateRecord
    // Updates SOB database record 
    //  using interview responses
    private void updateRecord(Integer sobValue, String severity, Boolean moreThanYesterday) {

        try {

            String sql
                    = "UPDATE shortnessofbreath SET "
                    + "ShortnessOfBreath = COALESCE(?, ShortnessOfBreath), "
                    + "SeverityLevel = COALESCE(?, SeverityLevel), "
                    + "MoreShortThanYesterday = COALESCE(?, MoreShortThanYesterday) "
                    + "WHERE SOBID = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            // SOB VALUE
            if (sobValue == null) {
                ps.setNull(1, Types.INTEGER);
            } else {
                ps.setInt(1, sobValue);
            }

            // SEVERITY
            if (severity == null) {
                ps.setNull(2, Types.VARCHAR);
            } else {
                ps.setString(2, severity);
            }

            // BOOLEAN MSTY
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

    // TREE BUILD METHOD
    // Creates interview binary tree structure
    private void buildTree() {

        // QUESTION NODES
        Node q1 = new Node("Did you have shortness of breath today?");
        Node q2 = new Node("Is your SOB mild (1–3)?");
        Node q3 = new Node("Is your SOB severe (4–5)?");
        Node q4 = new Node("Is it worse than yesterday?");

        // ENDING NODES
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

        // TREE STRUCTURE LINKS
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

    // GUI initialization
    private void initGUI() {

        // Window
        setTitle("SOB Interview");
        setSize(500, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Question label
        lblQuestion = new JLabel("", SwingConstants.CENTER);
        lblQuestion.setFont(new Font("Arial", Font.BOLD, 16));

        // Answer buttons
        btnYes = new JButton("YES");
        btnNo = new JButton("NO");

        JPanel panel = new JPanel();
        panel.add(btnYes);
        panel.add(btnNo);

        add(lblQuestion, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // BUTTON EVENTS
        btnYes.addActionListener(e -> handleAnswer(true));
        btnNo.addActionListener(e -> handleAnswer(false));
        
        btnOK = new JButton("OK");
        btnOK.setEnabled(false);

        panel.add(btnOK);
        
        btnOK.addActionListener(e -> finishInterview());
    }

    // startInterview
    // Starts interview and loads root node
    private void startInterview() {

        sobId = createSOBRecord();
        current = root;

        btnYes.setEnabled(true);
        btnNo.setEnabled(true);

        showNode();
    }

    // handleAnswer
    // Processes YES/NO user inputs
    private void handleAnswer(boolean answer) {

        if (current == null) {
            return;
        }

        // Capture response data if answers MSTY 
        if (current.question.contains("worse than yesterday")) {
            current.moreThanYesterday = answer;
            current.sobValue = 1;
            current.severityLevel = "Severe";
        }

        // Save current node
        updateRecord(
                current.sobValue,
                current.severityLevel,
                current.moreThanYesterday
        );

        // Move tree
        current = answer ? current.yes : current.no;

        showNode();
    }
    
    // showNode
    // Displays current interview question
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
    
    // finishInterview
    // Saves final data and closes form
    private void finishInterview() {
        if (current != null) {
            updateRecord(current.sobValue, current.severityLevel, current.moreThanYesterday);
        }
        dispose();
    }

    // Main method launches application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SOBInterview().setVisible(true);
        });
    }
}
