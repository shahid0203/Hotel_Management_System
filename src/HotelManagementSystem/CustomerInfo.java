package HotelManagementSystem;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CustomerInfo extends JFrame {

    CustomerInfo(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,710,470);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(0,40,710,340);
        table.setBackground(new Color(120,90,120));
        table.setFont(new Font("Tahoma", Font.PLAIN,14));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{

            Connect c = new Connect();
            String q = "SELECT * FROM Customer";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel id = new JLabel("ID Proof");
        id.setBounds(15,11,70,14);
        id.setForeground(Color.WHITE);
        id.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(id);

        JLabel number = new JLabel("Number");
        number.setBounds(102,11,70,14);
        number.setForeground(Color.WHITE);
        number.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(number);

        JLabel name = new JLabel("Name");
        name.setBounds(200,11,70,14);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(name);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(285,11,70,14);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(gender);

        JLabel country = new JLabel("Country");
        country.setBounds(370,11,70,20);
        country.setForeground(Color.WHITE);
        country.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(country);

        JLabel roomNo = new JLabel("Room No.");
        roomNo.setBounds(453,11,70,20);
        roomNo.setForeground(Color.WHITE);
        roomNo.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(roomNo);

        JLabel chk = new JLabel("Time");
        chk.setBounds(555,11,150,20);
        chk.setForeground(Color.WHITE);
        chk.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(chk);

        JLabel deposit = new JLabel("Deposit");
        deposit.setBounds(630,11,70,20);
        deposit.setForeground(Color.WHITE);
        deposit.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(deposit);

        JButton back = new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBounds(555,410,120,30);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setLocation(410,100);
        setLayout(null);
        setSize(720,480);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CustomerInfo();
    }
}
