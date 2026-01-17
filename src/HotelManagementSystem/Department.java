package HotelManagementSystem;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {

    Department(){

        JPanel panel = new JPanel();
        panel.setBackground(new Color(100,10,100));
        panel.setBounds(5,5,640,440);
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(0,45,640,307);
        table.setFont(new Font("Tahoma", Font.PLAIN,14));
        table.setBackground(new Color(120,90,120));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{

            Connect c = new Connect();
            String deptInfo = "SELECT * FROM department";
            ResultSet resultSet = c.statement.executeQuery(deptInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JButton back = new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBounds(490,380,120,30);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        JLabel dept = new JLabel("Department");
        dept.setBounds(130,11,100,18);
        dept.setForeground(Color.WHITE);
        dept.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(dept);

        JLabel budget = new JLabel("Budget");
        budget.setBounds(450,11,100,18);
        budget.setForeground(Color.WHITE);
        budget.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(budget);

        setUndecorated(true);
        setLayout(null);
        setLocation(450,110);
        setSize(650,450);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Department();
    }
}
