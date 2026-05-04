import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.regex.Pattern;

class StudentSignup extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    JTextField nameField, emailField, phoneField;
    JPasswordField passwordField, confirmPasswordField;
    JButton signupButton, cancelButton;

    public StudentSignup() {
        setTitle("Student Signup");

        JLabel titleLabel = new JLabel("Student Signup");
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
        add(emailField);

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

        // Confirm Password
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        confirmPasswordLabel.setBounds(50, 300, 150, 30);
        add(confirmPasswordLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setFont(new Font("Raleway", Font.PLAIN, 16));
        confirmPasswordField.setBounds(200, 300, 200, 30);
        add(confirmPasswordField);

        // Signup Button
        signupButton = new JButton("Signup");
        signupButton.setFont(new Font("Raleway", Font.BOLD, 18));
        signupButton.setBackground(Color.BLACK);
        signupButton.setForeground(Color.WHITE);
        signupButton.setBounds(50, 400, 150, 40);
        signupButton.addActionListener(this);
        add(signupButton);

        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Raleway", Font.BOLD, 18));
        cancelButton.setBackground(Color.BLACK);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBounds(250, 400, 150, 40);
        cancelButton.addActionListener(this);
        add(cancelButton);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(500, 500);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit on close
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signupButton) {
            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields.");
            } else if (!isValidEmail(email)) {
                JOptionPane.showMessageDialog(null, "Invalid email format.");
            } else if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(null, "Passwords do not match.");
            } else {
                registerStudent(name, email, phone, password);
            }
        } else if (e.getSource() == cancelButton) {
            this.dispose();
        }
    }

    private boolean isValidEmail(String email) {
        // Regex pattern for email validation
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return Pattern.matches(regex, email);
    }

    private void registerStudent(String name, String email, String phone, String password) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "INSERT INTO student (name, email, phone, password) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setString(4, password);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Signup successful!");
                this.dispose();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error during signup: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> new StudentSignup());
    }
}