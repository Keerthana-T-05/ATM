package atm;

import java.sql.*;

public class Conn {
    
    Connection C;
    Statement S;
    public Conn(){
    try {
       
        C = DriverManager.getConnection("jdbc:mysql:///atm", "root", "Keerthana@123");
        S = C.createStatement();
    } catch (Exception e) {
        System.out.println(e);
    }
}
    }
