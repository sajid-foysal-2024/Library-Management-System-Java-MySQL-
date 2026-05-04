import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class ReturnBook extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    JTextField bookIdField, studentIdField, returnDateField;
    JButton returnButton, cancelButton;

    public ReturnBook() {
        setTitle("Return a Book");

        JLabel titleLabel = new JLabel("Return a Book");
        titleLabel.setFont(new Font("Raleway", Font.BOLD, 30));
        titleLabel.setBounds(150, 20, 300, 40);
        add(titleLabel);

        // Book ID
        JLabel bookIdLabel = new JLabel("Book ID:");
        bookIdLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        bookIdLabel.setBounds(50, 100, 150, 30);
        add(bookIdLabel);

        bookIdField = new JTextField();
        bookIdField.setFont(new Font("Raleway", Font.PLAIN, 16));
        bookIdField.setBounds(200, 100, 200, 30);
        add(bookIdField);

        // Student ID
        JLabel studentIdLabel = new JLabel("Student ID:");
        studentIdLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        studentIdLabel.setBounds(50, 150, 150, 30);
        add(studentIdLabel);

        studentIdField = new JTextField();
        studentIdField.setFont(new Font("Raleway", Font.PLAIN, 16));
        studentIdField.setBounds(200, 150, 200, 30);
        add(studentIdField);

        // Return Date
        JLabel returnDateLabel = new JLabel("Return Date (YYYY-MM-DD):");
        returnDateLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        returnDateLabel.setBounds(50, 200, 200, 30);
        add(returnDateLabel);

        returnDateField = new JTextField();
        returnDateField.setFont(new Font("Raleway", Font.PLAIN, 16));
        returnDateField.setBounds(250, 200, 150, 30);
        add(returnDateField);

        // Return Button
        returnButton = new JButton("Return Book");
        returnButton.setFont(new Font("Raleway", Font.BOLD, 18));
        returnButton.setBackground(Color.BLACK);
        returnButton.setForeground(Color.WHITE);
        returnButton.setBounds(50, 300, 150, 40);
        returnButton.addActionListener(this);
        add(returnButton);

        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Raleway", Font.BOLD, 18));
        cancelButton.setBackground(Color.BLACK);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBounds(250, 300, 150, 40);
        cancelButton.addActionListener(this);
        add(cancelButton);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(500, 400);
        setLocation(400, 150);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == returnButton) {
            String bookId = bookIdField.getText();
            String studentId = studentIdField.getText();
            String returnDate = returnDateField.getText();

            if (bookId.isEmpty() || studentId.isEmpty() || returnDate.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields.");
            } else {
                returnBook(bookId, studentId, returnDate);
            }
        } else if (e.getSource() == cancelButton) {
            this.dispose();
        }
    }

    private void returnBook(String bookId, String studentId, String returnDate) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Check if the book is issued
            String checkQuery = "SELECT * FROM issued_books WHERE book_id = ? AND issued_to = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setInt(1, Integer.parseInt(bookId));
            checkStmt.setString(2, studentId);

            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                // Book is issued, proceed with return
                String deleteQuery = "DELETE FROM issued_books WHERE book_id = ? AND issued_to = ?";
                PreparedStatement deleteStmt = con.prepareStatement(deleteQuery);
                deleteStmt.setInt(1, Integer.parseInt(bookId));
                deleteStmt.setString(2, studentId);

                int rows = deleteStmt.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(null, "Book returned successfully!");
                    clearFields();
                }
            } else {
                JOptionPane.showMessageDialog(null, "No such issued book found!");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error returning book: " + ex.getMessage());
            ex.printStackTrace();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Book ID must be a number.");
        }
    }

    private void clearFields() {
        bookIdField.setText("");
        studentIdField.setText("");
        returnDateField.setText("");
    }

    public static void main(String[] args) {
        new ReturnBook();
    }
}
