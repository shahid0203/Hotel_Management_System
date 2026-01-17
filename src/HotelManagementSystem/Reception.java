package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {

    Reception(){

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(280,5,995,662);
        panel.setBackground(new Color(100,10,100));
        add(panel);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5,5,270,662);
        panel1.setBackground(new Color(100,10,100));
        add(panel1);

        JButton ncf = new JButton("New Customer Form");
        ncf.setBounds(30,30,210,30);
        ncf.setFont(new Font("Tahoma", Font.BOLD,14));
        ncf.setBackground(Color.BLACK);
        ncf.setForeground(Color.WHITE);
        panel1.add(ncf);
        ncf.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new NewCustomer();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton room = new JButton("Room");
        room.setBounds(30,70,210,30);
        room.setFont(new Font("Tahoma", Font.BOLD,14));
        room.setBackground(Color.BLACK);
        room.setForeground(Color.WHITE);
        panel1.add(room);
        room.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new Room();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton dept = new JButton("Department");
        dept.setBounds(30,110,210,30);
        dept.setFont(new Font("Tahoma", Font.BOLD,14));
        dept.setBackground(Color.BLACK);
        dept.setForeground(Color.WHITE);
        panel1.add(dept);
        dept.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new Department();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton allemp = new JButton("All Employee Info");
        allemp.setBounds(30,150,210,30);
        allemp.setFont(new Font("Tahoma", Font.BOLD,14));
        allemp.setBackground(Color.BLACK);
        allemp.setForeground(Color.WHITE);
        panel1.add(allemp);
        allemp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new Employee();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton cinfo = new JButton("Customer Info");
        cinfo.setBounds(30,190,210,30);
        cinfo.setFont(new Font("Tahoma", Font.BOLD,14));
        cinfo.setBackground(Color.BLACK);
        cinfo.setForeground(Color.WHITE);
        panel1.add(cinfo);
        cinfo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new CustomerInfo();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });


        JButton minfo = new JButton("Manager Info");
        minfo.setBounds(30,230,210,30);
        minfo.setFont(new Font("Tahoma", Font.BOLD,14));
        minfo.setBackground(Color.BLACK);
        minfo.setForeground(Color.WHITE);
        panel1.add(minfo);
        minfo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new ManagerInfo();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });


        JButton cout = new JButton("Check Out");
        cout.setBounds(30,270,210,30);
        cout.setFont(new Font("Tahoma", Font.BOLD,14));
        cout.setBackground(Color.BLACK);
        cout.setForeground(Color.WHITE);
        panel1.add(cout);
        cout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new CheckOut();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton updck = new JButton("Update Check-In Details");
        updck.setBounds(30,310,210,30);
        updck.setFont(new Font("Tahoma", Font.BOLD,14));
        updck.setBackground(Color.BLACK);
        updck.setForeground(Color.WHITE);
        panel1.add(updck);
        updck.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new UpdateCheck();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton urs = new JButton("Update Room Status");
        urs.setBounds(30,350,210,30);
        urs.setFont(new Font("Tahoma", Font.BOLD,14));
        urs.setBackground(Color.BLACK);
        urs.setForeground(Color.WHITE);
        panel1.add(urs);
        urs.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new UpdateRoom();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton pick = new JButton("Pick up Service");
        pick.setBounds(30,390,210,30);
        pick.setFont(new Font("Tahoma", Font.BOLD,14));
        pick.setBackground(Color.BLACK);
        pick.setForeground(Color.WHITE);
        panel1.add(pick);
        pick.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new PickUp();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton sroom = new JButton("Search Room");
        sroom.setBounds(30,430,210,30);
        sroom.setFont(new Font("Tahoma", Font.BOLD,14));
        sroom.setBackground(Color.BLACK);
        sroom.setForeground(Color.WHITE);
        panel1.add(sroom);
        sroom.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new SearchRoom();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton logOut = new JButton("LOG-OUT");
        logOut.setBounds(30,600,100,30);
        logOut.setFont(new Font("Tahoma", Font.BOLD,14));
        logOut.setBackground(Color.BLACK);
        logOut.setForeground(Color.WHITE);
        panel1.add(logOut);
        logOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    System.exit(200);
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton back = new JButton("BACK");
        back.setBounds(140,600,100,30);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel1.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    setVisible(false);
                    new Dashboard();
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        setUndecorated(true);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setSize(1280,676);
        setVisible(true);

    }


    public static void main(String[] args) {
        new Reception();
    }
}
