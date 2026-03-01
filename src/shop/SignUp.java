
package shop;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class SignUp {
    static JTextField tfn = new JTextField();
    static JTextField tfu = new JTextField();
    static JPasswordField tfpass = new JPasswordField();
    static JTextField tfphone = new JTextField();
    public static void SignUp()
    {
       
      ImageIcon img = new ImageIcon("influencer.png");
       JLabel img_label = new JLabel();
       img_label.setBounds(390,100,550,500);
       img_label.setIcon(img);
       JButton btn = new JButton("Submit");
       
       btn.setBounds(250,500,100,40);
       btn.setBackground(new Color(102,0,153));
       btn.setForeground(Color.WHITE);
       btn.setFont(new Font("Arial",Font.BOLD,20));
       
       btn.addActionListener(new ActionListener()
       {
           public void actionPerformed(ActionEvent e)
           {
                SignUp s = new SignUp();
                if(e.getSource()==btn)
               {
               if(tfn.getText().equals("")||tfu.getText().equals("")||tfpass.getText().equals("")||tfphone.getText().equals(""))
               {
                  btn.setEnabled(false);
                  JOptionPane.showMessageDialog(null,"Ivalid Inforamtion"); 
               }
               else{
                   System.out.println(tfphone.getText());
                   Connection con = CP.CreateC();
            try{
            String name = tfn.getText();
            String user_name = tfu.getText();
            String pass = tfpass.getText();
            String phone = tfphone.getText();
            String q = "Insert into sign(name,uname,phone,password) values(?,?,?,?)";
            PreparedStatement pstm = con.prepareStatement(q);
            pstm.setString(1,name);
            pstm.setString(2,user_name);
            pstm.setString(3,phone);
            pstm.setString(4,pass);
            pstm.execute();
            JOptionPane.showMessageDialog(null,"Created Successfully..");
            tfn.setText("");
            tfu.setText("");
            tfphone.setText("");
            tfpass.setText("");
            
            
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null,"We are solving your issue");
        }
               }
               }
               
              
           }
       });
       
       
       
       
       JRadioButton rbtnm = new JRadioButton("Male");
       rbtnm.setBounds(130,430,90,50);
       rbtnm.setBackground(Color.WHITE);
       JRadioButton rbtnf = new JRadioButton("Female");
       rbtnf.setBounds(220,430,90,50);
       rbtnf.setBackground(Color.WHITE);
       tfn.setBounds(140,130,250,30);
       tfu.setBounds(140,180,250,30);
       tfpass.setBounds(140,230,250,30);
       tfphone.setBounds(140,280,250,30);
      //CheckBox
      String[] city = {"Select Your City","Lahore","Gujrat","Islamabad","Karachi","Gujranwala","Sialkot","Kashmir","Quetta","Hyderabad","Multan","Gujranwala","Sialkot","Pesahwar","Kharian",
      "Bhimber","Swat","Hunza","Murree","Abbtobad","Taxila","Muridke","Kamoke","Rawalpindi","LalaMusa","Mardan","Jehlum","Dina"
      };
      JComboBox cb = new JComboBox(city);
      
      cb.setBounds(140,330,250,30);
      cb.setBackground(Color.WHITE);
      cb.setFont(new Font("Segoe UI",Font.PLAIN,16));
      String[] role = {"Select Your Role","Admin", "Employee"};
      JComboBox r = new JComboBox(role);
      r.setFont(new Font("Segoe UI",Font.PLAIN,16));
      r.setBounds(140,380,250,30);
      r.setBackground(Color.WHITE);
  
          
       JLabel imglabel = new JLabel();
       JLabel label = new JLabel();
       JLabel ln = new JLabel();
       JLabel lu = new JLabel();
       JLabel lp = new JLabel();
       JLabel lc = new JLabel();
       JLabel lcity = new JLabel();
       JLabel lrole = new JLabel();
       JLabel lgender = new JLabel();
     imglabel.setBounds(0,0,800,700);
     imglabel.setIcon(img);
     label.setText("Welcome To SignUp Page");
     label.setFont(new Font("Segoe UI", Font.BOLD,48));
     label.setBounds(200,0,900,200);
     label.setHorizontalTextPosition(JLabel.CENTER);
     label.setVerticalTextPosition(JLabel.TOP);
     label.setVerticalAlignment(JLabel.TOP);
     ln.setText("Name");
     ln.setBounds(40,100,90,90);
     ln.setHorizontalAlignment(JLabel.LEFT);
     ln.setFont(new Font("Segoe UI", Font.PLAIN,20));
     lu.setText("UserName");
     lu.setBounds(40,150,100,90);
     lu.setHorizontalAlignment(JLabel.LEFT);
     lu.setFont(new Font("Segoe UI", Font.PLAIN,20));
     lp.setText("Password");
     lp.setBounds(40,200,90,90);
     lp.setHorizontalAlignment(JLabel.LEFT);
     lp.setFont(new Font("Segoe UI", Font.PLAIN,20));
     lc.setText("Phone");
     lc.setBounds(40,250,90,90);
     lc.setHorizontalAlignment(JLabel.LEFT);
     lc.setFont(new Font("Segoe UI", Font.PLAIN,20));
     lcity.setText("Your City");
     lcity.setBounds(40,300,90,90);
     lcity.setHorizontalAlignment(JLabel.LEFT);
     lcity.setFont(new Font("Segoe UI", Font.PLAIN,20));
     lrole.setText("Your Role");
     lrole.setBounds(40,350,90,90);
     lrole.setHorizontalAlignment(JLabel.LEFT);
     lrole.setFont(new Font("Segoe UI", Font.PLAIN,20));
     lgender.setText("Gender");
     lgender.setBounds(40,410,90,80);
     lgender.setHorizontalAlignment(JLabel.LEFT);
     lgender.setFont(new Font("Segoe UI", Font.PLAIN,20));
       

       JFrame frame = new JFrame();
       frame.setSize(940,700);// first is width
      frame.setLayout(null);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setIconImage(img.getImage());
     
     frame.setResizable(false);
     frame.add(img_label);
     Container c = frame.getContentPane();
     c.setBackground(Color.WHITE);
       frame.add(label);
       frame.add(ln);
       frame.add(lu);
       frame.add(lp);
       frame.add(lc);
       frame.add(lcity);
       frame.add(lrole);
       //frame.add(lg);
       frame.add(tfn);
       frame.add(tfu);
       frame.add(tfphone);
       frame.add(tfpass);
       frame.add(cb);
       frame.add(r); 
      frame.add(lgender);
       frame.add(rbtnm);
       frame.add(rbtnf);
        frame.add(btn);
        frame.setBackground(Color.WHITE);
       frame.setVisible(true);
       
       
       //Creating the datatypes
//       String name = 
//       String user_name;
//       String password;
//       String contact;
//       
       
    }
    public void StoreData()
    {
      
    }
    
    
}
