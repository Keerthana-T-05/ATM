
package atm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {
    JButton deposit, Withdrawal, ministatement, pinchange, fastcash, balanceenquiry, exit;
    String pinnumber;
    
    FastCash (String pinnumber) {
        this.pinnumber = pinnumber;
        
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 710, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0, 850, 710);
        add(image);
        
        JLabel text = new JLabel("SELECT Withdrawal AMOUNT");
        text.setBounds(200, 230, 500, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);
        
        deposit = new JButton("Rs 100");
        deposit.setBounds(160, 329, 150, 25);
        deposit.addActionListener(this);
        image.add(deposit);
        
        Withdrawal = new JButton("Rs 500");
        Withdrawal.setBounds(340, 329, 150, 25);
        Withdrawal.addActionListener(this);
        image.add(Withdrawal);
        
        fastcash = new JButton("Rs 1000");
        fastcash.setBounds(160, 357, 150, 25);
        fastcash.addActionListener(this);
        image.add(fastcash);
        
        ministatement = new JButton("Rs 2000");
        ministatement.setBounds(340, 357, 150, 25);
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        pinchange = new JButton("Rs 5000");
        pinchange.setBounds(160, 386, 150, 25);
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        balanceenquiry = new JButton("Rs 10000");
        balanceenquiry.setBounds(340, 386, 150, 25);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);
        
        exit = new JButton("BACK");
        exit.setBounds(340, 415, 150, 15);
        exit.addActionListener(this);
        image.add(exit);
        
        setSize(850, 710);
        setLocation(350, 10);
        setUndecorated(true);
        setVisible(true);   
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == exit) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        } else {
            String amount = ((JButton)ae.getSource()).getText().substring(3); //Rs 500
            Conn C = new Conn();
            try {
                ResultSet rs = C.S.executeQuery("Select * from bank where pin = '"+pinnumber+"'");
                int balance = 0;
                while(rs.next()) {
                    if (rs.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(rs.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
                
                if (ae.getSource() != exit && balance < Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                    
                }
                    
                    Date date = new Date();
                    String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'Withdrawal', '"+amount+"')";
                    C.S.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Rs "+ amount + " Debited Successfully");
                    
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
            } catch (Exception e) {
                System.out.print(e);
            }
        }
    }
    
    public static void main(String args[]) {
        new FastCash("");
        
    }
    
}

