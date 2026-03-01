
package shop;
import java.sql.Connection;
import java.sql.*;
import javax.swing.JOptionPane;

public class Purchase {
    private String compname;
    private int pay;
    private int due;
    private int left;
    public Purchase()
    {
        //Default Constructor
    }
    public Purchase(String compname)
    {
        this.compname = compname;
    }
    public Purchase(String compname, int pay, int due, int left) {
        this.compname = compname;
        this.pay = pay;
        this.due = due;
        this.left = left;
    }

    public String getCompname() {
        return compname;
    }

    public void setCompname(String compname) {
        this.compname = compname;
    }

    public int getPay() {
        return pay;
    }

    public void setPay(int pay) {
        this.pay = pay;
    }

    public int getDue() {
        return due;
    }

    public void setDue(int due) {
        this.due = due;
    }

    public int getLeft() {
        return left;
    }

    public void setLeft(int left) {
        this.left = left;
    }
    public void AddPurchase(Purchase purchase)
    {
         Connection con = CP.CreateC();
         try{               
         String q = "Insert into purch(pcompany,ppay,pdue,pleft)values(?,?,?,?)";
         PreparedStatement pstm = con.prepareStatement(q);
         pstm.setString(1,purchase.getCompname());
         pstm.setInt(2,purchase.getPay());
         pstm.setInt(3,purchase.getDue());
         pstm.setInt(4,purchase.getLeft());
         pstm.executeUpdate();
         JOptionPane.showMessageDialog(null,"Added");
         }
         catch(Exception e)
         {
             JOptionPane.showMessageDialog(null, "Opppsss. We are solving issue");
         }
                 
    }
    public void RemovePurchase(Purchase purchase)
    {
        Connection con = CP.CreateC();
        try{
        String query = "DELETE FROM `purch` WHERE `pcompany`='"+purchase.getCompname()+"';";
        Statement st = con.createStatement();
        st.execute(query);
        JOptionPane.showMessageDialog(null,"Removed");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    public void UpdatePurchase(Purchase purchase)
    {
        Connection con = CP.CreateC();
        try{
        String query = "UPDATE `purch` SET `pcompany`='"+purchase.getCompname()+"', `ppay`="+purchase.getPay()+", `pdue`="+purchase.getDue()+" WHERE `pcompany`='"+purchase.getCompname()+"';";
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
