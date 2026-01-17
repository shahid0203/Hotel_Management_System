package HotelManagementSystem;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {

    JTable table;
    JButton back;

    Room(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,490);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        table = new JTable();
        table.setBounds(0,45,790,365);
        table.setBackground(new Color(120,90,120));
        table.setFont(new Font("Tahoma", Font.PLAIN,14));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{

            Connect c = new Connect();
            String roomInfo = "SELECT * FROM room";
            ResultSet resultSet = c.statement.executeQuery(roomInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        back = new JButton("BACK");
        back.setBounds(640,435,120,30);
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

        JLabel room = new JLabel("Room No.");
        room.setBounds(45,15,80,20);
        room.setForeground(Color.WHITE);
        room.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(room);

        JLabel available = new JLabel("Availability");
        available.setBounds(197,15,80,20);
        available.setForeground(Color.WHITE);
        available.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(available);

        JLabel clean = new JLabel("Clean Status");
        clean.setBounds(347,15,100,20);
        clean.setForeground(Color.WHITE);
        clean.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(clean);

        JLabel price = new JLabel("Price");
        price.setBounds(535,15,80,20);
        price.setForeground(Color.WHITE);
        price.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(price);

        JLabel bed = new JLabel("Bed Type");
        bed.setBounds(672,15,100,19);
        bed.setForeground(Color.WHITE);
        bed.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(bed);

        setUndecorated(true);
        setLayout(null);
        setLocation(375,90);
        setSize(800,500);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Room();
    }
}
