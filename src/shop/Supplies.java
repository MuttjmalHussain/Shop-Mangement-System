
package shop;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;
import java.awt.*;
import java.util.function.Supplier;
public class Supplies {
   private String name;
   private String cnic;
   private String dues;
   private String phone;
   private String company;
   public Supplies()
   {
       
   }

    public Supplies(String name) {
        this.name = name;
    }

    public Supplies(String name, String dues, String phone, String company) {
        this.name = name;
        
        this.dues = dues;
        this.phone = phone;
        this.company = company;
    }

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

    public String getdues() {
        return dues;
    }

    public void setdues(String dues) {
        this.dues = dues;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }
    public void addSupplier(Supplies supplies)
    {
        Connection con = CP.CreateC();
        try{
        String q = "Insert into supplies(sname,scompany,sphone,sdues)value(?,?,?,?)";
        PreparedStatement pstm = con.prepareStatement(q);
        pstm.setString(1,supplies.getName());
        pstm.setString(2,supplies.getCompany());
        pstm.setString(3,supplies.getPhone());
        pstm.setString(4,supplies.getdues());
            System.out.println(supplies.getName());
        pstm.execute();
        JOptionPane.showMessageDialog(null,"Added");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e);
        }
    }
    public void removeSupplier(Supplies supplies)
    {
        Connection con = CP.CreateC();
        try{
     String query1 = "DELETE FROM `supplies` WHERE `sname`='"+supplies.getName()+"';";
            System.out.println(supplies.getName());
     Statement st = con.createStatement();
     st.execute(query1);
     JOptionPane.showMessageDialog(null, "Removed");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e);
        }
    }
    public void updateSupplier(Supplies supplies)
    {
        Connection con = CP.CreateC();
        try{
      String query = "UPDATE `supplies` SET `sname`='"+supplies.getName()+"', `scompany`="+supplies.getCompany()+", `sphone`="+supplies.getPhone()+", `sdues`="+supplies.getdues()+" WHERE `sname`='"+supplies.getName()+"';";
      Statement st = con.createStatement();
      st.execute(query);
      JOptionPane.showMessageDialog(null,"Updated");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e);
        }
    }
}
