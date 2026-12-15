package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main_Class extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7;
    String pin;
    main_Class(String pin){
        this.pin = pin;
    //ATM Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1 .getImage().getScaledInstance(1850,710,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1400,700);
        add(image);
    //Heading
        JLabel label1 = new JLabel("PLEASE SELECT YOUR TRANSACTION");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System",Font.BOLD,20));
        label1.setBounds(340,130,500,35);
        image.add(label1);
    //Deposit Button
        b1 = new JButton("DEPOSIT");
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.setBounds(270,230,150,25);
        b1.addActionListener(this);
        image.add(b1);
    //Cash Withdraw Button
        b2 = new JButton("CASH WITHDRAWAL");
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.WHITE);
        b2.setBounds(630,230,150,25);
        b2.addActionListener(this);
        image.add(b2);
    //Fast Cash Button
        b3 = new JButton("FAST CASH");
        b3.setBackground(new Color(65,125,128));
        b3.setForeground(Color.WHITE);
        b3.setBounds(270,270,150,25);
        b3.addActionListener(this);
        image.add(b3);
    //Mini Statement Button
        b4 = new JButton("MINI STATEMENT");
        b4.setBackground(new Color(65,125,128));
        b4.setForeground(Color.WHITE);
        b4.setBounds(630,270,150,25);
        b4.addActionListener(this);
        image.add(b4);
    //Pin change Button
        b5 = new JButton("PIN CHANGE");
        b5.setBackground(new Color(65,125,128));
        b5.setForeground(Color.WHITE);
        b5.setBounds(270,310,150,25);
        b5.addActionListener(this);
        image.add(b5);
    //Balance Enquiry Button
        b6 = new JButton("BALANCE ENQUIRY");
        b6.setBackground(new Color(65,125,128));
        b6.setForeground(Color.WHITE);
        b6.setBounds(630,310,150,25);
        b6.addActionListener(this);
        image.add(b6);
    //Exit Button
        b7 = new JButton("EXIT");
        b7.setBackground(new Color(65,125,128));
        b7.setForeground(Color.WHITE);
        b7.setBounds(630,350,150,25);
        b7.addActionListener(this);
        image.add(b7);

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            new Deposit(pin);
            setVisible(false);

        } else if (e.getSource()==b7) {
            System.exit(0);

        } else if (e.getSource()==b2) {
            new Withdrawl(pin);
            setVisible(false);

        } else if (e.getSource()==b3) {
            new FastCash(pin);
            setVisible(false);

        } else if (e.getSource()==b4) {
            new mini(pin);
            setVisible(false);

        } else if (e.getSource()==b5) {
            new Pin(pin);
            setVisible(false);

        } else if (e.getSource()==b6) {
            new BalanceEnquiry(pin);
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new main_Class("");
    }
}
