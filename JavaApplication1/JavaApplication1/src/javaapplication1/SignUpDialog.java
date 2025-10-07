package javaapplication1;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.*;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SignUpDialog extends JDialog {

    private JTextField usernameField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField phoneField;
    private JTextField addressField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JSpinner dobSpinner;
    private JComboBox<String> bloodGroupComboBox;
    private JComboBox<String> roleComboBox;
    private JButton submitButton;

    public SignUpDialog(JFrame parent) {
        super(parent, "Sign Up", true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(450, 600);
        setLocationRelativeTo(parent);

        JPanel contentPanel = new JPanel();
        contentPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Username
        gbc.gridx = 0; gbc.gridy = 0;
        contentPanel.add(new JLabel("Username *:"), gbc);
        gbc.gridx = 1;
        usernameField = new JTextField(20);
        contentPanel.add(usernameField, gbc);

        // Row 1: First Name
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("First Name *:"), gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(20);
        contentPanel.add(firstNameField, gbc);

        // Row 2: Last Name
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Last Name *:"), gbc);
        gbc.gridx = 1;
        lastNameField = new JTextField(20);
        contentPanel.add(lastNameField, gbc);

        // Row 3: Phone
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Phone *:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        contentPanel.add(phoneField, gbc);

        // Row 4: Address
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Address *:"), gbc);
        gbc.gridx = 1;
        addressField = new JTextField(20);
        contentPanel.add(addressField, gbc);

        // Row 5: Email (optional)
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        contentPanel.add(emailField, gbc);

        // Row 6: Password
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Password *:"), gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        contentPanel.add(passwordField, gbc);

        // Row 7: Confirm Password
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Confirm Password *:"), gbc);
        gbc.gridx = 1;
        confirmPasswordField = new JPasswordField(20);
        contentPanel.add(confirmPasswordField, gbc);

        // Row 8: Date of Birth
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Date of Birth *:"), gbc);
        gbc.gridx = 1;
        dobSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dobSpinner, "yyyy-MM-dd");
        dobSpinner.setEditor(dateEditor);
        dobSpinner.setValue(new Date()); // default today
        contentPanel.add(dobSpinner, gbc);

        // Row 9: Blood Group
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Blood Group *:"), gbc);
        gbc.gridx = 1;
        bloodGroupComboBox = new JComboBox<>(new String[]{
            "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"
        });
        bloodGroupComboBox.setSelectedIndex(-1);
        contentPanel.add(bloodGroupComboBox, gbc);

        // Row 10: Role
        gbc.gridx = 0; gbc.gridy++;
        contentPanel.add(new JLabel("Role *:"), gbc);
        gbc.gridx = 1;
        roleComboBox = new JComboBox<>(new String[]{"Donor", "Patient"});
        roleComboBox.setSelectedIndex(1); // Default Donor
        contentPanel.add(roleComboBox, gbc);

        // Row 11: Submit button
        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        submitButton = new JButton("Register");
        submitButton.setBackground(new Color(0, 153, 153));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusPainted(false);
        submitButton.setFont(new Font("Consolas", Font.BOLD, 16));
        contentPanel.add(submitButton, gbc);

        add(contentPanel);

        submitButton.addActionListener(e -> {
            try {
                handleSubmit();
            } catch (SQLException ex) {
                Logger.getLogger(SignUpDialog.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
    }

    private void handleSubmit() throws SQLException {
        String username = usernameField.getText().trim();
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        Date dob = (Date) dobSpinner.getValue();
        String bloodGroup = (String) bloodGroupComboBox.getSelectedItem();
        String role = (String) roleComboBox.getSelectedItem();

        if (username.isEmpty() || firstName.isEmpty() || lastName.isEmpty() ||
                phone.isEmpty() || address.isEmpty() || password.isEmpty() ||
                confirmPassword.isEmpty() || bloodGroup == null || role == null) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields (*)", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!phone.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Phone number must contain only digits.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.isEmpty() && !email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            JOptionPane.showMessageDialog(this, "Invalid email format.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int age = calculateAge(dob);
        if (age < 0) {
            JOptionPane.showMessageDialog(this, "Invalid Date of Birth.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String hashedPassword =password;

        // Save to DB (example with MySQL)
        boolean success = saveUserToDatabase(username, hashedPassword, firstName, lastName,
                phone, address, email, new java.sql.Date(dob.getTime()), bloodGroup, role, age);

        if (success) {
            JOptionPane.showMessageDialog(this, "Registration successful! Awaiting admin approval.");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed. Username might be taken.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int calculateAge(Date dob) {
        LocalDate birthDate = dob.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate now = LocalDate.now();
        if (birthDate.isAfter(now)) return -1; // invalid DOB
        return Period.between(birthDate, now).getYears();
    }

  

    private boolean saveUserToDatabase(String username, String passwordHash, String firstName, String lastName,
                                   String phone, String address, String email, java.sql.Date dob,
                                   String bloodGroup, String role, int age) throws SQLException {
        Connection conn;
        DBConnection db = new DBConnection();
        conn = db.getDB();
        String sql = "INSERT INTO users (username, password, first_name, last_name, phone, address, email, dob, blood_group, role, age, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, passwordHash);
            stmt.setString(3, firstName);
            stmt.setString(4, lastName);
            stmt.setString(5, phone);
            stmt.setString(6, address);
            if (email.isEmpty()) {
                stmt.setNull(7, Types.VARCHAR);
            } else {
                stmt.setString(7, email);
            }
            stmt.setDate(8, dob);
            stmt.setString(9, bloodGroup);
            stmt.setString(10, role);
            stmt.setInt(11, age);
            stmt.setString(12, "pending");  // <-- here status is inserted as pending

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Duplicate entry: " + e.getMessage());
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
