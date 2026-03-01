
package shop;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class Employee {
    private String name;
    private String cnic;
    private String phone;
    private String address;
    private String salary;
    Employee()
    {
        
    }
    public Employee(String name, String cnic, String phone, String address, String salary) {
        this.name = name;
        this.cnic = cnic;
        this.phone = phone;
        this.address = address;
        this.salary = salary;
    }
    public Employee(String name)
    {
        this.name = name;
    }
    public String getCnic() {
        return cnic;
    }

    public void setCnic(String cnic) {
        this.cnic = cnic;
    }
    
    public String getname()
    {
        return name;
    } 
    public void setname(String name)
    {
        this.name = name;
    }
    public String getphone()
    {
        return phone;
    }
     public String getaddress()
     {
         return address;
     }
     public void setaddress(String address)
     {
         this.address = address;
     }
     public String getsalary()
     {
        return salary; 
     }
     public void salary(String salary)
     {
         this.salary = salary;
     }
     public boolean AddEmployee(Employee employee)
     {
         boolean f = false;
         
         Connection con = CP.CreateC();
   
         try{
         String q = "Insert into employee(ename,ecnic,ephone,eaddress,esalary) values(?,?,?,?,?)";
         PreparedStatement ps = con.prepareStatement(q);
         ps.setString(1,employee.getname());
         ps.setString(2,employee.getCnic());
         ps.setString(3,employee.getphone());
         ps.setString(4,employee.getaddress());
         ps.setString(5,employee.getsalary());
             System.out.println(employee.getsalary());
         ps.execute();
        JOptionPane.showMessageDialog(null,"Addedd Successfully");
         f = true;
         }
         catch(Exception e)
         {
             JOptionPane.showMessageDialog(null,"Error"+e);
             e.printStackTrace();
         }
         return f;
     }
     public void RemoveEmployee(Employee em)
     {
         Connection con = CP.CreateC();
         try{
        String query = "DELETE FROM `employee` WHERE `ename`='"+em.getname()+"';";
             System.out.println(em.getname());
        Statement st = con.createStatement();
        st.execute(query);
        JOptionPane.showMessageDialog(null,"Deleted");
         }
         catch(Exception e)
         {
             JOptionPane.showMessageDialog(null, e);
         }
        
     }
     public void UpdateEmployee(Employee employee)
     {
         Connection con = CP.CreateC();
         try{
        String query = "UPDATE `employee` SET `ename`='"+employee.getname()+"', `ecnic`='"+employee.getCnic()+"', `ephone`="+employee.getphone()+", `eaddress`="+employee.getaddress()+",`esalary`="+employee.getsalary()+" WHERE `ename`='"+employee.getname()+"';";
       Statement s = con.createStatement();
       s.execute(query);
       JOptionPane.showMessageDialog(null, "Updated");
         }
         catch(Exception e)
         {
             JOptionPane.showMessageDialog(null, e);
         }
         
     }
     public void ShowEmployee(String name,String cnic,String phone,String address,String salary)
     {
         
         Connection con = CP.CreateC();
         try{
         String q = "Select *from employee";
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(q);
         Object[]col = {"ID","Name","CNIC","Phone","Address","Salary"};
         Object [][]data = new Object[8][5];
         int i = 0;
         while(rs.next())
         {
             String nme = rs.getString("Name");
             String cn = rs.getString("CNIC");
             String pho = rs.getString("Phone");
             String addre = rs.getString("Address");
             String sly = rs.getString("Salary");
             data[i][0] = nme+"";
             data[i][1] = cn+"";
             data[i][2] = pho+"";
             data[i][3] = addre+"";
             data[i][4] = sly+"";
             i++; 
         }
       
         
         }
         
         catch(Exception e)
         {
             e.printStackTrace();
         }
         
     }
     
     
     
}
