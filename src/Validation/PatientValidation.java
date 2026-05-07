package Validation;
import javax.swing.*;
import java.sql.Date;

/**
 * PatientValidation
 * Performs validation checks for all patient form 
 *  edit fields before database operations. 
 * ITS 340
 * @author jamesnoble
 */

// validatePatientForm
// Validates patient form input fields:
//  Last Name, First Name, and DOB
// Returns true if validation successful
// Returns false if validation failed
public class PatientValidation {

    // Validation checks for editable fields in 'Patient Edit' panel
    public static boolean validatePatientForm(
            JTextField lastNameField,
            JTextField firstNameField,
            JTextField dobField
    ) {

        // LastName check
        if (lastNameField.getText() == null || lastNameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Last Name is required.");
            lastNameField.requestFocus();
            return false;
        }

        // FirstName check
        if (firstNameField.getText() == null || firstNameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "First Name is required.");
            firstNameField.requestFocus();
            return false;
        }

        // DOB (+format) check
        if (dobField.getText() == null || dobField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Date of Birth is required.");
            dobField.requestFocus();
            return false;
        }

        try {
            Date.valueOf(dobField.getText().trim()); // expects yyyy-MM-dd
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "DOB must be in format yyyy-MM-dd.");
            dobField.requestFocus();
            return false;
        }

        // All validation checks passed
        return true;
    }
}