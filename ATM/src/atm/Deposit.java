package atm;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class Deposit extends JFrame implements ActionListener{
    
    JTextField amount;
    JButton deposit, back;
    String pinnumber;
    
    Deposit(String pinnumber) {
        
        this.pinnumber = pinnumber;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 710, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0, 850, 710);
        add(image);
        
        JLabel text = new JLabel("Enter the amount you want to deposit");
        text.setBounds(170, 230, 500, 30);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);
        
        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 20));
        amount.setBounds(170, 270, 290, 20);
        image.add(amount);
        
        deposit= new JButton("Deposit");
        deposit.setBounds(340, 379, 150, 25);
        deposit.addActionListener(this);
        image.add(deposit);
        
        
        back= new JButton("Back");
        back.setBounds(340, 410, 150, 25);
        back.addActionListener(this);
        image.add(back);
        
        setSize(850, 710);
        setLocation(350, 10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == deposit) {
            String number = amount.getText();
            Date date = new Date();
            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the number you want to deposit");
            } else {
                try {
                Conn conn = new Conn();
                String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'Deposit', '"+number+"')";
               conn.S.executeUpdate(query);
               JOptionPane.showMessageDialog(null, "Rs "+number+" Deposited Successfully");
               setVisible(false);
               new Transactions(pinnumber).setVisible(true);
            } catch(Exception e) {
                System.out.println(e);
            }
            }
            
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }
    
    public static void main(String args[]) {
        new Deposit("");
        
    }
    
}
