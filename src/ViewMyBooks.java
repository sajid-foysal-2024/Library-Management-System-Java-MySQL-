import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewMyBooks extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    private JTable table;
    private DefaultTableModel model;
    private int studentId; // To store the logged-in student's ID

    public ViewMyBooks(int studentId) {
        this.studentId = studentId; // Set the logged-in student's ID
        setTitle("View My Books");

        // Header
        JLabel header = new JLabel("My Books");
        header.setFont(new Font("Raleway", Font.BOLD, 30));
        header.setBounds(200, 20, 300, 40);
        add(header);

        // Table
        table = new JTable();
        model = new DefaultTableModel(new String[]{"Book ID", "Book Title", "Status", "Issue Date", "Return Date"}, 0);
        table.setModel(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 100, 600, 300);
        add(scrollPane);

        // Load books into the table
        loadBooks();

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(700, 500);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window
        setVisible(true);
    }

    private void loadBooks() {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Query to fetch issued and returned books for the logged-in student
            String query = "SELECT book_id, book_title, 'Issued' AS status, issue_date, NULL AS return_date FROM issued_books WHERE issued_to = ? " +
                    "UNION ALL " +
                    "SELECT book_id, book_title, 'Returned' AS status, issue_date, return_date FROM returned_books WHERE returned_by = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, studentId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int bookId = rs.getInt("book_id");
                String bookTitle = rs.getString("book_title");
                String status = rs.getString("status");
                String issueDate = rs.getString("issue_date");
                String returnDate = rs.getString("return_date");

                model.addRow(new Object[]{bookId, bookTitle, status, issueDate, returnDate});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading books: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Example: Pass the logged-in student's ID (e.g., 1)
        SwingUtilities.invokeLater(() -> new ViewMyBooks(1));
    }
}