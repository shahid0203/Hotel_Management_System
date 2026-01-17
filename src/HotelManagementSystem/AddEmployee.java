package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddEmployee extends JFrame implements ActionListener {

    JTextField nameText, ageText, salaryText, phoneText, adharT, emailT;
    JRadioButton radio1, radio2;
    JComboBox combo;
    JButton add, back;

    AddEmployee(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,440);
        panel.setLayout(null);
        panel.setBackground(new Color(100,10,100));
        add(panel);

        JLabel name = new JLabel("Name");
        name.setBounds(60,30,150,27);
        name.setFont(new Font("serif", Font.BOLD,17));
        name.setForeground(Color.WHITE);
        panel.add(name);
        nameText = new JTextField();
        nameText.setBounds(200,30,160,27);
        nameText.setBackground(new Color(120,90,120));
        nameText.setFont(new Font("Tahoma", Font.PLAIN,14));
        nameText.setForeground(Color.WHITE);
        panel.add(nameText);

        JLabel age = new JLabel("Age");
        age.setBounds(60,70,150,27);
        age.setFont(new Font("serif", Font.BOLD,17));
        age.setForeground(Color.WHITE);
        panel.add(age);
        ageText = new JTextField();
        ageText.setBounds(200,70,160,27);
        ageText.setBackground(new Color(120,90,120));
        ageText.setFont(new Font("Tahoma", Font.PLAIN,14));
        ageText.setForeground(Color.WHITE);
        panel.add(ageText);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(60,110,150,27);
        gender.setFont(new Font("serif", Font.BOLD,17));
        gender.setForeground(Color.WHITE);
        panel.add(gender);
        radio1 = new JRadioButton("Male");
        radio1.setBounds(200,110,70,17);
        radio1.setBackground(new Color(100,10,100));
        radio1.setFont(new Font("Tahoma", Font.BOLD,14));
        radio1.setForeground(Color.WHITE);
        panel.add(radio1);

        radio2 = new JRadioButton("Female");
        radio2.setBounds(280,110,100,17);
        radio2.setBackground(new Color(100,10,100));
        radio2.setFont(new Font("Tahoma", Font.BOLD,14));
        radio2.setForeground(Color.WHITE);
        panel.add(radio2);

        JLabel job = new JLabel("Job");
        job.setBounds(60,150,160,27);
        job.setFont(new Font("serif", Font.BOLD,17));
        job.setForeground(Color.WHITE);
        panel.add(job);

        combo = new JComboBox(new String[] {"Front Desk", "House Keeping", "Kitchen Staff", "Room Service", "Manager", "Accountant", "Chef"});
        combo.setBackground(new Color(120,90,120));
        combo.setBounds(200,150,160,30);
        combo.setFont(new Font("Tahoma", Font.PLAIN,14));
        combo.setForeground(Color.WHITE);
        panel.add(combo);

        JLabel sal = new JLabel("Salary");
        sal.setBounds(60,190,150,27);
        sal.setFont(new Font("serif", Font.BOLD,17));
        sal.setForeground(Color.WHITE);
        panel.add(sal);
        salaryText = new JTextField();
        salaryText.setBounds(200,190,160,27);
        salaryText.setBackground(new Color(120,90,120));
        salaryText.setFont(new Font("Tahoma", Font.PLAIN,14));
        salaryText.setForeground(Color.WHITE);
        panel.add(salaryText);

        JLabel con = new JLabel("Phone");
        con.setBounds(60,230,150,27);
        con.setFont(new Font("serif", Font.BOLD,17));
        con.setForeground(Color.WHITE);
        panel.add(con);
        phoneText = new JTextField();
        phoneText.setBounds(200,230,160,27);
        phoneText.setBackground(new Color(120,90,120));
        phoneText.setFont(new Font("Tahoma", Font.PLAIN,14));
        phoneText.setForeground(Color.WHITE);
        panel.add(phoneText);

        JLabel aad = new JLabel("Aadhar");
        aad.setBounds(60,270,150,27);
        aad.setFont(new Font("serif", Font.BOLD,17));
        aad.setForeground(Color.WHITE);
        panel.add(aad);
        adharT = new JTextField();
        adharT.setBounds(200,270,160,27);
        adharT.setBackground(new Color(120,90,120));
        adharT.setFont(new Font("Tahoma", Font.PLAIN,14));
        adharT.setForeground(Color.WHITE);
        panel.add(adharT);

        JLabel mail = new JLabel("Email");
        mail.setBounds(60,310,150,27);
        mail.setFont(new Font("serif", Font.BOLD,17));
        mail.setForeground(Color.WHITE);
        panel.add(mail);
        emailT = new JTextField();
        emailT.setBounds(200,310,160,27);
        emailT.setBackground(new Color(120,90,120));
        emailT.setFont(new Font("Tahoma", Font.PLAIN,14));
        emailT.setForeground(Color.WHITE);
        panel.add(emailT);

        JLabel emp = new JLabel("ADD EMPLOYEE DETAILS");
        emp.setBounds(410,25,380,30);
        emp.setFont(new Font("Tahoma", Font.BOLD,25));
        emp.setForeground(Color.WHITE);
        panel.add(emp);

        add = new JButton("ADD");
        add.setBounds(100,385,100,30);
        add.setFont(new Font("Tahoma", Font.BOLD,14));
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("BACK");
        back.setBounds(220,385,100,30);
        back.setFont(new Font("Tahoma", Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image i1 = img.getImage().getScaledInstance(250,250, Image.SCALE_DEFAULT);
        ImageIcon img1 = new ImageIcon(i1);
        JLabel label = new JLabel(img1);
        label.setBounds(450,100,250,250);
        panel.add(label);

        setUndecorated(true);
        setLocation(430,120);
        setLayout(null);
        setSize(800,450);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == add){
            String name = nameText.getText();
            String age = ageText.getText();
            String salary = salaryText.getText();
            String phone = phoneText.getText();
            String email = emailT.getText();
            String aadhar = adharT.getText();
            String job = (String) combo.getSelectedItem();
            String gender = null;
            if(radio1.isSelected()){
                gender ="Male";
            }
            else if(radio2.isSelected()){
                gender = "Female";
            }

            try{

                Connect c = new Connect();
                String q = "INSERT INTO employee VALUES ('"+name+"', '"+age+"', '"+gender+"', '"+job+"', '"+salary+"', '"+phone+"', '"+email+"', '"+aadhar+"')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null,"Employee Added Successfully");
                setVisible(false);

            }catch(Exception E){
                E.printStackTrace();
            }
        }
        else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}
