package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class UpdateCheck extends JFrame {

    Choice choice;
    JTextField roomNoText, nameText, checkText, amountText, pendingAmountText;
    JButton update, chec, back;

    UpdateCheck(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,440);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/updated.png"));
        Image image = img.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i1 = new ImageIcon(image);
        JLabel label = new JLabel(i1);
        label.setBounds(470,75,250,250);
        panel.add(label);

        JLabel check = new JLabel("Check-In Details");
        check.setBounds(285,11,220,30);
        check.setForeground(Color.WHITE);
        check.setFont(new Font("Tahoma", Font.BOLD,25));
        panel.add(check);

        JLabel id = new JLabel("ID");
        id.setBounds(25,60,50,20);
        id.setForeground(Color.WHITE);
        id.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(id);
        choice = new Choice();
        choice.setBounds(200,60,200,25);
        choice.setBackground(new Color(120,90,120));
        choice.setFont(new Font("Tahoma", Font.PLAIN,14));
        panel.add(choice);

        try{

            Connect c = new Connect();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM customer");
            while(resultSet.next()){
                choice.add(resultSet.getString("number"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel room = new JLabel("Room Number");
        room.setBounds(25,100,100,20);
        room.setForeground(Color.WHITE);
        room.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(room);
        roomNoText = new JTextField();
        roomNoText.setBounds(200,100,200,25);
        roomNoText.setFont(new Font("Tahoma",Font.PLAIN,14));
        roomNoText.setForeground(Color.WHITE);
        roomNoText.setBackground(new Color(120,90,120));
        panel.add(roomNoText);

        JLabel name = new JLabel("Name");
        name.setBounds(25,140,50,20);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(name);
        nameText = new JTextField();
        nameText.setBounds(200,140,200,25);
        nameText.setFont(new Font("Tahoma",Font.PLAIN,14));
        nameText.setForeground(Color.WHITE);
        nameText.setBackground(new Color(120,90,120));
        panel.add(nameText);

        JLabel checkin = new JLabel("Checked In");
        checkin.setBounds(25,180,150,20);
        checkin.setFont(new Font("Tahoma",Font.BOLD,14));
        checkin.setForeground(Color.WHITE);
        panel.add(checkin);
        checkText = new JTextField();
        checkText.setBounds(200,180,200,25);
        checkText.setFont(new Font("Tahoma",Font.PLAIN,14));
        checkText.setForeground(Color.WHITE);
        checkText.setBackground(new Color(120,90,120));
        panel.add(checkText);

        JLabel amount = new JLabel("Amount Paid (Rs) ");
        amount.setBounds(25,220,150,20);
        amount.setFont(new Font("Tahoma",Font.BOLD,14));
        amount.setForeground(Color.WHITE);
        panel.add(amount);
        amountText = new JTextField();
        amountText.setBounds(200,220,200,25);
        amountText.setFont(new Font("Tahoma",Font.PLAIN,14));
        amountText.setForeground(Color.WHITE);
        amountText.setBackground(new Color(120,90,120));
        panel.add(amountText);

        JLabel pendingAmount = new JLabel("Pending Amount (Rs) ");
        pendingAmount.setBounds(25,260,160,20);
        pendingAmount.setFont(new Font("Tahoma",Font.BOLD,14));
        pendingAmount.setForeground(Color.WHITE);
        panel.add(pendingAmount);
        pendingAmountText = new JTextField();
        pendingAmountText.setBounds(200,260,200,25);
        pendingAmountText.setFont(new Font("Tahoma",Font.PLAIN,14));
        pendingAmountText.setForeground(Color.WHITE);
        pendingAmountText.setBackground(new Color(120,90,120));
        panel.add(pendingAmountText);

        update = new JButton("UPDATE");
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.setBounds(60,380,120,30);
        update.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try{

                  Connect c = new Connect();
                  String q = choice.getSelectedItem();
                  String room = roomNoText.getText();
                  String name = nameText.getText();
                  String checkin = checkText.getText();
                  String amount = amountText.getText();
                  c.statement.executeUpdate("UPDATE customer SET room = '"+room+"', name = '"+name+"', checkintime = '"+checkin+"', deposit = '"+amount+"' WHERE number = '"+q+"'");
                  JOptionPane.showMessageDialog(null, "Updated Successfully");
                  setVisible(false);

                }catch (Exception E){
                    E.printStackTrace();
                }

            }
        });

        chec = new JButton("CHECK");
        chec.setBackground(Color.BLACK);
        chec.setForeground(Color.WHITE);
        chec.setBounds(340,380,120,30);
        chec.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(chec);
        chec.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = choice.getSelectedItem();
                String q = "SELECT * FROM customer WHERE number = '"+id+"'";
                try{

                    Connect c = new Connect();
                    ResultSet resultSet = c.statement.executeQuery(q);

                    while(resultSet.next()){
                        roomNoText.setText(resultSet.getString("room"));
                        nameText.setText(resultSet.getString("name"));
                        checkText.setText(resultSet.getString("checkintime"));
                        amountText.setText(resultSet.getString("deposit"));
                    }

                    ResultSet resultSet1 = c.statement.executeQuery("SELECT * FROM room WHERE roomNo = '"+roomNoText.getText()+"'");
                    while(resultSet1.next()){
                        String price = resultSet1.getString("price");
                        int amountPaid = Integer.parseInt(price) - Integer.parseInt(amountText.getText());
                        pendingAmountText.setText(""+amountPaid);
                    }

                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        back = new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(610,380,120,30);
        back.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setLocation(377,115);
        setLayout(null);
        setSize(800,450);
        setVisible(true);

    }

    public static void main(String[] args) {
        new UpdateCheck();

    }
}
