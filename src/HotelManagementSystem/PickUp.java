package HotelManagementSystem;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class PickUp extends JFrame {

    JButton display, back;

    PickUp(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,710,520);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        JLabel pickup = new JLabel("Pick-Up Service");
        pickup.setBounds(270,11,160,25);
        pickup.setForeground(Color.WHITE);
        pickup.setFont(new Font("Tahoma", Font.BOLD,20));
        panel.add(pickup);

        JLabel cartype = new JLabel("Type of Car");
        cartype.setBounds(30,80,120,20);
        cartype.setForeground(Color.WHITE);
        cartype.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(cartype);

        Choice choice = new Choice();
        choice.setBounds(180,80,200,25);
        choice.setBackground(new Color(120,90,120));
        choice.setForeground(Color.WHITE);
        choice.setFont(new Font("Tahoma", Font.PLAIN,16));
        panel.add(choice);

        try{
            Connect c = new Connect();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM driver");
            while(resultSet.next()){
                choice.add(resultSet.getString("carname"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JTable table = new JTable();
        table.setBounds(0,165,720,260);
        table.setBackground(new Color(120,90,120));
        table.setFont(new Font("Tahoma", Font.PLAIN,14));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{

            Connect c = new Connect();
            String q = "SELECT * FROM driver";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel name = new JLabel("Name");
        name.setBounds(30,140,50,14);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(name);

        JLabel age = new JLabel("Age");
        age.setBounds(140,140,50,20);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(230,140,50,14);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(gender);

        JLabel type = new JLabel("Type");
        type.setBounds(340,140,50,20);
        type.setForeground(Color.WHITE);
        type.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(type);

        JLabel cname = new JLabel("Car Name");
        cname.setBounds(425,140,80,14);
        cname.setForeground(Color.WHITE);
        cname.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(cname);

        JLabel avl = new JLabel("Available");
        avl.setBounds(535,140,70,14);
        avl.setForeground(Color.WHITE);
        avl.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(avl);

        JLabel location = new JLabel("Location");
        location.setBounds(625,140,70,14);
        location.setForeground(Color.WHITE);
        location.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(location);

        display = new JButton("DISPLAY");
        display.setBounds(200,455,100,30);
        display.setFont(new Font("Tahoma", Font.BOLD,14));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        panel.add(display);

        display.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q = "SELECT * FROM driver WHERE carname = '"+ choice.getSelectedItem()+"'";
                try{

                    Connect c = new Connect();
                    ResultSet resultSet = c.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));

                }catch (Exception E){
                    E.printStackTrace();
                }

            }
        });

        back = new JButton("BACK");
        back.setBounds(420,455,100,30);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setLocation(417,75);
        setLayout(null);
        setSize(720,530);
        setVisible(true);

    }

    public static void main(String[] args) {
        new PickUp();
    }
}
