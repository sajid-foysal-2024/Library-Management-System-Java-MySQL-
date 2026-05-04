import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewBookRequests extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    private JTable table;
    private DefaultTableModel model;

    public ViewBookRequests() {
        setTitle("View Book Requests");

        // Header
        JLabel header = new JLabel("Book Requests");
        header.setFont(new Font("Raleway", Font.BOLD, 30));
        header.setBounds(200, 20, 300, 40);
        add(header);

        // Table
        table = new JTable();
        model = new DefaultTableModel(new String[]{"Request ID", "Book Title", "Student ID", "Request Date"}, 0);
        table.setModel(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 100, 600, 300);
        add(scrollPane);

        // Load requests into the table
        loadRequests();

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(700, 500);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window
        setVisible(true);
    }

    private void loadRequests() {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM book_requests")) {

            while (rs.next()) {
                int requestId = rs.getInt("request_id");
                String bookTitle = rs.getString("book_title");
                int studentId = rs.getInt("student_id");
                String requestDate = rs.getString("request_date");

                model.addRow(new Object[]{requestId, bookTitle, studentId, requestDate});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading book requests: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> new ViewBookRequests());
    }
}