package Validation;
import javax.swing.*;
import java.sql.Date;

/**
 * ActivityValidation 
 * Performs validation checks for all activity 
 *  form fields before database operations
 * ITS 340
 * @author jamesnoble
 */

// validateActivityForm
// Ensures the required Activity edit fields are valid
// Returns true if validation successful
// Returns false if validation failed
public class ActivityValidation {

    public static boolean validateActivityForm(JTextField qtyField, JTextField dateField) {

        // Quantity field validation (if not empty, validate integer)
        String qtyText = qtyField.getText().trim();

        if (!qtyText.isEmpty()) {
            try {
                Integer.valueOf(qtyText);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Activity Quantity must be an integer.");
                qtyField.requestFocus();
                return false;
            }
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