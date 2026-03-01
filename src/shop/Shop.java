package shop;
import java.sql.*;
import javax.swing.*;
import java.util.Scanner;
import javax.swing.table.DefaultTableModel;
public class Shop {
    static Connection con;
    public static void main(String[] args) {
        SplashScreen s = new SplashScreen();
        LogIn log = new LogIn();
        log.log();
        
        System.gc();
        
        
    }
    
}
