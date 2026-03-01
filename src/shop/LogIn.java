
package shop;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class LogIn {
    
    public void log()
    {
       
        
       ImageIcon firstimg = new ImageIcon("dark.jpg");
        JLabel firstimg_label = new JLabel();
        firstimg_label.setBounds(0,0,500,500);
        Image first_img = firstimg.getImage();
        Image imgScalesfirst  = first_img.getScaledInstance(firstimg_label.getWidth(),firstimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon firstscaledlog = new ImageIcon(imgScalesfirst);
        firstimg_label.setIcon(firstscaledlog);
       
        
        String[] role = {"Select Your Role","Admin","Employee"};
        JLabel roling = new JLabel();
        
        roling.setBounds(58,115,100,100);
        roling.setText("Role");
        roling.setForeground(Color.WHITE);
        roling.setFont(new Font("Segoe Ui",Font.BOLD,20));
        roling.setVerticalAlignment(JLabel.TOP);
        JLabel rol = new JLabel();
        rol.setBounds(58,115,100,100);
        rol.setText("Role");
        rol.setForeground(Color.WHITE);
        rol.setFont(new Font("Segoe Ui",Font.BOLD,20));
        rol.setVerticalAlignment(JLabel.TOP);
        
        JComboBox box = new JComboBox(role);
        box.setBounds(170,110,200,30);
        box.setFont(new Font("Century Gothic",Font.PLAIN,18));
                
        JButton btn = new JButton("LOGIN");
        btn.setBackground(Color.red);
        btn.setForeground(Color.WHITE);
        JTextField tfu = new JTextField();
        tfu.setBounds(170,155,200,30);
        JPasswordField tfp = new JPasswordField();
        tfp.setBounds(170,205,200,30);
        ImageIcon img = new ImageIcon("fresh.jpg");
        JLabel labelimg = new JLabel();
        labelimg.setBounds(0,0,500,500);
        labelimg.setIcon(img);
        JLabel label = new JLabel();
       
        
     //  Resizing the image
       
        label.setText("LOGIN");
        label.setForeground(Color.WHITE);
        label.setBounds(200,10,200,200);
        label.setVerticalAlignment(JLabel.TOP);
        label.setFont(new Font("Segoe UI",Font.PLAIN,36));
        JLabel lu = new JLabel();
        lu.setText("Username");
        lu.setBounds(60,70,200,200);
        lu.setHorizontalAlignment(JLabel.LEFT);
        lu.setFont(new Font("Segoe UI",Font.BOLD,20));
        lu.setForeground(Color.WHITE);
        JLabel lp = new JLabel();
        lp.setText("Password");
        lp.setBounds(60,120,200,200);
        lp.setHorizontalAlignment(JLabel.LEFT);
        lp.setFont(new Font("Serif",Font.BOLD,20));
        lp.setForeground(Color.WHITE);
        btn.setBounds(220,300,100,30);
        JLabel lsign = new JLabel();
        lsign.setBounds(240,250,200,50);
        lsign.setText("SignUp");
        lsign.setFont(new Font("Segoe UI",Font.BOLD,16));
        lsign.setForeground(Color.WHITE);
        
       
         btn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
                
                Connection con = CP.CreateC();
        try{
            String name = tfu.getText();
            String pass = tfp.getText();
           String q = "SELECT *FROM sign WHERE uname=? AND password=?";
           PreparedStatement ps = con.prepareCall(q);
           ps.setString(1,name);
           ps.setString(2,pass);
           ResultSet rs = ps.executeQuery();
           if(rs.next())
           {
               Admin.Dashboard();
               
           }
           else{
               JOptionPane.showMessageDialog(null,"no");
           }
          
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
            }
        });
        
        
        
        
        JFrame frame = new JFrame();
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setSize(500,500);
        frame.setBounds(400,150,500,500);
        frame.add(lsign);
        frame.add(label);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(box);
        frame.add(lu);
        frame.add(lp);
        frame.add(roling);
        frame.add(tfu);
        frame.add(tfp);
        frame.add(firstimg_label);
        frame.add(rol);
        frame.add(btn);
        frame.add(labelimg);
        
        frame.setResizable(false);
        lsign.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent e)
            {
             SignUp.SignUp();
              
                
            }
        });
       
    }
       
      
}




