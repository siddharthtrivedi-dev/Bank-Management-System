package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JLabel label1, label2, label3;
    JTextField textfield2;
    JPasswordField passwordfield3;
    JButton button1, button2, button3;

    Login(){
    //Bank Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/banklogo1.png"));
        Image i2 = i1 .getImage().getScaledInstance(170,120,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(320,5,200,150);
        add(image);
    //Headings
        label1 = new JLabel("WELCOME TO THE BANK");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("AvantGarde", Font.BOLD,35));
        label1.setBounds(200,125,450,40);
        add(label1);
    //Card No.
        label2 = new JLabel("Card No. :");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Ralway", Font.BOLD,28));
        label2.setBounds(150,210,375,30);
        add(label2);

        textfield2 = new JTextField(15);
        textfield2.setBounds(335,210,230,30);
        textfield2.setFont(new Font("Arial", Font.BOLD,14));
        add(textfield2);
    //Password
        label3 = new JLabel("Password :");
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("Ralway", Font.BOLD,28));
        label3.setBounds(150,270,375,30);
        add(label3);

        passwordfield3 = new JPasswordField(15);
        passwordfield3.setBounds(335,270,230,30);
        passwordfield3.setFont(new Font("Arial", Font.BOLD,14));
        add(passwordfield3);
    //Login Button
        button1 = new JButton("Login");
        button1.setFont(new Font("Arial", Font.BOLD, 14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300,350,100,30);
        button1.addActionListener(this);
        add(button1);
    //Clear Button
        button2 = new JButton("Clear");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430,350,100,30);
        button2.addActionListener(this);
        add(button2);
    //Sign up Button
        button3 = new JButton("Sign up");
        button3.setFont(new Font("Arial", Font.BOLD, 14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300,400,230,30);
        button3.addActionListener(this);
        add(button3);
    //Background Image
        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbgg.png"));
        Image iii2 = iii1 .getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage = new JLabel(iii3);
        iiimage.setBounds(0,0,850,480);
        add(iiimage);

        setLayout(null);
        setSize(850,480);
        setLocation(250,150);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        try{
            if(e.getSource()==button1) {
                Conn c = new Conn();
                String cardno = textfield2.getText();
                String pin = passwordfield3.getText();
                String q = "select * from login where card_number = '"+cardno+"' and pin = '"+pin+"'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()){
                    setVisible(false);
                    new main_Class(pin);
                }else {
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or Password");
                }
            }else if (e.getSource() == button2){
                textfield2.setText("");
                passwordfield3.setText("");
            }else if (e.getSource() == button3){
                new Signup();
                setVisible(false);
            }
        }catch(Exception E){
            E.printStackTrace();
        }

    }
    public static void main(String[] args) {
        new Login();
    }
}