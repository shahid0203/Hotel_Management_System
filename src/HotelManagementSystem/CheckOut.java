package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class CheckOut extends JFrame {

    Choice choice;

    CheckOut(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,690,340);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        JLabel checkout = new JLabel("Check-Out");
        checkout.setBounds(280,15,120,25);
        checkout.setForeground(Color.WHITE);
        checkout.setFont(new Font("Tahoma", Font.BOLD,20));
        panel.add(checkout);

        JLabel customerId = new JLabel("Customer ID");
        customerId.setBounds(30,70,120,25);
        customerId.setForeground(Color.WHITE);
        customerId.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(customerId);
        choice = new Choice();
        choice.setBounds(200,70,190,25);
        choice.setBackground(new Color(120,90,120));
        choice.setFont(new Font("Tahoma", Font.PLAIN, 14));
        choice.setForeground(Color.WHITE);
        panel.add(choice);

        JLabel roomNo = new JLabel("Room Number");
        roomNo.setBounds(30,120,120,25);
        roomNo.setForeground(Color.WHITE);
        roomNo.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(roomNo);

        JLabel labelRoomNo = new JLabel();
        labelRoomNo.setBounds(200,120,190,25);
        labelRoomNo.setForeground(Color.WHITE);
        labelRoomNo.setFont(new Font("Tahoma", Font.PLAIN,14));
        panel.add(labelRoomNo);

        JLabel checkInTime = new JLabel("Check-In Time");
        checkInTime.setBounds(30,170,120,25);
        checkInTime.setForeground(Color.WHITE);
        checkInTime.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(checkInTime);

        JLabel labelCheckInTime = new JLabel();
        labelCheckInTime.setBounds(200,170,190,25);
        labelCheckInTime.setForeground(Color.WHITE);
        labelCheckInTime.setFont(new Font("Tahoma", Font.PLAIN,14));
        panel.add(labelCheckInTime);

        JLabel checkOutTime = new JLabel("Check-Out Time");
        checkOutTime.setBounds(30,220,120,25);
        checkOutTime.setForeground(Color.WHITE);
        checkOutTime.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(checkOutTime);

        Date date = new Date();

        JLabel labelCheckOutTime = new JLabel(""+date);
        labelCheckOutTime.setBounds(200,220,190,25);
        labelCheckOutTime.setForeground(Color.WHITE);
        labelCheckOutTime.setFont(new Font("Tahoma", Font.PLAIN,14));
        panel.add(labelCheckOutTime);

        try{

           Connect c = new Connect();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM customer");
            while(resultSet.next()){
                choice.add(resultSet.getString("number"));
                labelRoomNo.setText(resultSet.getString("room"));
                labelCheckInTime.setText(resultSet.getString("checkInTime"));

            }

        }catch (Exception e){
            e.printStackTrace();
        }

        JButton checkOut = new JButton("CHECK-OUT");
        checkOut.setBounds(60,280,120,30);
        checkOut.setForeground(Color.WHITE);
        checkOut.setBackground(Color.BLACK);
        checkOut.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(checkOut);
        checkOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Connect con = new Connect();
                try{

                    con.statement.executeUpdate("DELETE FROM customer WHERE number = '"+choice.getSelectedItem()+"'");
                    con.statement.executeUpdate("UPDATE room SET availability = 'Available' WHERE roomNo = '"+labelRoomNo.getText()+"'");
                    JOptionPane.showMessageDialog(null, "Done");
                    setVisible(false);

                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton check = new JButton("CHECK");
        check.setBounds(300,280,120,30);
        check.setForeground(Color.WHITE);
        check.setBackground(Color.BLACK);
        check.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Connect c = new Connect();
                try{
                    ResultSet resultSet = c.statement.executeQuery("SELECT * FROM customer WHERE number = '"+choice.getSelectedItem()+"'");
                    while(resultSet.next()){
                        labelRoomNo.setText(resultSet.getString("room"));
                        labelCheckInTime.setText(resultSet.getString("checkintime"));
                    }
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton back = new JButton("BACK");
        back.setBounds(500,280,120,30);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setLocation(420,170);
        setLayout(null);
        setSize(700,350);
        setVisible(true);

    }

    public static void main(String[] args) {
        new CheckOut();
    }

}
