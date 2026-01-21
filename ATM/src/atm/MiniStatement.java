
package atm;

import javax.swing.*;
import java.awt.*;
import java.sql.*;


public class MiniStatement extends JFrame{
    
    MiniStatement(String pinnumber) {
        setTitle("Mini Statement");
        
        setLayout(null);
        
        JLabel mini = new JLabel();
        add(mini);
        
        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(100, 20, 100, 20);
        add(bank);
        
        JLabel card = new JLabel();
        card.setBounds(100, 80, 300, 20);
        add(card);
        
        JLabel balance = new JLabel();
        balance.setBounds(100, 400, 300, 20);
        add(balance);
        
        try {
            Conn conn = new Conn();
             ResultSet rs2 = conn.S.executeQuery("Select * from bank where pin = '"+pinnumber+"'");
                int bal = 0;
                while(rs2.next()) {
                    if (rs2.getString("type").equalsIgnoreCase("Deposit")) {
                        bal += Integer.parseInt(rs2.getString("amount"));
                    } else if (rs2.getString("type").equalsIgnoreCase("Withdrawal")) {
                        bal -= Integer.parseInt(rs2.getString("amount"));
                    }
                }
                balance.setText("Your current account balance is Rs " + bal);

            
        } catch (Exception e) {
                System.out.println(e);
            }
        
        try {
             Conn conn = new Conn();
            ResultSet rs = conn.S.executeQuery("Select * from bank where pin = '"+pinnumber+"'");
            while(rs.next()) {
                 mini.setText(mini.getText() + "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+ rs.getString("amount") + "<br><br><html>");
             }
        } catch (Exception e) {
                System.out.println(e);
            }
        
        mini.setBounds(20, 140, 400, 200);

       
        setSize(300, 500);
        setLocation(20, 20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true); 
    }
    
    
    public static void main(String args[]) {
        new MiniStatement("");
        
    }
    
}
