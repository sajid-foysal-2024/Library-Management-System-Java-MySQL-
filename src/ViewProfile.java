import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class ViewProfile extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    private JTextField phoneField;
    private JButton searchButton;
    private JLabel nameLabel, emailLabel, phoneLabel;

    public ViewProfile() {
        setTitle("View Student Profile");

        // Header
        JLabel header = new JLabel("Search Student Profile");
        header.setFont(new Font("Raleway", Font.BOLD, 30));
        header.setBounds(120, 20, 400, 40);
        add(header);

        // Phone Number Input
        JLabel phoneText = new JLabel("Enter Phone Number:");
        phoneText.setFont(new Font("Raleway", Font.PLAIN, 18));
        phoneText.setBounds(50, 100, 200, 30);
        add(phoneText);

        phoneField = new JTextField();
        phoneField.setFont(new Font("Raleway", Font.PLAIN, 16));
        phoneField.setBounds(250, 100, 200, 30);
        add(phoneField);

        // Search Button
        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Raleway", Font.BOLD, 18));
        searchButton.setBackground(Color.BLACK);
        searchButton.setForeground(Color.WHITE);
        searchButton.setBounds(200, 150, 150, 40);
        searchButton.addActionListener(this);
        add(searchButton);

        // Labels to Display Profile Data
        JLabel nameText = new JLabel("Name:");
        nameText.setFont(new Font("Raleway", Font.PLAIN, 18));
        nameText.setBounds(50, 220, 100, 30);
        add(nameText);

        nameLabel = new JLabel();
        nameLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        nameLabel.setBounds(200, 220, 300, 30);
        add(nameLabel);

        JLabel emailText = new JLabel("Email:");
        emailText.setFont(new Font("Raleway", Font.PLAIN, 18));
        emailText.setBounds(50, 260, 100, 30);
        add(emailText);

        emailLabel = new JLabel();
        emailLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        emailLabel.setBounds(200, 260, 300, 30);
        add(emailLabel);

        JLabel phoneDisplayText = new JLabel("Phone:");
        phoneDisplayText.setFont(new Font("Raleway", Font.PLAIN, 18));
        phoneDisplayText.setBounds(50, 300, 100, 30);
        add(phoneDisplayText);

        phoneLabel = new JLabel();
        phoneLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        phoneLabel.setBounds(200, 300, 300, 30);
        add(phoneLabel);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(600, 450);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String phone = phoneField.getText().trim();
            if (phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a phone number.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                loadProfileData(phone);
            }
        }
    }

    private void loadProfileData(String phone) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "SELECT name, email, phone FROM student WHERE phone = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, phone);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phoneNumber = rs.getString("phone");

                // Set data to labels
                nameLabel.setText(name);
                emailLabel.setText(email);
                phoneLabel.setText(phoneNumber);
            } else {
                JOptionPane.showMessageDialog(this, "No student found with this phone number.", "Error", JOptionPane.ERROR_MESSAGE);
                // Clear labels if no data is found
                nameLabel.setText("");
                emailLabel.setText("");
                phoneLabel.setText("");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching profile data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewProfile());
    }
}