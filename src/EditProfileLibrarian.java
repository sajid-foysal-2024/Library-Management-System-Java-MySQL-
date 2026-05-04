import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class EditProfileLibrarian extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    private JTextField searchField; // To input librarian ID or phone number
    private JTextField nameField, emailField, phoneField;
    private JPasswordField passwordField, confirmPasswordField;
    private JButton searchButton, saveButton, cancelButton;
    private int librarianId; // To store the librarian ID of the searched librarian

    public EditProfileLibrarian() {
        setTitle("Edit Librarian Profile");

        // Header
        JLabel header = new JLabel("Edit Librarian Profile");
        header.setFont(new Font("Raleway", Font.BOLD, 30));
        header.setBounds(150, 20, 400, 40);
        add(header);

        // Search Field
        JLabel searchLabel = new JLabel("Enter Librarian ID or Phone:");
        searchLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        searchLabel.setBounds(50, 80, 200, 30);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setFont(new Font("Raleway", Font.PLAIN, 16));
        searchField.setBounds(250, 80, 200, 30);
        add(searchField);

        // Search Button
        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Raleway", Font.BOLD, 16));
        searchButton.setBackground(Color.BLACK);
        searchButton.setForeground(Color.WHITE);
        searchButton.setBounds(470, 80, 100, 30);
        searchButton.addActionListener(this);
        add(searchButton);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        nameLabel.setBounds(50, 150, 100, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font("Raleway", Font.PLAIN, 16));
        nameField.setBounds(200, 150, 300, 30);
        nameField.setEditable(false); // Disable editing until a librarian is found
        add(nameField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        emailLabel.setBounds(50, 200, 100, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setFont(new Font("Raleway", Font.PLAIN, 16));
        emailField.setBounds(200, 200, 300, 30);
        emailField.setEditable(false); // Disable editing until a librarian is found
        add(emailField);

        // Phone
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        phoneLabel.setBounds(50, 250, 100, 30);
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setFont(new Font("Raleway", Font.PLAIN, 16));
        phoneField.setBounds(200, 250, 300, 30);
        phoneField.setEditable(false); // Disable editing until a librarian is found
        add(phoneField);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        passwordLabel.setBounds(50, 300, 100, 30);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Raleway", Font.PLAIN, 16));
        passwordField.setBounds(200, 300, 300, 30);
        passwordField.setEditable(false); // Disable editing until a librarian is found
        add(passwordField);

        // Confirm Password
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        confirmPasswordLabel.setBounds(50, 350, 150, 30);
        add(confirmPasswordLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setFont(new Font("Raleway", Font.PLAIN, 16));
        confirmPasswordField.setBounds(200, 350, 300, 30);
        confirmPasswordField.setEditable(false); // Disable editing until a librarian is found
        add(confirmPasswordField);

        // Save Button
        saveButton = new JButton("Save");
        saveButton.setFont(new Font("Raleway", Font.BOLD, 18));
        saveButton.setBackground(Color.BLACK);
        saveButton.setForeground(Color.WHITE);
        saveButton.setBounds(100, 420, 150, 40);
        saveButton.addActionListener(this);
        saveButton.setEnabled(false); // Disable save button until a librarian is found
        add(saveButton);

        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Raleway", Font.BOLD, 18));
        cancelButton.setBackground(Color.BLACK);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBounds(300, 420, 150, 40);
        cancelButton.addActionListener(this);
        add(cancelButton);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(600, 550);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String searchInput = searchField.getText().trim();
            if (searchInput.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a Librarian ID or Phone Number.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                searchLibrarian(searchInput);
            }
        } else if (e.getSource() == saveButton) {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all the fields.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                updateProfileData(name, email, phone, password);
            }
        } else if (e.getSource() == cancelButton) {
            this.dispose(); // Close the edit profile window
        }
    }

    private void searchLibrarian(String searchInput) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "SELECT librarian_id, name, email, phone, password FROM librarian WHERE librarian_id = ? OR phone = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, searchInput);
            pstmt.setString(2, searchInput);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                librarianId = rs.getInt("librarian_id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String password = rs.getString("password");

                // Set data to fields
                nameField.setText(name);
                emailField.setText(email);
                phoneField.setText(phone);
                passwordField.setText(password);
                confirmPasswordField.setText(password);

                // Enable editing and save button
                nameField.setEditable(true);
                emailField.setEditable(true);
                phoneField.setEditable(true);
                passwordField.setEditable(true);
                confirmPasswordField.setEditable(true);
                saveButton.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, "No librarian found with the given ID or phone number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error searching for librarian: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateProfileData(String name, String email, String phone, String password) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "UPDATE librarian SET name = ?, email = ?, phone = ?, password = ? WHERE librarian_id = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setString(4, password);
            pstmt.setInt(5, librarianId);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Profile updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose(); // Close the edit profile window after saving
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update profile.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating profile: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EditProfileLibrarian());
    }
}