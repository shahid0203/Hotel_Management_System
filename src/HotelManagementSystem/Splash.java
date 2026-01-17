package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {

    Splash(){

        JPanel panel = new JPanel();
        panel.setBounds(2,2,846,546);
        panel.setBackground(new Color(100,10,100));
        panel.setLayout(null);
        add(panel);

        JLabel title = new JLabel("Hotel Management System");
        title.setBounds(65,240,750,70);
        title.setFont(new Font("Tahoma", Font.BOLD, 53));
        title.setForeground(Color.WHITE);
        panel.add(title);

        setUndecorated(true);
        setLayout(null);
        setLocation(200, 60);
        setSize(850, 550);
        setVisible(true);

        try{
            Thread.sleep(2000);
            new Login();
            setVisible(false);
        }catch(Exception e){
            e.printStackTrace();
        }

    }
    public static void main(String[] args) {

        new Splash();
    }
}
