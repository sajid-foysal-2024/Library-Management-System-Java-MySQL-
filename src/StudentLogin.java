import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

public class StudentLogin extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    JTextField emailField;
    JPasswordField passwordField;
    JButton loginButton, cancelButton, signupButton;

    public StudentLogin() {
        setTitle("Student Login");

        JLabel titleLabel = new JLabel("Student Login");
        titleLabel.setFont(new Font("Raleway", Font.BOLD, 30));
        titleLabel.setBounds(130, 20, 250, 40);
        add(titleLabel);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        emailLabel.setBounds(50, 100, 150, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setFont(new Font("Raleway", Font.PLAIN, 16));
        emailField.setBounds(150, 100, 250, 30);
        add(emailField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        passwordLabel.setBounds(50, 150, 150, 30);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Raleway", Font.PLAIN, 16));
        passwordField.setBounds(150, 150, 250, 30);
        add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Raleway", Font.BOLD, 18));
        loginButton.setBackground(Color.BLACK);
        loginButton.setForeground(Color.WHITE);
        loginButton.setBounds(50, 220, 120, 40);
        loginButton.addActionListener(this);
        add(loginButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Raleway", Font.BOLD, 18));
        cancelButton.setBackground(Color.BLACK);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBounds(180, 220, 120, 40);
        cancelButton.addActionListener(this);
        add(cancelButton);

        signupButton = new JButton("Sign Up");
        signupButton.setFont(new Font("Raleway", Font.BOLD, 18));
        signupButton.setBackground(Color.BLACK);
        signupButton.setForeground(Color.WHITE);
        signupButton.setBounds(310, 220, 120, 40);
        signupButton.addActionListener(this);
        add(signupButton);

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(500, 350);
        setLocation(500, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields.");
            } else {
                authenticateStudent(email, password);
            }
        } else if (e.getSource() == cancelButton) {
            this.dispose();
        } else if (e.getSource() == signupButton) {
            this.dispose();
            new StudentSignup(); // Open the signup form
        }
    }

    private void authenticateStudent(String email, String password) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "SELECT * FROM student WHERE email = ? AND password = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, email);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Login Successful!");
                new StudentDashboard();
                this.dispose();
                // Proceed to student dashboard (implement as needed)
            } else {
                JOptionPane.showMessageDialog(null, "Invalid email or password.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new StudentLogin();
    }
}
