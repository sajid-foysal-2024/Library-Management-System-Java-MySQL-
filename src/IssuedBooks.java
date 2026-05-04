import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

class IssuedBooks extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    JTextField bookIdField, bookTitleField, studentIdField, studentNameField, issueDateField, dueDateField;
    JButton fetchStudentButton, issueButton, cancelButton;

    public IssuedBooks() {
        setTitle("Issue a Book");

        JLabel titleLabel = new JLabel("Issue a Book");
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

        // Book Title
        JLabel bookTitleLabel = new JLabel("Book Title:");
        bookTitleLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        bookTitleLabel.setBounds(50, 150, 150, 30);
        add(bookTitleLabel);

        bookTitleField = new JTextField();
        bookTitleField.setFont(new Font("Raleway", Font.PLAIN, 16));
        bookTitleField.setBounds(200, 150, 200, 30);
        add(bookTitleField);

        // Student ID
        JLabel studentIdLabel = new JLabel("Student ID:");
        studentIdLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        studentIdLabel.setBounds(50, 200, 150, 30);
        add(studentIdLabel);

        studentIdField = new JTextField();
        studentIdField.setFont(new Font("Raleway", Font.PLAIN, 16));
        studentIdField.setBounds(200, 200, 200, 30);
        add(studentIdField);

        // Fetch Student Button
        fetchStudentButton = new JButton("Fetch Student");
        fetchStudentButton.setFont(new Font("Raleway", Font.BOLD, 16));
        fetchStudentButton.setBounds(410, 200, 150, 30);
        fetchStudentButton.addActionListener(this);
        add(fetchStudentButton);

        // Student Name
        JLabel studentNameLabel = new JLabel("Student Name:");
        studentNameLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        studentNameLabel.setBounds(50, 250, 150, 30);
        add(studentNameLabel);

        studentNameField = new JTextField();
        studentNameField.setFont(new Font("Raleway", Font.PLAIN, 16));
        studentNameField.setBounds(200, 250, 200, 30);
        studentNameField.setEditable(false);
        add(studentNameField);

        // Issue Date
        JLabel issueDateLabel = new JLabel("Issue Date (YYYY-MM-DD):");
        issueDateLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        issueDateLabel.setBounds(50, 300, 200, 30);
        add(issueDateLabel);

        issueDateField = new JTextField();
        issueDateField.setFont(new Font("Raleway", Font.PLAIN, 16));
        issueDateField.setBounds(250, 300, 150, 30);
        add(issueDateField);

        // Due Date
        JLabel dueDateLabel = new JLabel("Due Date (YYYY-MM-DD):");
        dueDateLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        dueDateLabel.setBounds(50, 350, 200, 30);
        add(dueDateLabel);

        dueDateField = new JTextField();
        dueDateField.setFont(new Font("Raleway", Font.PLAIN, 16));
        dueDateField.setBounds(250, 350, 150, 30);
        add(dueDateField);

        // Issue Button
        issueButton = new JButton("Issue Book");
        issueButton.setFont(new Font("Raleway", Font.BOLD, 18));
        issueButton.setBackground(Color.BLACK);
        issueButton.setForeground(Color.WHITE);
        issueButton.setBounds(50, 420, 150, 40);
        issueButton.addActionListener(this);
        add(issueButton);

        // Cancel Button
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Raleway", Font.BOLD, 18));
        cancelButton.setBackground(Color.BLACK);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setBounds(250, 420, 150, 40);
        cancelButton.addActionListener(this);
        add(cancelButton);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(600, 550);
        setLocation(400, 150);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == fetchStudentButton) {
            String studentId = studentIdField.getText();
            if (studentId.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter the Student ID.");
            } else {
                fetchStudentDetails(studentId);
            }
        } else if (e.getSource() == issueButton) {
            String bookId = bookIdField.getText();
            String bookTitle = bookTitleField.getText();
            String studentName = studentNameField.getText();
            String issueDate = issueDateField.getText();
            String dueDate = dueDateField.getText();

            if (bookId.isEmpty() || bookTitle.isEmpty() || studentName.isEmpty() || issueDate.isEmpty() || dueDate.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields.");
            } else {
                issueBook(bookId, bookTitle, studentName, issueDate, dueDate);
            }
        } else if (e.getSource() == cancelButton) {
            this.dispose();
        }
    }

    private void fetchStudentDetails(String studentId) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "SELECT student_name FROM students WHERE student_id = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String studentName = rs.getString("student_name");
                studentNameField.setText(studentName);
            } else {
                JOptionPane.showMessageDialog(null, "Student not found.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error fetching student details: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void issueBook(String bookId, String bookTitle, String studentName, String issueDate, String dueDate) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "INSERT INTO issued_books (book_id, book_title, issued_to, issue_date, due_date) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, Integer.parseInt(bookId));
            pstmt.setString(2, bookTitle);
            pstmt.setString(3, studentName);
            pstmt.setString(4, issueDate);
            pstmt.setString(5, dueDate);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Book issued successfully!");
                clearFields();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error issuing book: " + ex.getMessage());
            ex.printStackTrace();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Book ID must be a number.");
        }
    }

    private void clearFields() {
        bookIdField.setText("");
        bookTitleField.setText("");
        studentIdField.setText("");
        studentNameField.setText("");
        issueDateField.setText("");
        dueDateField.setText("");
    }

    public static void main(String[] args) {
        new IssuedBooks();
    }
}
