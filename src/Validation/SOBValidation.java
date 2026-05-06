package Validation;
import javax.swing.*;
import java.sql.Date;

/**
 *
 * @author jamesnoble
 */
public class SOBValidation {

    public static boolean validateSOBForm(JTextField severityField, JTextField dateField) {

        // Severity field validation
        if (severityField.getText() == null || severityField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Severity Level is required.");
            severityField.requestFocus();
            return false;
        }

        String severity = severityField.getText().trim();

        // Restricts allowed severity values
        if (!(severity.equalsIgnoreCase("Mild")
                || severity.equalsIgnoreCase("Severe"))) {

            JOptionPane.showMessageDialog(null,
                    "Severity must be Mild or Severe.");
            severityField.requestFocus();
            return false;
        }

        // Date field validation
        if (dateField.getText() == null || dateField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Date is required.");
            dateField.requestFocus();
            return false;
        }

        try {
            Date.valueOf(dateField.getText().trim()); // yyyy-MM-dd
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Date must be in yyyy-MM-dd format.");
            dateField.requestFocus();
            return false;
        }

        return true;
    }
}
