
package atm;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Withdrawal extends JFrame implements ActionListener {
    
    JTextField amount;
    JButton Withdrawal, back;
    String pinnumber;
    
    Withdrawal(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 710, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0, 850, 710);
        add(image);
        
        JLabel text = new JLabel("Enter the amount you want to Withdrawal");
        text.setBounds(170, 230, 500, 30);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);
        
        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 20));
        amount.setBounds(170, 270, 290, 20);
        image.add(amount);
        
        Withdrawal= new JButton("Withdrawal");
        Withdrawal.setBounds(340, 379, 150, 25);
        Withdrawal.addActionListener(this);
        image.add(Withdrawal);
        
        
        back= new JButton("Back");
        back.setBounds(340, 410, 150, 25);
        back.addActionListener(this);
        image.add(back);
        
        setSize(850, 710);
        setLocation(350, 10);
        setVisible(true);
    }
    
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Withdrawal) {
            String number = amount.getText();
            Date date = new Date();
            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the number you want to Withdrawal");
            } else {
                try {
                Conn conn = new Conn();
                String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'Withdrawal', '"+number+"')";
                conn.S.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Rs "+number+" Withdrawal Successfully");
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
    new Withdrawal("");
}
}
        
