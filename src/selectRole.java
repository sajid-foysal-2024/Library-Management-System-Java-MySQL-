import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.*;
import javax.swing.*;

public class selectRole extends JFrame implements ActionListener{
    JButton student,teacher;

    public selectRole() {
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("img.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(50, 50, 100, 100);


        
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 500, 500);  
        panel.setBackground(Color.BLACK);  
        panel.setLayout(null);
        
        JLabel text= new JLabel("Welcome to STEC library management system");
        text.setFont(new Font("Osward",Font.BOLD,38));
        text.setBounds(200,40,900,100);
        text.setForeground(Color.WHITE);
        add(text);

        JLabel text2= new JLabel("Select Role");
        text2.setFont(new Font("Osward",Font.BOLD,38));
        text2.setBounds(300,150,900,100);
        text2.setForeground(Color.WHITE);
        add(text2);

       
        panel.add(label);
        add(panel);
        student = new JButton("Sign in as Student");
        student.setBounds(300, 250, 230, 30);
        student.setBackground(Color.WHITE);
        student.setForeground(Color.BLACK);
        student.setFont(new Font("Arial", Font.PLAIN, 18));
        student.addActionListener(this); 
        panel.add(student);  

        teacher = new JButton("Sign in as Teacher");
        teacher.setBounds(300, 300, 230, 30);  
        teacher.setBackground(Color.WHITE);
        teacher.setForeground(Color.BLACK);
        teacher.setFont(new Font("Arial", Font.PLAIN, 18));
        teacher.addActionListener(this);  
        panel.add(teacher);  




      
        setSize(1100, 500);
        setVisible(true);
        setLocation(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==student){
             new StudentLogin();
           
            dispose();

        
    }
    else if(e.getSource()==teacher){
            new LibrarianLogin();
        
        dispose();
       

    }
}

    

    
}
