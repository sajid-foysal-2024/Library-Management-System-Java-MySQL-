import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

class LibrarianLogin extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    JTextField emailField;
    JPasswordField passwordField;
    JButton loginButton, clearButton, signupButton;

    public LibrarianLogin() {
        setTitle("Librarian Login");

        JLabel titleLabel = new JLabel("Librarian Login");
        titleLabel.setFont(new Font("Raleway", Font.BOLD, 30));
        titleLabel.setBounds(120, 20, 300, 40);
        add(titleLabel);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        emailLabel.setBounds(50, 100, 100, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setFont(new Font("Raleway", Font.PLAIN, 16));
        emailField.setBounds(200, 100, 200, 30);
        add(emailField);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        passwordLabel.setBounds(50, 150, 100, 30);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Raleway", Font.PLAIN, 16));
        passwordField.setBounds(200, 150, 200, 30);
        add(passwordField);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Raleway", Font.BOLD, 18));
        loginButton.setBackground(Color.BLACK);
        loginButton.setForeground(Color.WHITE);
        loginButton.setBounds(50, 250, 150, 40);
        loginButton.addActionListener(this);
        add(loginButton);

        // Clear Button
        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Raleway", Font.BOLD, 18));
        clearButton.setBackground(Color.BLACK);
        clearButton.setForeground(Color.WHITE);
        clearButton.setBounds(250, 250, 150, 40);
        clearButton.addActionListener(this);
        add(clearButton);

        // Signup Button
        signupButton = new JButton("Signup");
        signupButton.setFont(new Font("Raleway", Font.BOLD, 18));
        signupButton.setBackground(Color.BLACK);
        signupButton.setForeground(Color.WHITE);
        signupButton.setBounds(150, 320, 150, 40);
        signupButton.addActionListener(this);
        add(signupButton);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(500, 450);
        setLocation(400, 150);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearButton) {
            emailField.setText("");
            passwordField.setText("");
        } else if (e.getSource() == loginButton) {
            loginLibrarian();
        } else if (e.getSource() == signupButton) {
            new LibrarianSignup();
            this.dispose();
        }
    }

    private void loginLibrarian() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
           JOptionPane.showMessageDialog(this, "Please enter both email and password.");
            return;
        }

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "SELECT * FROM librarian WHERE email = ? AND password = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, email);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                new LibrarianDashboard();

               // JOptionPane.showMessageDialog(this, "Login successful!");
                // You can redirect to another page or dashboard here.
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid email or password.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new LibrarianLogin();
    }
}
