package shop;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class CP {
    static Connection con;
    public static Connection CreateC()
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            //create the connection
            String url = "jdbc:mysql://localhost:3306/shop_ss";
            String user = "root";
            String pass = "1234";
            con = DriverManager.getConnection(url,user,pass);
            
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,"Error Connecting To Database");
            e.printStackTrace();
        }
        return con;
    }
}
