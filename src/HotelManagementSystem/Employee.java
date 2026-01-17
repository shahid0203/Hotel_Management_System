package HotelManagementSystem;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee extends JFrame {

    Employee(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,490);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(0,40,890,363);
        table.setFont(new Font("Tahoma", Font.PLAIN,14));
        table.setBackground(new Color(120,90,120));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{

            Connect c = new Connect();
            String empInfo = "SELECT * FROM employee";
            ResultSet resultSet = c.statement.executeQuery(empInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JButton back = new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBounds(740,430,120,30);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        JLabel name = new JLabel("Name");
        name.setBounds(35,11,70,19);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(name);

        JLabel age = new JLabel("Age");
        age.setBounds(159,11,70,19);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(255,11,70,19);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(gender);

        JLabel job = new JLabel("Job");
        job.setBounds(375,11,70,19);
        job.setForeground(Color.WHITE);
        job.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(job);

        JLabel salary = new JLabel("Salary");
        salary.setBounds(477,11,70,19);
        salary.setForeground(Color.WHITE);
        salary.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(salary);

        JLabel phone = new JLabel("Phone");
        phone.setBounds(585,11,70,19);
        phone.setForeground(Color.WHITE);
        phone.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(phone);

        JLabel mail = new JLabel("Email");
        mail.setBounds(700,11,70,19);
        mail.setForeground(Color.WHITE);
        mail.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(mail);

        JLabel aad = new JLabel("Aadhar");
        aad.setBounds(805,11,70,19);
        aad.setForeground(Color.WHITE);
        aad.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(aad);

        setUndecorated(true);
        setLayout(null);
        setLocation(325,90);
        setSize(900,500);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Employee();
    }
}
