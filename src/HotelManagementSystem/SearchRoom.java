package HotelManagementSystem;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchRoom extends JFrame implements ActionListener {

    JCheckBox checkBox;
    Choice choice;
    JTable table;
    JButton add, back;

    SearchRoom(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,640,470);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        JLabel searchForRoom = new JLabel("Search For Room");
        searchForRoom.setBounds(205,10,220,30);
        searchForRoom.setForeground(Color.WHITE);
        searchForRoom.setFont(new Font("Tahoma", Font.BOLD,25));
        panel.add(searchForRoom);

        JLabel rbt = new JLabel("Bed Type");
        rbt.setBounds(60,62,80,20);
        rbt.setForeground(Color.WHITE);
        rbt.setFont(new Font("Tahoma", Font.BOLD,16));
        panel.add(rbt);
        choice = new Choice();
        choice.add("Single Bed");
        choice.add("Double Bed");
        choice.setBackground(new Color(120,90,120));
        choice.setBounds(150,60,120,20);
        choice.setFont(new Font("Tahoma", Font.PLAIN,16));
        panel.add(choice);

        JLabel rn = new JLabel("Room Number");
        rn.setBounds(13,110,100,20);
        rn.setForeground(Color.WHITE);
        rn.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(rn);

        JLabel avl = new JLabel("Availability");
        avl.setBounds(152,110,100,18);
        avl.setForeground(Color.WHITE);
        avl.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(avl);

        JLabel cs = new JLabel("Cleaning Status");
        cs.setBounds(263,110,150,18);
        cs.setForeground(Color.WHITE);
        cs.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(cs);

        JLabel cost = new JLabel("Price");
        cost.setBounds(430,110,100,18);
        cost.setForeground(Color.WHITE);
        cost.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(cost);

        JLabel bt = new JLabel("Bed Type");
        bt.setBounds(535,110,100,18);
        bt.setForeground(Color.WHITE);
        bt.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(bt);

        checkBox = new JCheckBox("Only Display Available");
        checkBox.setBounds(380,60,200,23);
        checkBox.setFont(new Font("Tahoma", Font.BOLD,16));
        checkBox.setBackground(new Color(100,10,100));
        checkBox.setForeground(Color.WHITE);
        panel.add(checkBox);

        table = new JTable();
        table.setBounds(0,138,640,245);
        table.setBackground(new Color(120,90,120));
        table.setFont(new Font("Tahoma", Font.PLAIN,14));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{
            Connect c = new Connect();
            String q = "SELECT * FROM room";
            ResultSet resultset = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultset));

        }catch(Exception e){
            e.printStackTrace();
        }

        add = new JButton("SEARCH");
        add.setBounds(190,410,100,30);
        add.setFont(new Font("Tahoma", Font.BOLD,14));
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("BACK");
        back.setBounds(360,410,100,30);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        setUndecorated(true);
        setLocation(450,100);
        setLayout(null);
        setSize(650,480);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == add){
            String s = "SELECT * FROM room WHERE bed_type = '"+choice.getSelectedItem()+"'";
            String s1 = "SELECT * FROM room WHERE availability = 'Available' AND bed_type = '"+choice.getSelectedItem()+"'";
            try{
               Connect c = new Connect();
               ResultSet resultSet = c.statement.executeQuery(s);
               table.setModel(DbUtils.resultSetToTableModel(resultSet));

               if(checkBox.isSelected()){
                   ResultSet resultSet1 = c.statement.executeQuery(s1);
                   table.setModel(DbUtils.resultSetToTableModel(resultSet1));
               }

            }catch(Exception E){
                E.printStackTrace();
            }
        }
        else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new SearchRoom();
    }

}
