package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Admin extends JFrame implements ActionListener {

    JButton add_employee, add_room, add_driver, logout, back;

    Admin(){

        add_employee = new JButton("ADD EMPLOYEE");
        add_employee.setBounds(200,170,200,40);
        add_employee.setBackground(Color.BLACK);
        add_employee.setForeground(Color.WHITE);
        add_employee.setFont(new Font("Tahoma",Font.BOLD,20));
        add_employee.addActionListener(this);
        add(add_employee);

        add_room = new JButton("ADD ROOM");
        add_room.setBounds(200,300,200,40);
        add_room.setBackground(Color.BLACK);
        add_room.setForeground(Color.WHITE);
        add_room.setFont(new Font("Tahoma",Font.BOLD,20));
        add_room.addActionListener(this);
        add(add_room);

        add_driver = new JButton("ADD DRIVER");
        add_driver.setBounds(200,430,200,40);
        add_driver.setBackground(Color.BLACK);
        add_driver.setForeground(Color.WHITE);
        add_driver.setFont(new Font("Tahoma",Font.BOLD,20));
        add_driver.addActionListener(this);
        add(add_driver);

        logout = new JButton("LOG OUT");
        logout.setBounds(110,580,110,30);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.setFont(new Font("Tahoma",Font.BOLD,14));
        logout.addActionListener(this);
        add(logout);

        back = new JButton("BACK");
        back.setBounds(250,580,110,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma",Font.BOLD,14));
        back.addActionListener(this);
        add(back);

        ImageIcon m1 = new ImageIcon(ClassLoader.getSystemResource("icon/employees.png"));
        Image g1 = m1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon img = new ImageIcon(g1);
        JLabel label = new JLabel(img);
        label.setBounds(65,140,100,100);
        add(label);

        ImageIcon m2 = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image g2 = m2.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon img1 = new ImageIcon(g2);
        JLabel label1 = new JLabel(img1);
        label1.setBounds(65,275,100,100);
        add(label1);

        ImageIcon m3 = new ImageIcon(ClassLoader.getSystemResource("icon/driver.png"));
        Image g3 = m3.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon img2 = new ImageIcon(g3);
        JLabel label2 = new JLabel(img2);
        label2.setBounds(65,405,100,100);
        add(label2);

        setUndecorated(true);
        getContentPane().setBackground(new Color(100,10,100));
        setLayout(null);
        setSize(1280,676);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==add_employee){
            new AddEmployee();
        }
        else if(e.getSource()==add_room){
            new AddRoom();
        }
        else if(e.getSource()==add_driver){
            new AddDriver();
        }
        else if(e.getSource()==logout){
            System.exit(102);
        }
        else if(e.getSource()==back){
            new Dashboard();
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {

        new Admin();
    }
}
