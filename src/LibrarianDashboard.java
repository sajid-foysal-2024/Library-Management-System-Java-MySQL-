import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LibrarianDashboard extends JFrame implements ActionListener {
    JButton issuedBooks, returnBooks, addBooks, viewBookRequests, editProfile, viewUsers;

    public LibrarianDashboard() {
        setTitle("Librarian Dashboard");

        JLabel header = new JLabel("Librarian Dashboard");
        header.setFont(new Font("Raleway", Font.BOLD, 30));
        header.setBounds(200, 20, 400, 40);
        add(header);

        issuedBooks = new JButton("Issued Books");
        issuedBooks.setFont(new Font("Raleway", Font.BOLD, 18));
        issuedBooks.setBackground(Color.BLACK);
        issuedBooks.setForeground(Color.WHITE);
        issuedBooks.setBounds(50, 100, 200, 50);
        issuedBooks.addActionListener(this);
        add(issuedBooks);

        returnBooks = new JButton("Return Books");
        returnBooks.setFont(new Font("Raleway", Font.BOLD, 18));
        returnBooks.setBackground(Color.BLACK);
        returnBooks.setForeground(Color.WHITE);
        returnBooks.setBounds(50, 180, 200, 50);
        returnBooks.addActionListener(this);
        add(returnBooks);

        addBooks = new JButton("Add Books");
        addBooks.setFont(new Font("Raleway", Font.BOLD, 18));
        addBooks.setBackground(Color.BLACK);
        addBooks.setForeground(Color.WHITE);
        addBooks.setBounds(50, 260, 200, 50);
        addBooks.addActionListener(this);
        add(addBooks);

        viewBookRequests = new JButton("View Book Requests");
        viewBookRequests.setFont(new Font("Raleway", Font.BOLD, 18));
        viewBookRequests.setBackground(Color.BLACK);
        viewBookRequests.setForeground(Color.WHITE);
        viewBookRequests.setBounds(50, 340, 200, 50);
        viewBookRequests.addActionListener(this);
        add(viewBookRequests);

        editProfile = new JButton("Edit Profile");
        editProfile.setFont(new Font("Raleway", Font.BOLD, 18));
        editProfile.setBackground(Color.BLACK);
        editProfile.setForeground(Color.WHITE);
        editProfile.setBounds(50, 420, 200, 50);
        editProfile.addActionListener(this);
        add(editProfile);

        viewUsers = new JButton("View Users");
        viewUsers.setFont(new Font("Raleway", Font.BOLD, 18));
        viewUsers.setBackground(Color.BLACK);
        viewUsers.setForeground(Color.WHITE);
        viewUsers.setBounds(50, 500, 200, 50);
        viewUsers.addActionListener(this);
        add(viewUsers);

        try {
            ImageIcon icon = new ImageIcon("img3.jpg"); // Ensure this path is correct
            Image image = icon.getImage().getScaledInstance(300, 400, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(image));
            imageLabel.setBounds(300, 100, 300, 400);
            add(imageLabel);
        } catch (Exception ex) {
            System.err.println("Error loading image: " + ex.getMessage());
        }

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(700, 700);
        setLocation(400, 100);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == issuedBooks) {
            new IssuedBooks();
        } else if (e.getSource() == returnBooks) {
            new ReturnBook();
        } else if (e.getSource() == addBooks) {
            new AddBook();
        } else if (e.getSource() == viewBookRequests) {
            new ViewBookRequests();
        } else if (e.getSource() == editProfile) {
            // Navigate to Edit Profile screen
             new EditProfileLibrarian();
        } else if (e.getSource() == viewUsers) {
            JOptionPane.showMessageDialog(this, "Feature not implemented yet!");
        }
    }

    public static void main(String[] args) {
        new LibrarianDashboard();
    }
}
