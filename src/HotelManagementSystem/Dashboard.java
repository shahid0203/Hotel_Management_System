package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener {
    JButton add, rec, back;

    Dashboard(){
        super("HOTEL MANAGEMENT SYSTEM");

        rec = new JButton("RECEPTION");
        rec.setBounds(310,480,200,40);
        rec.setFont(new Font("Tahoma", Font.BOLD,20));
        rec.setBackground(new Color(100,10,100));
        rec.setForeground(Color.WHITE);
        rec.addActionListener(this);
        add(rec);

        add = new JButton("ADMIN");
        add.setBounds(752,480,200,40);
        add.setFont(new Font("Tahoma", Font.BOLD,20));
        add.setBackground(new Color(100,10,100));
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("BACK");
        back.setBounds(1145,610,100,30);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                System.exit(102);
            }
        });

        ImageIcon imag = new ImageIcon(ClassLoader.getSystemResource("icon/boss.png"));
        Image i2 = imag.getImage().getScaledInstance(200,195, Image.SCALE_DEFAULT);
        ImageIcon img2 = new ImageIcon(i2);
        JLabel label1 = new JLabel(img2);
        label1.setBounds(750,275,200,195);
        add(label1);

        ImageIcon imagi = new ImageIcon(ClassLoader.getSystemResource("icon/Reception.png"));
        Image i3 = imagi.getImage().getScaledInstance(200,195, Image.SCALE_DEFAULT);
        ImageIcon img3 = new ImageIcon(i3);
        JLabel label2 = new JLabel(img3);
        label2.setBounds(310,280,200,195);
        add(label2);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/Dashboard.gif"));
        Image i1 = img.getImage().getScaledInstance(1280,676, Image.SCALE_DEFAULT);
        ImageIcon img1 = new ImageIcon(i1);
        JLabel label = new JLabel(img1);
        label.setBounds(0,0,1280,676);
        add(label);

        setUndecorated(true);
        setLayout(null);
        setSize(1280,676);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==rec){
            new Reception();
            setVisible(false);
        }
        else{
            new Login2();
            setVisible(false);
        }
    }

    public static void main(String[] args) {

        new Dashboard();
    }
}
