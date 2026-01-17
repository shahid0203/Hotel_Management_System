package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRoom extends JFrame implements ActionListener {

    JTextField t, t3;
    JComboBox t2, t4, t5;
    JButton b1, b2;

        AddRoom(){

            JPanel panel = new JPanel();
            panel.setBounds(5,5,690,390);
            panel.setBackground(new Color(100,10,100));
            panel.setLayout(null);
            add(panel);

            JLabel l1 = new JLabel("Add Rooms");
            l1.setBounds(280,10,150,25);
            l1.setFont(new Font("Tahoma",Font.BOLD,22));
            l1.setForeground(Color.WHITE);
            panel.add(l1);

            JLabel l2 = new JLabel("Room Number");
            l2.setBounds(55,70,150,22);
            l2.setFont(new Font("Tahoma",Font.BOLD,14));
            l2.setForeground(Color.WHITE);
            panel.add(l2);
            t = new JTextField();
            t.setBounds(200,70,155,25);
            t.setFont(new Font("Tahoma",Font.PLAIN,14));
            t.setForeground(Color.WHITE);
            t.setBackground(new Color(120,90,120));
            panel.add(t);

            JLabel l3 = new JLabel("Availability");
            l3.setBounds(55,110,150,22);
            l3.setFont(new Font("Tahoma",Font.BOLD,14));
            l3.setForeground(Color.WHITE);
            panel.add(l3);
            t2 = new JComboBox(new String[] {"Available", "Occupied"});
            t2.setBounds(200,110,155,25);
            t2.setFont(new Font("Tahoma",Font.PLAIN,14));
            t2.setForeground(Color.WHITE);
            t2.setBackground(new Color(120,90,120));
            panel.add(t2);

            JLabel l4 = new JLabel("Price");
            l4.setBounds(55,150,150,22);
            l4.setFont(new Font("Tahoma",Font.BOLD,14));
            l4.setForeground(Color.WHITE);
            panel.add(l4);
            t3 = new JTextField();
            t3.setBounds(200,150,155,25);
            t3.setFont(new Font("Tahoma",Font.PLAIN,14));
            t3.setForeground(Color.WHITE);
            t3.setBackground(new Color(120,90,120));
            panel.add(t3);

            JLabel l5 = new JLabel("Cleaning Status");
            l5.setBounds(55,190,150,22);
            l5.setFont(new Font("Tahoma",Font.BOLD,14));
            l5.setForeground(Color.WHITE);
            panel.add(l5);
            t4 = new JComboBox(new String[] {"Cleaned", "Dirty"});
            t4.setBounds(200,190,155,25);
            t4.setFont(new Font("Tahoma",Font.PLAIN,14));
            t4.setForeground(Color.WHITE);
            t4.setBackground(new Color(120,90,120));
            panel.add(t4);

            JLabel l6 = new JLabel("Bed Type");
            l6.setBounds(55,230,150,22);
            l6.setFont(new Font("Tahoma",Font.BOLD,14));
            l6.setForeground(Color.WHITE);
            panel.add(l6);
            t5 = new JComboBox(new String[] {"Single Bed", "Double Bed"});
            t5.setBounds(200,230,155,25);
            t5.setFont(new Font("Tahoma",Font.PLAIN,14));
            t5.setForeground(Color.WHITE);
            t5.setBackground(new Color(120,90,120));
            panel.add(t5);

            b1 = new JButton("ADD");
            b1.setBounds(80,320,111,33);
            b1.setFont(new Font("Tahoma", Font.BOLD,14));
            b1.setBackground(Color.BLACK);
            b1.setForeground(Color.WHITE);
            b1.addActionListener(this);
            panel.add(b1);

            b2 = new JButton("BACK");
            b2.setBounds(220,320,111,33);
            b2.setFont(new Font("Tahoma", Font.BOLD,14));
            b2.setBackground(Color.BLACK);
            b2.setForeground(Color.WHITE);
            b2.addActionListener(this);
            panel.add(b2);

            ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/roomser.png"));
            Image image = img.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
            ImageIcon i1 = new ImageIcon(image);
            JLabel label = new JLabel(i1);
            label.setBounds(430,75,200,200);
            panel.add(label);

            setUndecorated(true);
            setLocation(480,140);
            setLayout(null);
            setSize(700,400);
            setVisible(true);
        }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            try{
                Connect c = new Connect();
                String room = t.getText();
                String ava = (String) t2.getSelectedItem();
                String status = (String) t4.getSelectedItem();
                String price = t3.getText();
                String type = (String) t5.getSelectedItem();

                String q = "INSERT INTO room VALUES ('"+room+"', '"+ava+"', '"+status+"', '"+price+"', '"+type+"')";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null, "Room Added Successfully");
                this.setVisible(false);

            }catch(Exception E){
                E.printStackTrace();
            }
        }
        else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
            new AddRoom();
        }
    }
