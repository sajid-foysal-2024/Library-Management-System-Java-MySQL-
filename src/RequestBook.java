import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class RequestBook extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    private JTextField bookNameField, studentIdField;
    private JButton submitButton, cancelButton;

    public RequestBook() {
        setTitle("Request a Book");

        // Header
        JLabel header = new JLabel("Request a Book");
        header.setFont(new Font("Raleway", Font.BOLD, 30));
        header.setBounds(150, 20, 300, 40);
        add(header);

        // Book Name
        JLabel bookNameLabel = new JLabel("Book Name:");
        bookNameLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        bookNameLabel.setBounds(50, 100, 150, 30);
        add(bookNameLabel);

        bookNameField = new JTextField();
        bookNameField.setFont(new Font("Raleway", Font.PLAIN, 16));
        bookNameField.setBounds(200, 100, 200, 30);
        add(bookNameField);

        // Student ID
        JLabel studentIdLabel = new JLabel("Student ID:");
        studentIdLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        studentIdLabel.setBounds(50, 150, 150, 30);
        add(studentIdLabel);

        studentIdField = new JTextField();
        studentIdField.setFont(new Font("Raleway", Font.PLAIN, 16));
        studentIdField.setBounds(200, 150, 200, 30);
        add(studentIdField);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Raleway", Font.BOLD, 18));
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.WHITE);
        submitButton.setBounds(50, 250, 150, 40);
        submitButton.addActionListener(this);
        add(submitButton);

        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Raleway", Font.BOLD, 18));
        cancelButton.setBackground(Color.BLACK);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBounds(250, 250, 150, 40);
        cancelButton.addActionListener(this);
        add(cancelButton);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(500, 400);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String bookName = bookNameField.getText().trim();
            String studentId = studentIdField.getText().trim();

            if (bookName.isEmpty() || studentId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all the fields.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                submitRequest(bookName, studentId);
            }
        } else if (e.getSource() == cancelButton) {
            this.dispose(); // Close the request book window
        }
    }

    private void submitRequest(String bookName, String studentId) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Insert the book request into the database
            String query = "INSERT INTO book_requests (book_title, student_id, request_date) VALUES (?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, bookName);
            pstmt.setInt(2, Integer.parseInt(studentId));
            pstmt.setDate(3, new java.sql.Date(System.currentTimeMillis())); // Current date

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Book request submitted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to submit book request.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error submitting book request: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Student ID must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        bookNameField.setText("");
        studentIdField.setText("");
    }

    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> new RequestBook());
    }
}