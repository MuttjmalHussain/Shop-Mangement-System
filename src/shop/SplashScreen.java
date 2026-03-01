
package shop;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class SplashScreen {
     
    public SplashScreen(){
       JFrame frame = new JFrame();
       JPanel panel = new JPanel();
       panel.setLayout(null);
       panel.setSize(600,400);
       panel.setBackground(new Color(0,71,160));
       JLabel label = new JLabel();
       label.setText("Shop Management System");
       label.setFont(new Font("Century Gothic",Font.BOLD,34));
       label.setForeground(Color.WHITE);
       label.setBounds(90,20,450,60);
       panel.add(label);
       JProgressBar bar = new JProgressBar();
       bar.setBounds(100,300,400,15);
       panel.add(bar);
       JLabel progress = new JLabel();
       progress.setBounds(300,320,100,70);
       progress.setFont(new Font("Segoe UI",Font.BOLD,20));
       progress.setForeground(Color.WHITE);
       progress.setText("0%");
       frame.setBounds(450,150,500,300);
       panel.add(progress);
       JLabel imglabel = new JLabel();
       ImageIcon firstimg = new ImageIcon("logo.jpg");
        JLabel firstimg_label = new JLabel();
        firstimg_label.setBounds(100,100,400,200);
        Image first_img = firstimg.getImage();
        Image imgScalesfirst  = first_img.getScaledInstance(firstimg_label.getWidth(),firstimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon firstscaledlog = new ImageIcon(imgScalesfirst);
        firstimg_label.setIcon(firstscaledlog);
        frame.add(firstimg_label);
       frame.setUndecorated(true);
      // frame.setVisible(true);
       frame.add(panel);
       frame.setSize(600,400);
       frame.setLayout(null);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setVisible(true);
       
           for(int i=0;i<=100;i++)
           {
               try{
           Thread.sleep(40);
           bar.setValue(i);
           progress.setText(i+" %");
           if(i==100)
           {
               frame.dispose();
           }    
           }
               catch(Exception e)
       {
           e.printStackTrace();
       }
       }
       
    }
     
   
}