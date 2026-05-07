package Validation;
import javax.swing.*;
import java.sql.Date;

/**
 * SOBValidation
 * Validates Shortness of Breath form input fields
 * ITS 340
 * @author jamesnoble
 */
public class SOBValidation {

    // validateSOBForm
    // Ensures the required SOB edit fields are valid
    // Returns true if validation successful
    // Returns false if validation failed
    public static boolean validateSOBForm(JTextField severityField, JTextField dateField) {

        // Severity field
        if (severityField.getText() == null || severityField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Severity Level is required.");
            severityField.requestFocus();
            return false;
        }

        String severity = severityField.getText().trim();

        // Restricts allowed severity values
        if (!(severity.equalsIgnoreCase("None")
                || severity.equalsIgnoreCase("Mild")
                || severity.equalsIgnoreCase("Unsure")
                || severity.equalsIgnoreCase("Severe"))) {

            JOptionPane.showMessageDialog(null,
                    "Severity must be None, Mild, Severe, or Unsure.");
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

        // All validation checks passed
        return true;
    }
}
