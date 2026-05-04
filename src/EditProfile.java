import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

class EditProfile extends JFrame implements ActionListener {
    static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "73811";

    JTextField nameField, emailField, phoneField;
    JPasswordField passwordField;
    JButton updateButton, cancelButton;
    String currentEmail;

    EditProfile(String currentEmail) {
        this.currentEmail = currentEmail;

        setTitle("Edit Profile");

        JLabel titleLabel = new JLabel("Edit Profile");
        titleLabel.setFont(new Font("Raleway", Font.BOLD, 30));
        titleLabel.setBounds(120, 20, 300, 40);
        add(titleLabel);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        nameLabel.setBounds(50, 100, 100, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font("Raleway", Font.PLAIN, 16));
        nameField.setBounds(200, 100, 200, 30);
        add(nameField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        emailLabel.setBounds(50, 150, 100, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setFont(new Font("Raleway", Font.PLAIN, 16));
        emailField.setBounds(200, 150, 200, 30);
        add(emailField); // Email field is now editable

        // Phone
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        phoneLabel.setBounds(50, 200, 100, 30);
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setFont(new Font("Raleway", Font.PLAIN, 16));
        phoneField.setBounds(200, 200, 200, 30);
        add(phoneField);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        passwordLabel.setBounds(50, 250, 100, 30);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Raleway", Font.PLAIN, 16));
        passwordField.setBounds(200, 250, 200, 30);
        add(passwordField);

        // Update Button
        updateButton = new JButton("Update");
        updateButton.setFont(new Font("Raleway", Font.BOLD, 18));
        updateButton.setBackground(Color.BLACK);
        updateButton.setForeground(Color.WHITE);
        updateButton.setBounds(50, 350, 150, 40);
        updateButton.addActionListener(this);
        add(updateButton);

        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Raleway", Font.BOLD, 18));
        cancelButton.setBackground(Color.BLACK);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBounds(250, 350, 150, 40);
        cancelButton.addActionListener(this);
        add(cancelButton);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(500, 500);
        setLocation(400, 150);
        setVisible(true);

        loadProfileData();
    }

    void loadProfileData() {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "SELECT * FROM librarian WHERE email = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, currentEmail);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                nameField.setText(rs.getString("name"));
                emailField.setText(rs.getString("email")); // Ensure column name matches
                phoneField.setText(rs.getString("phone"));
                passwordField.setText(rs.getString("password"));
            } else {
                JOptionPane.showMessageDialog(this, "No record found for the provided email.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading profile data: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateButton) {
            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String password = new String(passwordField.getPassword());

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all the fields.");
            } else if (!isValidEmail(email)) {
                JOptionPane.showMessageDialog(this, "Please enter a valid email address.");
            } else {
                updateProfile(name, email, phone, password);
            }
        } else if (e.getSource() == cancelButton) {
            this.dispose();
        }
    }

    void updateProfile(String name, String email, String phone, String password) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "UPDATE librarian SET name = ?, email = ?, phone = ?, password = ? WHERE email = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setString(4, password);
            pstmt.setString(5, currentEmail);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Profile updated successfully!");
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update profile.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating profile: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }

    public static void main(String[] args) {
        // Pass the current logged-in email to the EditProfile page
        new EditProfile("librarian@example.com");
    }
}