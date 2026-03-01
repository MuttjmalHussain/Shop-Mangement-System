
package shop;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
public class Products extends Admin {
    private String name;
    private int pquan;
    private int pprice;
    private int rprice;
    public Products(String name)
    {
        this.name = name;
    }
   public Products()
   {
       
   }

    public Products(String name, int pquan, int pprice, int rprice) {
        this.name = name;
        this.pquan = pquan;
        this.pprice = pprice;
        this.rprice = rprice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPquan() {
        return pquan;
    }

    public void setPquan(int pquan) {
        this.pquan = pquan;
    }

    public int getPprice() {
        return pprice;
    }

    public void setPprice(int pprice) {
        this.pprice = pprice;
    }

    public int getRprice() {
        return rprice;
    }

    public void setRprice(int rprice) {
        this.rprice = rprice;
    }
    
    
    
    
    public void showProducts()
    {
        Connection con = CP.CreateC();
        try{
            Statement st = con.createStatement();
            ResultSet rset = st.executeQuery("Select *from product");
          //  ProductList.setModel(DbUtils.resultSetToTableModel(rs));
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
     public void AddProducts(Products pro)
     {
         
         Connection con = CP.CreateC();
         try{               
         String q = "Insert into productss(pname,pqty,pprice,rprice)values(?,?,?,?)";
         PreparedStatement pstm = con.prepareStatement(q);
         pstm.setString(1,pro.getName());
         pstm.setInt(2,pro.getPquan());
         pstm.setInt(3,pro.getPprice());
         pstm.setInt(4,pro.getRprice());
         pstm.executeUpdate();
         JOptionPane.showMessageDialog(null,"Product Added");
         }
         catch(Exception e)
         {
             JOptionPane.showMessageDialog(null,"An Error Occured. Try Again Later");
         }
                 
     }
     
     public void RemoveProducts(Products p)
     {
        Connection con = CP.CreateC();
              try{
                  String query = "DELETE FROM `productss` WHERE `pname`='"+p.getName()+"';";
                  Statement st = con.createStatement();
                  st.execute(query);
                  JOptionPane.showMessageDialog(null,"Deleted");
              
              }
              catch(Exception ew)
              {
                  JOptionPane.showMessageDialog(null,"An Error Occured. Try Again Later");
                  ew.printStackTrace();
              }
                      
        
     }
     public void UpdateProducts(Products products)
     {
         Connection con = CP.CreateC();
         try{
    String query = "UPDATE `productss` SET `pqty`='"+products.getPquan()+"', `pprice`="+products.getPprice()+", `rprice`="+products.getRprice()+" WHERE `pname`='"+products.getName()+"';";
        
         System.out.println(products.getName());
         Statement s = con.createStatement();
         s.execute(query);
         JOptionPane.showMessageDialog(null,"Updated");
         
         }
         catch(Exception e)
         {
             JOptionPane.showMessageDialog(null,"An Error Occured. Try Again Later");
             e.printStackTrace();
         }
     }
     
    
}
