package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddDriver extends JFrame implements ActionListener{

    JTextField nameT, ageT, carT, carText, locText;
    JComboBox comboBox, comboBox1;
    JButton add, back;

    AddDriver(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,440);
        panel.setBackground(new Color(100, 10, 100));
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("ADD DRIVERS");
        label.setBounds(310,10,180,22);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Tahoma", Font.BOLD, 22));
        panel.add(label);

        JLabel name = new JLabel("Name");
        name.setBounds(60,70,102,22);
        name.setFont(new Font("Tahoma", Font.BOLD, 16));
        name.setForeground(Color.WHITE);
        panel.add(name);
        nameT = new JTextField();
        nameT.setBounds(200,70,180,25);
        nameT.setFont(new Font("Tahoma", Font.PLAIN, 16));
        nameT.setForeground(Color.WHITE);
        nameT.setBackground(new Color(120, 90, 120));
        panel.add(nameT);

        JLabel age = new JLabel("Age");
        age.setBounds(60,110,102,22);
        age.setFont(new Font("Tahoma", Font.BOLD, 16));
        age.setForeground(Color.WHITE);
        panel.add(age);
        ageT = new JTextField();
        ageT.setBounds(200,110,180,25);
        ageT.setFont(new Font("Tahoma", Font.PLAIN, 16));
        ageT.setForeground(Color.WHITE);
        ageT.setBackground(new Color(120,90,120));
        panel.add(ageT);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(60,150,102,22);
        gender.setFont(new Font("Tahoma", Font.BOLD,16));
        gender.setForeground(Color.WHITE);
        panel.add(gender);
        comboBox = new JComboBox(new String[] {"Male", "Female"});
        comboBox.setBounds(200,150,180,25);
        comboBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
        comboBox.setForeground(Color.WHITE);
        comboBox.setBackground(new Color(120,90,120));
        panel.add(comboBox);

        JLabel car = new JLabel("Car Company");
        car.setBounds(60,190,120,22);
        car.setFont(new Font("Tahoma", Font.BOLD, 16));
        car.setForeground(Color.WHITE);
        panel.add(car);
        carT = new JTextField();
        carT.setBounds(200,190,180,25);
        carT.setFont(new Font("Tahoma", Font.PLAIN, 16));
        carT.setForeground(Color.WHITE);
        carT.setBackground(new Color(120,90,120));
        panel.add(carT);

        JLabel carN = new JLabel("Car Name");
        carN.setBounds(60,230,102,22);
        carN.setFont(new Font("Tahoma", Font.BOLD, 16));
        carN.setForeground(Color.WHITE);
        panel.add(carN);
        carText = new JTextField();
        carText.setBounds(200,230,180,25);
        carText.setFont(new Font("Tahoma", Font.PLAIN, 16));
        carText.setForeground(Color.WHITE);
        carText.setBackground(new Color(120,90,120));
        panel.add(carText);

        JLabel available = new JLabel("Available");
        available.setBounds(60,270,102,22);
        available.setFont(new Font("Tahoma", Font.BOLD,16));
        available.setForeground(Color.WHITE);
        panel.add(available);
        comboBox1 = new JComboBox(new String[] {"Yes", "No"});
        comboBox1.setBounds(200,270,180,25);
        comboBox1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        comboBox1.setForeground(Color.WHITE);
        comboBox1.setBackground(new Color(120,90,120));
        panel.add(comboBox1);

        JLabel location = new JLabel("Location");
        location.setBounds(60,310,102,22);
        location.setFont(new Font("Tahoma", Font.BOLD, 16));
        location.setForeground(Color.WHITE);
        panel.add(location);
        locText = new JTextField();
        locText.setBounds(200,310,180,25);
        locText.setFont(new Font("Tahoma", Font.PLAIN, 16));
        locText.setForeground(Color.WHITE);
        locText.setBackground(new Color(120,90,120));
        panel.add(locText);

        add = new JButton("ADD");
        add.setBounds(90,385,100,30);
        add.setFont(new Font("Tahoma", Font.BOLD,14));
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("BACK");
        back.setBounds(240,385,100,30);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
        Image image = img.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i1 = new ImageIcon(image);
        JLabel label2 = new JLabel(i1);
        label2.setBounds(460,75,250,250);
        panel.add(label2);

        setUndecorated(true);
        setLocation(440,120);
        setLayout(null);
        setSize(800,450);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == add){

            String name = nameT.getText();
            String age = ageT.getText();
            String gender = (String) comboBox.getSelectedItem();
            String company = carT.getText();
            String carname = carText.getText();
            String available = (String) comboBox1.getSelectedItem();
            String location = locText.getText();

            try{
                Connect c = new Connect();
                String q = "INSERT INTO driver VALUES ('"+name+"', '"+age+"', '"+gender+"', '"+company+"', '"+carname+"', '"+available+"', '"+location+"')";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null, "Driver Added Successfully");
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
        new AddDriver();
    }
}
