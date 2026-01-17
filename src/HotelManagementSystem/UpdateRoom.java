package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateRoom extends JFrame {

    Choice choice;
    JTextField roomNoText, availableText, cleanText, amountText, pendingAmountText;
    JButton update, chec, back;

    UpdateRoom(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,440);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/update.png"));
        Image image = img.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i1 = new ImageIcon(image);
        JLabel label = new JLabel(i1);
        label.setBounds(460,75,250,250);
        panel.add(label);

        JLabel check = new JLabel("Update Room Status");
        check.setBounds(260,11,270,30);
        check.setForeground(Color.WHITE);
        check.setFont(new Font("Tahoma", Font.BOLD,25));
        panel.add(check);

        JLabel id = new JLabel("ID");
        id.setBounds(25,100,50,14);
        id.setForeground(Color.WHITE);
        id.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(id);
        choice = new Choice();
        choice.setBounds(200,100,180,25);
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
        room.setBounds(25,150,100,20);
        room.setForeground(Color.WHITE);
        room.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(room);
        roomNoText = new JTextField();
        roomNoText.setBounds(200,150,180,25);
        roomNoText.setFont(new Font("Tahoma",Font.PLAIN,14));
        roomNoText.setForeground(Color.WHITE);
        roomNoText.setBackground(new Color(120,90,120));
        panel.add(roomNoText);

        JLabel available = new JLabel("Availability");
        available.setBounds(25,200,80,20);
        available.setForeground(Color.WHITE);
        available.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(available);
        availableText = new JTextField();
        availableText.setBounds(200,200,180,25);
        availableText.setFont(new Font("Tahoma",Font.PLAIN,14));
        availableText.setForeground(Color.WHITE);
        availableText.setBackground(new Color(120,90,120));
        panel.add(availableText);

        JLabel clean = new JLabel("Clean Status");
        clean.setBounds(25,250,150,20);
        clean.setFont(new Font("Tahoma",Font.BOLD,14));
        clean.setForeground(Color.WHITE);
        panel.add(clean);
        cleanText = new JTextField();
        cleanText.setBounds(200,250,180,25);
        cleanText.setFont(new Font("Tahoma",Font.PLAIN,14));
        cleanText.setForeground(Color.WHITE);
        cleanText.setBackground(new Color(120,90,120));
        panel.add(cleanText);


        update = new JButton("UPDATE");
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.setFont(new Font("Tahoma",Font.BOLD,14));
        update.setBounds(60,380,120,30);
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try{

                    Connect c = new Connect();
                    String status = cleanText.getText();
                    c.statement.executeUpdate("UPDATE room SET cleaning_status = '"+status+"' WHERE roomNo = "+roomNoText.getText());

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
        chec.setFont(new Font("Tahoma",Font.BOLD,14));
        chec.setBounds(340,380,120,30);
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
                    }

                    ResultSet resultSet1 = c.statement.executeQuery("SELECT * FROM room WHERE roomNo = '"+roomNoText.getText()+"'");
                    while(resultSet1.next()){

                        availableText.setText(resultSet1.getString("availability"));
                        cleanText.setText(resultSet1.getString("cleaning_status"));
                    }

                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        back = new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma",Font.BOLD,14));
        back.setBounds(610,380,120,30);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setLocation(373,110);
        setLayout(null);
        setSize(800,450);
        setVisible(true);

    }

    public static void main(String[] args) {
        new UpdateRoom();
    }
}
