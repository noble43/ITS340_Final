package its340_final_.student2;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import DBUtils.DBConnection;
import DBUtils.Session;

/**
 * ActivityToleranceInterview
 * Conducts an Activity Tolerance interview using a binary tree structure.
 * Records patient activity tolerance responses into the database.
 * ITS 340
 * @author jamesnoble
 */
public class ActivityToleranceInterview extends JFrame {

    // GUI
    private JLabel lblQuestion;
    private JButton btnYes, btnNo, btnOK;

    // DB
    private Connection conn;
    private final int patientId = Session.currentPatientID;

    // INNER NODE CLASS
    // Represents each interview question node
    //  within the binary tree structure
    private class Node {

        String question;
        Node yes, no;

        String activity;
        Boolean decreasedTolerance;
        Integer activityQty;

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
    public ActivityToleranceInterview() {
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

    // insertActivityRecord
    // Inserts activity tolerance
    //  response into database
    private void insertActivityRecord(String activity, Boolean decreased, Integer qty) {

        try {
            String sql
                    = "INSERT INTO ActivityTolerance "
                    + "(PatientID, ATDate, ATTime, Activity, DecreasedTolerance, ActivityQty, Deleted) "
                    + "VALUES (?, CURDATE(), CURTIME(), ?, ?, ?, 0)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, patientId);

            if (activity == null) {
                ps.setNull(2, Types.VARCHAR);
            } else {
                ps.setString(2, activity);
            }

            if (decreased == null) {
                ps.setNull(3, Types.BOOLEAN);
            } else {
                ps.setBoolean(3, decreased);
            }

            if (qty == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, qty);
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // TREE BUILD METHOD
    // Creates interview binary tree structure
    private void buildTree() {

        // QUESTION NODES
        Node q1 = new Node("Did you have more trouble with eating compared to yesterday?");
        q1.activity = "Eating";

        Node q2 = new Node("Did you have more trouble with drinking compared to yesterday?");
        q2.activity = "Drinking";

        Node q3 = new Node("Did you have more trouble with getting dressed compared to yesterday?");
        q3.activity = "Getting Dressed";

        Node q4 = new Node("Did you have more trouble with walking around the house?");
        q4.activity = "Walking Around House";

        Node q5 = new Node("Did you have more trouble climbing stairs?");
        q5.activity = "Climbing Stairs";

        // ENDING NODE
        Node end = new Node("Interview Complete");
        end.isEnd = true;

        // TREE STRUCTURE LINKS
        q1.yes = end;
        q1.no = q2;

        q2.yes = end;
        q2.no = q3;

        q3.yes = end;
        q3.no = q4;

        q4.yes = end;
        q4.no = q5;

        // STAIR CLIMBING QUESTIONS
        q5.yes = new Node("Were you able to climb 1–3 steps?");
        q5.no = end;

        Node q6 = q5.yes;
        q6.activity = "Climb 1–3 steps";
        q6.activityQty = 3;   // 1–3 steps

        Node q7 = new Node("Were you able to climb 4–6 steps?");
        q7.activity = "Climb 4–6 steps";
        q7.activityQty = 6;   // 4–6 steps

        Node q8 = new Node("Were you able to climb 7–10 steps?");
        q8.activity = "Climb 7–10 steps";
        q8.activityQty = 10;  // 7–10 steps

        // TREE LINKS FOR STAIR QUESTIONS
        q6.yes = q7;
        q6.no = end;

        q7.yes = q8;
        q7.no = end;

        q8.yes = end;
        q8.no = end;

        root = q1;
    }

    // GUI initialization
    private void initGUI() {

        // Window
        setTitle("Activity Tolerance Interview");
        setSize(550, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Question label
        lblQuestion = new JLabel("", SwingConstants.CENTER);
        lblQuestion.setFont(new Font("Arial", Font.BOLD, 14));

        // Answer buttons
        btnYes = new JButton("YES");
        btnNo = new JButton("NO");
        btnOK = new JButton("OK");

        btnOK.setEnabled(false);

        JPanel panel = new JPanel();
        panel.add(btnYes);
        panel.add(btnNo);
        panel.add(btnOK);

        add(lblQuestion, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // BUTTON EVENTS
        btnYes.addActionListener(e -> handleAnswer(true));
        btnNo.addActionListener(e -> handleAnswer(false));
        btnOK.addActionListener(e -> finishInterview());
    }

    // ================= FLOW =================
    private void startInterview() {
        current = root;
        showNode();
    }

    private void handleAnswer(boolean answer) {

        if (current == null) {
            return;
        }

        // INSERT record for this activity step
        insertActivityRecord(current.activity, answer, 1);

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

        boolean end = current.isEnd;

        btnYes.setEnabled(!end);
        btnNo.setEnabled(!end);
        btnOK.setEnabled(end);
    }

    // finishInterview
    // Saves final data and closes form
    private void finishInterview() {
        dispose();
    }

    // Main method launches application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ActivityToleranceInterview().setVisible(true);
        });
    }
}
