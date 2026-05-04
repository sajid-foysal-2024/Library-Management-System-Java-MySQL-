import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class AddBook extends JFrame implements ActionListener {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "73811";

    JTextField bookIdField, bookTitleField, authorField, publisherField, quantityField;
    JButton addButton, cancelButton;

    public AddBook() {
        setTitle("Add a Book");

        JLabel titleLabel = new JLabel("Add a New Book");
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

        // Author
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        authorLabel.setBounds(50, 200, 150, 30);
        add(authorLabel);

        authorField = new JTextField();
        authorField.setFont(new Font("Raleway", Font.PLAIN, 16));
        authorField.setBounds(200, 200, 200, 30);
        add(authorField);

        // Publisher
        JLabel publisherLabel = new JLabel("Publisher:");
        publisherLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        publisherLabel.setBounds(50, 250, 150, 30);
        add(publisherLabel);

        publisherField = new JTextField();
        publisherField.setFont(new Font("Raleway", Font.PLAIN, 16));
        publisherField.setBounds(200, 250, 200, 30);
        add(publisherField);

        // Quantity
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        quantityLabel.setBounds(50, 300, 150, 30);
        add(quantityLabel);

        quantityField = new JTextField();
        quantityField.setFont(new Font("Raleway", Font.PLAIN, 16));
        quantityField.setBounds(200, 300, 200, 30);
        add(quantityField);

        // Add Button
        addButton = new JButton("Add Book");
        addButton.setFont(new Font("Raleway", Font.BOLD, 18));
        addButton.setBackground(Color.BLACK);
        addButton.setForeground(Color.WHITE);
        addButton.setBounds(50, 400, 150, 40);
        addButton.addActionListener(this);
        add(addButton);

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
        setLocation(400, 150);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String bookId = bookIdField.getText();
            String bookTitle = bookTitleField.getText();
            String author = authorField.getText();
            String publisher = publisherField.getText();
            String quantity = quantityField.getText();

            if (bookId.isEmpty() || bookTitle.isEmpty() || author.isEmpty() || publisher.isEmpty() || quantity.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields.");
            } else {
                addBook(bookId, bookTitle, author, publisher, quantity);
            }
        } else if (e.getSource() == cancelButton) {
            this.dispose();
        }
    }

    private void addBook(String bookId, String bookTitle, String author, String publisher, String quantity) {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "INSERT INTO books (book_id, title, author, publisher, quantity) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, Integer.parseInt(bookId));
            pstmt.setString(2, bookTitle);
            pstmt.setString(3, author);
            pstmt.setString(4, publisher);
            pstmt.setInt(5, Integer.parseInt(quantity));

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Book added successfully!");
                clearFields();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error adding book: " + ex.getMessage());
            ex.printStackTrace();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Book ID and Quantity must be numbers.");
        }
    }

    private void clearFields() {
        bookIdField.setText("");
        bookTitleField.setText("");
        authorField.setText("");
        publisherField.setText("");
        quantityField.setText("");
    }

    public static void main(String[] args) {
        new AddBook();
    }
}

