package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class NewCustomer extends JFrame implements ActionListener {
    JComboBox comboBox;
    JTextField t, t2, t3, t4;
    JRadioButton radio1, radio2;
    Choice c1;
    JLabel date;
    JButton add, back;

    NewCustomer(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,840,460);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/customer.png"));
        Image i1 = img.getImage().getScaledInstance(150,150, Image.SCALE_DEFAULT);
        ImageIcon img1 = new ImageIcon(i1);
        JLabel label = new JLabel(img1);
        label.setBounds(600,120,150,150);
        panel.add(label);

        JLabel Cname = new JLabel("New Customer Form");
        Cname.setBounds(160,-50,250,150);
        Cname.setForeground(Color.WHITE);
        Cname.setFont(new Font("Tahoma", Font.BOLD,20));
        panel.add(Cname);

        JLabel id = new JLabel("ID");
        id.setBounds(50,60,50,14);
        id.setFont(new Font("Tahoma",Font.BOLD,14));
        id.setForeground(Color.WHITE);
        panel.add(id);
        comboBox = new JComboBox(new String[] {"Passport", "Aadhar", "Voter Id", "Driving Licence"});
        comboBox.setBounds(300,60,200,25);
        comboBox.setFont(new Font("Tahoma",Font.PLAIN,14));
        comboBox.setForeground(Color.WHITE);
        comboBox.setBackground(new Color(120,90,120));
        panel.add(comboBox);

        JLabel name = new JLabel("Name");
        name.setBounds(50,100,100,14);
        name.setFont(new Font("Tahoma",Font.BOLD,14));
        name.setForeground(Color.WHITE);
        panel.add(name);
        t = new JTextField();
        t.setBounds(300,100,200,25);
        t.setFont(new Font("Tahoma",Font.PLAIN,14));
        t.setForeground(Color.WHITE);
        t.setBackground(new Color(120,90,120));
        panel.add(t);

        JLabel phone = new JLabel("Number");
        phone.setBounds(50,140,100,14);
        phone.setFont(new Font("Tahoma",Font.BOLD,14));
        phone.setForeground(Color.WHITE);
        panel.add(phone);
        t2 = new JTextField();
        t2.setBounds(300,140,200,25);
        t2.setFont(new Font("Tahoma",Font.PLAIN,14));
        t2.setForeground(Color.WHITE);
        t2.setBackground(new Color(120,90,120));
        panel.add(t2);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(50,180,100,14);
        gender.setFont(new Font("Tahoma", Font.BOLD,14));
        gender.setForeground(Color.WHITE);
        panel.add(gender);
        radio1 = new JRadioButton("Male");
        radio1.setBounds(297,180,70,14);
        radio1.setBackground(new Color(100,10,100));
        radio1.setFont(new Font("Tahoma", Font.PLAIN,14));
        radio1.setForeground(Color.WHITE);
        panel.add(radio1);

        radio2 = new JRadioButton("Female");
        radio2.setBounds(430,180,70,14);
        radio2.setBackground(new Color(100,10,100));
        radio2.setFont(new Font("Tahoma", Font.PLAIN,14));
        radio2.setForeground(Color.WHITE);
        panel.add(radio2);

        JLabel country = new JLabel("Country");
        country.setBounds(50,220,100,20);
        country.setFont(new Font("Tahoma",Font.BOLD,14));
        country.setForeground(Color.WHITE);
        panel.add(country);
        t3 = new JTextField();
        t3.setBounds(300,220,200,25);
        t3.setFont(new Font("Tahoma",Font.PLAIN,14));
        t3.setForeground(Color.WHITE);
        t3.setBackground(new Color(120,90,120));
        panel.add(t3);

        JLabel roomNo = new JLabel("Allocated Room Number");
        roomNo.setBounds(50,260,200,14);
        roomNo.setFont(new Font("Tahoma",Font.BOLD,14));
        roomNo.setForeground(Color.WHITE);
        panel.add(roomNo);
        c1 = new Choice();
        try{
            Connect c = new Connect();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM room");
            while(resultSet.next()){
                c1.add(resultSet.getString("roomNo"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        c1.setBounds(300,260,200,18);
        c1.setFont(new Font("Tahoma", Font.PLAIN,16));
        c1.setBackground(new Color(120,90,120));
        c1.setForeground(Color.WHITE);
        panel.add(c1);

        JLabel checkin = new JLabel("Checked In");
        checkin.setBounds(50,300,150,14);
        checkin.setFont(new Font("Tahoma",Font.BOLD,14));
        checkin.setForeground(Color.WHITE);
        panel.add(checkin);

        Date d = new Date();

        date = new JLabel(""+d);
        date.setBounds(300,300,200,14);
        date.setFont(new Font("Tahoma",Font.PLAIN,14));
        date.setForeground(Color.WHITE);
        panel.add(date);

        JLabel amt = new JLabel("Deposit");
        amt.setBounds(50,330,100,20);
        amt.setFont(new Font("Tahoma",Font.BOLD,14));
        amt.setForeground(Color.WHITE);
        panel.add(amt);
        t4 = new JTextField();
        t4.setBounds(300,330,200,25);
        t4.setFont(new Font("Tahoma",Font.PLAIN,14));
        t4.setForeground(Color.WHITE);
        t4.setBackground(new Color(120,90,120));
        panel.add(t4);

        add = new JButton("ADD");
        add.setBounds(150,400,100,30);
        add.setFont(new Font("Tahoma", Font.BOLD,14));
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("BACK");
        back.setBounds(310,400,100,30);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        setUndecorated(true);
        setLocation(350,100);
        setLayout(null);
        setSize(850,470);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == add){
            Connect c = new Connect();
            String radioBtn = null;
            if(radio1.isSelected()){
                radioBtn = "Male";
            }
            else if(radio2.isSelected()){
                radioBtn = "Female";
            }
            String doc = (String)comboBox.getSelectedItem();
            String num = t2.getText();
            String naam = t.getText();
            String rad = radioBtn;
            String con = t3.getText();
            String ch = c1.getSelectedItem();
            String time = date.getText();
            String depo = t4.getText();

            try{

                String q = "INSERT INTO customer VALUES ('"+doc+"', '"+num+"', '"+naam+"', '"+rad+"', '"+con+"', '"+ch+"', '"+time+"', '"+depo+"')";
                String q2 = "UPDATE room SET availability = 'Occupied' WHERE roomNo = "+ch;

                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q2);

                JOptionPane.showMessageDialog(null, "Added Successfully");
                setVisible(false);

            }catch (Exception E){
                E.printStackTrace();
            }

            }
             else {
                setVisible(false);
        }

    }

    public static void main(String[] args) {
        new NewCustomer();
    }
}
