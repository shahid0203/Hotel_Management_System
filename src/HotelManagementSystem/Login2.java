package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login2 extends JFrame implements ActionListener {

    JTextField textField1;
    JPasswordField password1;
    JButton btn1, btn2;

    Login2(){

        JLabel label1 = new JLabel("Username");
        label1.setBounds(90, 50, 100, 30);
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        label1.setForeground(Color.WHITE);
        add(label1);

        JLabel label2 = new JLabel("Password");
        label2.setBounds(90, 110, 100, 30);
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        label2.setForeground(Color.WHITE);
        add(label2);

        textField1 = new JTextField();
        textField1.setBounds(240,50,250,30);
        textField1.setForeground(Color.WHITE);
        textField1.setFont(new Font("Tahoma",Font.PLAIN,15));
        textField1.setBackground(new Color(120,90,120));
        add(textField1);

        password1 = new JPasswordField();
        password1.setBounds(240,110,250,30);
        password1.setForeground(Color.WHITE);
        password1.setFont(new Font("Tahoma",Font.PLAIN,20));
        password1.setBackground(new Color(120,90,120));
        add(password1);

        btn1 = new JButton("Login");
        btn1.setBounds(140,180,120,30);
        btn1.setFont(new Font("Tahoma",Font.BOLD,15));
        btn1.setBackground(Color.BLACK);
        btn1.setForeground(Color.WHITE);
        btn1.addActionListener(this);
        add(btn1);

        btn2 = new JButton("Cancel");
        btn2.setBounds(320,180,120,30);
        btn2.setFont(new Font("Tahoma",Font.BOLD,15));
        btn2.setBackground(Color.BLACK);
        btn2.setForeground(Color.WHITE);
        btn2.addActionListener(this);
        add(btn2);

        setUndecorated(true);
        getContentPane().setBackground(new Color(100,10,100));
        setLayout(null);
        setLocation(340, 200);
        setSize(600, 300);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==btn1){

            try{
                Connect c = new Connect();
                String user = textField1.getText();
                String pass = password1.getText();

                String q = "SELECT * FROM login2 WHERE user_name = '"+user+"' and password = '"+pass+"'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if(resultSet.next()){
                    new Admin();
                    setVisible(false);
                }
                else{
                    JOptionPane.showMessageDialog(null, "Invalid");
                }

            }catch(Exception E){
                E.printStackTrace();
            }
        }
        else{
            new Dashboard();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login2();
    }

}
