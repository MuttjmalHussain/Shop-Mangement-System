
package shop;

import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class Customer {
    private String name;
    private String cnic;
    private String phone;
    private String address;
    private int amount;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Customer(String name, String cnic, String phone, String address, int amount) {
        this.name = name;
        this.cnic = cnic;
        this.phone = phone;
        this.address = address;
        this.amount = amount;
    }
    
    public Customer()
    {
        
    }      
            
    public Customer(String name)
    {
        this.name = name;
    }
   
    
    public void AddCustomer(Customer customer)
    {
        Connection con = CP.CreateC();
         try{               
         String q = "Insert into cust(cname,ccnic,caddress,cphone,camount)values(?,?,?,?,?)";
         PreparedStatement pstm = con.prepareStatement(q);
         pstm.setString(1,customer.getName());
         pstm.setString(2,customer.getCnic());
         pstm.setString(3,customer.getAddress());
         pstm.setString(4,customer.getPhone());
         pstm.setInt(5,customer.getAmount());
         pstm.execute();
         JOptionPane.showMessageDialog(null,"Added");
         }
         catch(Exception e)
         {
             e.printStackTrace();
         }
    }
    public void RemoveCustomer(Customer customer)
    {
        Connection con = CP.CreateC();
        try{      
            String query = "DELETE FROM `cust` WHERE ``='"+customer.getName()+"';";
            Statement st = con.createStatement();
            st.execute(query);
            JOptionPane.showMessageDialog(null, "Deleted");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e);
        }
        }
    public void UpdateCustomer(Customer customer)
    {
        Connection con = CP.CreateC();
        try{
        String query = "UPDATE `productss` SET `ccnic`='"+customer.getCnic()+"', `caddress`="+customer.getAddress()+", `caddress`="+customer.getPhone()+",`camount`="+customer.getAmount()+" WHERE `pname`='"+customer.getName()+"';";
        Statement s = con.createStatement();
        s.execute(query);
        JOptionPane.showMessageDialog(null,"Updated");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, e);
        }
        
       
    }
    
    
    
    
    
    
    
    
    
}
