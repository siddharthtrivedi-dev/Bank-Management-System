package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Signup2 extends JFrame implements ActionListener {
    JButton next;
    JComboBox comboBox, comboBox2, comboBox3, comboBox4, comboBox5;
    JTextField textPan, textAadhar;
    JRadioButton r1, r2, e1, e2;
    String formno;
    Signup2(String formno){
        super("Additional Details");
    //Bank Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/banklogo1.png"));
        Image i2 = i1 .getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(100,15,100,100);
        add(image);

        this.formno = formno;

    //Heading
        JLabel l1 = new JLabel("Page 2");
        l1.setFont(new Font("Ralway",Font.BOLD,22));
        l1.setBounds(380,40,600,40);
        add(l1);

        JLabel l2 = new JLabel("Additional Details");
        l2.setFont(new Font("Ralway",Font.BOLD,22));
        l2.setBounds(330,70,600,40);
        add(l2);
    //Religion
        JLabel l3 = new JLabel("Religion :");
        l3.setFont(new Font("Ralway",Font.BOLD,20));
        l3.setBounds(100,160,100,30);
        add(l3);

        String religion[] = {"Hindu","Muslim","Sikh","Christian","Others"};
        comboBox = new JComboBox(religion);
        comboBox.setBackground(new Color(252,208,76));
        comboBox.setFont(new Font("Ralway",Font.BOLD,14));
        comboBox.setBounds(350,160,320,30);
        add(comboBox);
    //Category
        JLabel l4 = new JLabel("Category :");
        l4.setFont(new Font("Ralway",Font.BOLD,20));
        l4.setBounds(100,210,100,30);
        add(l4);

        String category[] = {"General","OBC","SC","ST","Others"};
        comboBox2 = new JComboBox(category);
        comboBox2.setBackground(new Color(252,208,76));
        comboBox2.setFont(new Font("Ralway",Font.BOLD,14));
        comboBox2.setBounds(350,210,320,30);
        add(comboBox2);
    //Income
        JLabel l5 = new JLabel("Income :");
        l5.setFont(new Font("Ralway",Font.BOLD,20));
        l5.setBounds(100,260,100,30);
        add(l5);

        String income[] = {"Null","<1,50,000","<2,50,000","5,00,000","Upto 10,00,000","Above 10,00,000"};
        comboBox3 = new JComboBox(income);
        comboBox3.setBackground(new Color(252,208,76));
        comboBox3.setFont(new Font("Ralway",Font.BOLD,14));
        comboBox3.setBounds(350,260,320,30);
        add(comboBox3);
    //Education
        JLabel l6 = new JLabel("Education  :");
        l6.setFont(new Font("Ralway",Font.BOLD,20));
        l6.setBounds(100,310,150,30);
        add(l6);

        String education[] = {"Non-Graduate","Graduate","Post Graduate","Doctrate","Others"};
        comboBox4 = new JComboBox(education);
        comboBox4.setBackground(new Color(252,208,76));
        comboBox4.setFont(new Font("Ralway",Font.BOLD,14));
        comboBox4.setBounds(350,310,320,30);
        add(comboBox4);
    //Occupation
        JLabel l7 = new JLabel("Occupation  :");
        l7.setFont(new Font("Ralway",Font.BOLD,20));
        l7.setBounds(100,360,150,30);
        add(l7);

        String occupation[] = {"Salaried","Self-Employed","Business","Student","Retired","Others"};
        comboBox5 = new JComboBox(occupation);
        comboBox5.setBackground(new Color(252,208,76));
        comboBox5.setFont(new Font("Ralway",Font.BOLD,14));
        comboBox5.setBounds(350,360,320,30);
        add(comboBox5);
    //PAN number
        JLabel l8 = new JLabel("PAN Number :");
        l8.setFont(new Font("Ralway",Font.BOLD,20));
        l8.setBounds(100,410,150,30);
        add(l8);

        textPan = new JTextField();
        textPan.setFont(new Font("Ralway", Font.BOLD,14));
        textPan.setBounds(350,410,300,30);
        add(textPan);
    //Aadhar number
        JLabel l9 = new JLabel("Aadhar Number :");
        l9.setFont(new Font("Ralway",Font.BOLD,20));
        l9.setBounds(100,460,180,30);
        add(l9);

        textAadhar = new JTextField();
        textAadhar.setFont(new Font("Ralway", Font.BOLD,14));
        textAadhar.setBounds(350,460,300,30);
        add(textAadhar);
    //Senior Citizen
        JLabel l10 = new JLabel("Senior Citizen :");
        l10.setFont(new Font("Ralway",Font.BOLD,20));
        l10.setBounds(100,510,200,30);
        add(l10);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Ralway", Font.BOLD, 14));
        r1.setBackground(new Color(252,208,76));
        r1.setBounds(350,510,100,30);
        add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Ralway", Font.BOLD, 14));
        r2.setBackground(new Color(252,208,76));
        r2.setBounds(500,510,100,30);
        add(r2);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);
    //Existing Account
        JLabel l11 = new JLabel("Existing Account :");
        l11.setFont(new Font("Ralway",Font.BOLD,20));
        l11.setBounds(100,560,200,30);
        add(l11);

        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Ralway", Font.BOLD, 14));
        e1.setBackground(new Color(252,208,76));
        e1.setBounds(350,560,100,30);
        add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Ralway", Font.BOLD, 14));
        e2.setBackground(new Color(252,208,76));
        e2.setBounds(500,560,100,30);
        add(e2);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(e1);
        buttonGroup1.add(e2);
    //Form number
        JLabel l12 = new JLabel("Form no :");
        l12.setFont(new Font("Ralway",Font.BOLD,20));
        l12.setBounds(650,20,100,30);
        add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setFont(new Font("Ralway",Font.BOLD,20));
        l13.setBounds(750,20,100,30);
        add(l13);
    //Next Button
        next = new JButton("NEXT");
        next.setFont(new Font("Ralway", Font.BOLD,14));
        next.setBackground(Color.WHITE);
        next.setForeground(Color.BLACK);
        next.setBounds(620,620,100,30);
        next.addActionListener(this);
        add(next);

        setLayout(null);
        setSize(850,700);
        setLocation(380,35);
        getContentPane().setBackground(new Color(252,208,76));
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String rel = (String) comboBox.getSelectedItem();
        String cate = (String) comboBox2.getSelectedItem();
        String inc = (String) comboBox3.getSelectedItem();
        String edu = (String) comboBox4.getSelectedItem();
        String occ = (String) comboBox5.getSelectedItem();

        String pan = textPan.getText();
        String aadhar = textAadhar.getText();

        String scitizen = null;
        if (r1.isSelected()){
            scitizen = "Yes";
        } else if (r2.isSelected()) {
            scitizen = "No";
        }
        String eAccount = null;
        if (e1.isSelected()){
            eAccount = "Yes";
        } else if (e2.isSelected()) {
            eAccount = "No";
        }
        try{
            if (textPan.getText().equals("") || textAadhar.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill all the fields");
            }else {
                Conn c1 = new Conn();
                String q = "insert into signuptwo values('"+formno+"', '"+rel+"', '"+cate+"', '"+inc+"', '"+edu+"', '"+occ+"', '"+pan+"', '"+aadhar+"', '"+scitizen+"', '"+eAccount+"')";
                c1.statement.executeUpdate(q);
                new Signup3(formno);
                setVisible(false);
            }
        }catch (Exception E){
            E.printStackTrace();
        }
    }
    public static void main (String[] args){
        new Signup2("");
    }
}