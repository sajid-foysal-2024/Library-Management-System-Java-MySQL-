import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import javax.swing.*;

public class signupTwo extends JFrame implements ActionListener {
    long random;
    JTextField namTextField, fnamTextField, dobTextField, enamTextField, addressTextField, cityTextField, stateTextField, pinTextField;
    JRadioButton male, female, married, unmarried;
    JButton signupButton;

    public signupTwo() {
        Random ran = new Random();
        random = Math.abs((ran.nextLong() % 9000L) + 1000L);

        JLabel formo = new JLabel("APPLICATION FORM NO. " + random);
        formo.setFont(new Font("Raleway", Font.BOLD, 38));
        formo.setBounds(140, 20, 600, 40);
        add(formo);

        JLabel personalDetails = new JLabel("Page 1 : Personal Details");
        personalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personalDetails.setBounds(290, 80, 400, 30);
        add(personalDetails);

        JLabel name = new JLabel("Name :");
        name.setFont(new Font("Raleway", Font.BOLD, 22));
        name.setBounds(100, 140, 100, 30);
        add(name);

        namTextField = new JTextField();
        namTextField.setFont(new Font("Raleway", Font.BOLD, 20));
        namTextField.setBounds(300, 140, 400, 30);
        add(namTextField);

        JLabel father = new JLabel("Father Name :");
        father.setFont(new Font("Raleway", Font.BOLD, 22));
        father.setBounds(100, 190, 200, 30);
        add(father);

        fnamTextField = new JTextField();
        fnamTextField.setFont(new Font("Raleway", Font.BOLD, 20));
        fnamTextField.setBounds(300, 190, 400, 30);
        add(fnamTextField);

        JLabel dob = new JLabel("Date of Birth:");
        dob.setFont(new Font("Raleway", Font.BOLD, 22));
        dob.setBounds(100, 240, 200, 30);
        add(dob);

        dobTextField = new JTextField();
        dobTextField.setFont(new Font("Raleway", Font.BOLD, 20));
        dobTextField.setBounds(300, 240, 400, 30);
        add(dobTextField);

        JLabel gender = new JLabel("Gender :");
        gender.setFont(new Font("Raleway", Font.BOLD, 22));
        gender.setBounds(100, 290, 200, 30);
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(300, 290, 100, 30);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(450, 290, 120, 30);
        add(female);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JLabel emil = new JLabel("Email :");
        emil.setFont(new Font("Raleway", Font.BOLD, 22));
        emil.setBounds(100, 340, 200, 30);
        add(emil);

        enamTextField = new JTextField();
        enamTextField.setFont(new Font("Raleway", Font.BOLD, 20));
        enamTextField.setBounds(300, 340, 400, 30);
        add(enamTextField);

        JLabel marit = new JLabel("Marital Status :");
        marit.setFont(new Font("Raleway", Font.BOLD, 22));
        marit.setBounds(100, 390, 200, 30);
        add(marit);

        married = new JRadioButton("Married");
        married.setBounds(300, 390, 100, 30);
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450, 390, 100, 30);
        add(unmarried);

        ButtonGroup marriageGroup = new ButtonGroup();
        marriageGroup.add(married);
        marriageGroup.add(unmarried);

        JLabel address = new JLabel("Address :");
        address.setFont(new Font("Raleway", Font.BOLD, 22));
        address.setBounds(100, 440, 200, 30);
        add(address);

        addressTextField = new JTextField();
        addressTextField.setFont(new Font("Raleway", Font.BOLD, 20));
        addressTextField.setBounds(300, 440, 400, 30);
        add(addressTextField);

        JLabel city = new JLabel("City :");
        city.setFont(new Font("Raleway", Font.BOLD, 22));
        city.setBounds(100, 490, 200, 30);
        add(city);

        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Raleway", Font.BOLD, 20));
        cityTextField.setBounds(300, 490, 400, 30);
        add(cityTextField);

        JLabel state = new JLabel("State :");
        state.setFont(new Font("Raleway", Font.BOLD, 22));
        state.setBounds(100, 540, 200, 30);
        add(state);

        stateTextField = new JTextField();
        stateTextField.setFont(new Font("Raleway", Font.BOLD, 20));
        stateTextField.setBounds(300, 540, 400, 30);
        add(stateTextField);

        JLabel pincode = new JLabel("Pincode :");
        pincode.setFont(new Font("Raleway", Font.BOLD, 22));
        pincode.setBounds(100, 590, 200, 30);
        add(pincode);

        pinTextField = new JTextField();
        pinTextField.setFont(new Font("Raleway", Font.BOLD, 20));
        pinTextField.setBounds(300, 590, 400, 30);
        add(pinTextField);

        signupButton = new JButton("SignUp");
        signupButton.setBackground(Color.BLACK);
        signupButton.setForeground(Color.WHITE);
        signupButton.setFont(new Font("Raleway", Font.BOLD, 14));
        signupButton.setBounds(600, 640, 120, 50);
        signupButton.addActionListener(this);
        add(signupButton);

        getContentPane().setBackground(Color.WHITE);

        setSize(850, 800);
        setLocation(350, 10);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String name = namTextField.getText();
        String fatherName = fnamTextField.getText();
        String dob = dobTextField.getText();
        String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "";
        String email = enamTextField.getText();
        String maritalStatus = married.isSelected() ? "Married" : unmarried.isSelected() ? "Unmarried" : "";
        String address = addressTextField.getText();
        String city = cityTextField.getText();
        String state = stateTextField.getText();
        String pincode = pinTextField.getText();

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/signupApp", "root", "73811");
            String query = "INSERT INTO users (application_no, name, father_name, dob, gender, email, marital_status, address, city, state, pincode) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setLong(1, random);
            pstmt.setString(2, name);
            pstmt.setString(3, fatherName);
            pstmt.setString(4, dob);
            pstmt.setString(5, gender);
            pstmt.setString(6, email);
            pstmt.setString(7, maritalStatus);
            pstmt.setString(8, address);
            pstmt.setString(9, city);
            pstmt.setString(10, state);
            pstmt.setString(11, pincode);
            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Signup Successful!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new signupTwo();
    }
}
