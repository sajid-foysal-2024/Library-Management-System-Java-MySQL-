import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StudentDashboard extends JFrame implements ActionListener {
    JButton viewProfile, editProfile, issuedBooks, returnBooks, requestBooks;

    public StudentDashboard() {
        setTitle("Student Dashboard");


        JLabel header = new JLabel("Student Dashboard");
        header.setFont(new Font("Raleway", Font.BOLD, 30));
        header.setBounds(230, 20, 400, 40);
        add(header);


        viewProfile = new JButton("View Profile");
        viewProfile.setFont(new Font("Raleway", Font.BOLD, 18));
        viewProfile.setBackground(Color.BLACK);
        viewProfile.setForeground(Color.WHITE);
        viewProfile.setBounds(50, 100, 200, 50);
        viewProfile.addActionListener(this);
        add(viewProfile);


        editProfile = new JButton("Edit Profile");
        editProfile.setFont(new Font("Raleway", Font.BOLD, 18));
        editProfile.setBackground(Color.BLACK);
        editProfile.setForeground(Color.WHITE);
        editProfile.setBounds(50, 180, 200, 50);
        editProfile.addActionListener(this);
        add(editProfile);


        issuedBooks = new JButton("History");
        issuedBooks.setFont(new Font("Raleway", Font.BOLD, 18));
        issuedBooks.setBackground(Color.BLACK);
        issuedBooks.setForeground(Color.WHITE);
        issuedBooks.setBounds(50, 260, 200, 50);
        issuedBooks.addActionListener(this);
        add(issuedBooks);


        returnBooks = new JButton("Return Books");
        returnBooks.setFont(new Font("Raleway", Font.BOLD, 18));
        returnBooks.setBackground(Color.BLACK);
        returnBooks.setForeground(Color.WHITE);
        returnBooks.setBounds(50, 340, 200, 50);
        returnBooks.addActionListener(this);
        add(returnBooks);


        requestBooks = new JButton("Request for Books");
        requestBooks.setFont(new Font("Raleway", Font.BOLD, 18));
        requestBooks.setBackground(Color.BLACK);
        requestBooks.setForeground(Color.WHITE);
        requestBooks.setBounds(50, 420, 200, 50);
        requestBooks.addActionListener(this);
        add(requestBooks);


        ImageIcon icon = new ImageIcon("img3.jpg");
        Image image = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH); // Resize image
        JLabel imageLabel = new JLabel(new ImageIcon(image));
        imageLabel.setBounds(300, 100, 300, 400); // Position the image at the right of buttons
        add(imageLabel);


        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(700, 600);
        setLocation(400, 100);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == viewProfile) {
            ViewProfile viewProfile1 = new ViewProfile();

        } else if (e.getSource() == editProfile) {
            EditProfileStudents editProfileStudents = new EditProfileStudents();

        } else if (e.getSource() == issuedBooks) {
            new ViewMyBooks(1);

        } else if (e.getSource() == returnBooks) {
            new ReturnBook();

        } else if (e.getSource() == requestBooks) {
            new RequestBook();

        }
    }

    public static void main(String[] args) {
        new StudentDashboard();
    }
}
