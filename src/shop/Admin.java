package shop;
import java.lang.*;
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
public class Admin {
    public static void Dashboard() {
         //adding images in bpanel
       CP.CreateC();
       ImageIcon firstimg = new ImageIcon("new.jpg");
        JLabel firstimg_label = new JLabel();
        firstimg_label.setBounds(0,0,200,100);
        Image first_img = firstimg.getImage();
        Image imgScalesfirst  = first_img.getScaledInstance(firstimg_label.getWidth(),firstimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon firstscaledlog = new ImageIcon(imgScalesfirst);
        firstimg_label.setIcon(firstscaledlog);
       ImageIcon home_img = new ImageIcon("box.png"); 
       JLabel home_label = new JLabel();
       home_label.setBounds(0,10,40,30);   
       Image h_img = home_img.getImage();
       Image imgScale = h_img.getScaledInstance(home_label.getWidth(),home_label.getHeight(), Image.SCALE_SMOOTH);
       ImageIcon scaledImg = new ImageIcon(imgScale);
       home_label.setIcon(scaledImg);
       JLabel h_label = new JLabel();
        h_label.setText("HOME");
        h_label.setBounds(40,0,150,50);
        h_label.setFont(new Font("Verdana",Font.BOLD,20));
        h_label.setForeground(Color.WHITE);
        ImageIcon pro_img = new ImageIcon("dairy-products.png");
        JLabel pro_label = new JLabel();
        pro_label.setBounds(0,60,35,40);
        Image p_img = pro_img.getImage();
        Image imgScalep = p_img.getScaledInstance(pro_label.getWidth(),pro_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon scaledImg2 = new ImageIcon(imgScalep);
        pro_label.setIcon(scaledImg2);
        JLabel pp_label = new JLabel();
        pp_label.setText("PRODUCTS");
        pp_label.setBounds(40,60,150,50);
        pp_label.setFont(new Font("Verdana",Font.BOLD,20));
        pp_label.setForeground(Color.WHITE);
        ImageIcon emp_img = new ImageIcon("employee.png");
        JLabel emp_imglabel = new JLabel();
        emp_imglabel.setBounds(0,120,30,40);
        Image e_img = emp_img.getImage();
        Image imgScalee = e_img.getScaledInstance(emp_imglabel.getWidth(),emp_imglabel.getHeight(),Image.SCALE_SMOOTH);
        ImageIcon scaledImg3 = new ImageIcon(imgScalee);
        emp_imglabel.setIcon(scaledImg3);
        
        JLabel e_label = new JLabel();
        e_label.setText("EMPLOYEES");
        e_label.setBounds(40,120,150,50);
        e_label.setFont(new Font("Verdana",Font.BOLD,22));
        e_label.setForeground(Color.WHITE);
        ImageIcon cimg = new ImageIcon("people.png");
        JLabel cimg_label = new JLabel();
        cimg_label.setBounds(0,180,40,50);
        Image c_img = cimg.getImage();
        Image imgScalec = c_img.getScaledInstance(cimg_label.getWidth(),cimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon cscaledImg = new ImageIcon(imgScalec);
        cimg_label.setIcon(cscaledImg);
        JLabel c_label = new JLabel();
        c_label.setText("CUSTOMER");
        c_label.setBounds(40,180,150,50);
        c_label.setFont(new Font("Verdana",Font.BOLD,22));
        c_label.setForeground(Color.WHITE);
        
        ImageIcon bimg = new ImageIcon("bill.png");
        JLabel bimg_label = new JLabel();
        bimg_label.setBounds(0,240,40,50);
        Image b_img = bimg.getImage();
        Image imgScaleb = b_img.getScaledInstance(bimg_label.getWidth(),bimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon bscaledImg = new ImageIcon(imgScaleb);
        bimg_label.setIcon(bscaledImg);
        JLabel b_label = new JLabel();
        b_label.setText("BILL");
        b_label.setBounds(40,240,100,50);
        b_label.setFont(new Font("Verdana",Font.BOLD,22));
        b_label.setForeground(Color.WHITE);
        ImageIcon simg = new ImageIcon("productive.png");
        JLabel simg_label = new JLabel();
        simg_label.setBounds(0,300,40,50);
        Image s_img = simg.getImage();
        Image imgScales = s_img.getScaledInstance(simg_label.getWidth(),simg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon sscaledImg = new ImageIcon(imgScales);
        simg_label.setIcon(sscaledImg);
        JLabel s_label = new JLabel();
        s_label.setText("SUPPLIES");
        s_label.setBounds(40,300,200,50);
        s_label.setFont(new Font("Verdana",Font.BOLD,22));
        s_label.setForeground(Color.WHITE);
        ImageIcon saimg = new ImageIcon("profit.png");
        JLabel saimg_label = new JLabel();
        saimg_label.setBounds(0,350,40,50);
        Image sa_img = saimg.getImage();
        Image imgScalesa = sa_img.getScaledInstance(saimg_label.getWidth(),saimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon sascaledImg = new ImageIcon(imgScalesa);
        saimg_label.setIcon(sascaledImg);
        JLabel sale_label = new JLabel();
        sale_label.setText("SALES");
        sale_label.setBounds(40,360,200,50);
        sale_label.setFont(new Font("Verdana",Font.BOLD,22));
        sale_label.setForeground(Color.WHITE); 
        ImageIcon purimg = new ImageIcon("sales.png");
        JLabel purimg_label = new JLabel();
        purimg_label.setBounds(0,415,40,50);
        Image pur_img = purimg.getImage();
        Image imgScalespur = pur_img.getScaledInstance(purimg_label.getWidth(),purimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon sascaledpurImg = new ImageIcon(imgScalespur);
        purimg_label.setIcon(sascaledpurImg);
        
        JLabel purc_label = new JLabel();
        purc_label.setText("PURCHASE");
        purc_label.setBounds(40,420,200,50);
        purc_label.setFont(new Font("Verdana",Font.BOLD,22));
        purc_label.setForeground(Color.WHITE);
        JLabel cal_label = new JLabel();
        ImageIcon calimg = new ImageIcon("calculator.png");
        JLabel calimg_label = new JLabel();
        calimg_label.setBounds(0,485,40,50);
        Image cal_img = calimg.getImage();
        Image imgScalescal = cal_img.getScaledInstance(calimg_label.getWidth(),calimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon sascaledcal = new ImageIcon(imgScalescal);
        calimg_label.setIcon(sascaledcal);
        cal_label.setText("CALCULATOR");
        cal_label.setBounds(35,490,200,50);
        cal_label.setFont(new Font("Verdana",Font.BOLD,22));
        cal_label.setForeground(Color.WHITE);
        ImageIcon logimg = new ImageIcon("turn-off.png");
        JLabel logimg_label = new JLabel();
        logimg_label.setBounds(0,555,40,40);
        Image log_img = logimg.getImage();
        Image imgScaleslog = log_img.getScaledInstance(logimg_label.getWidth(),logimg_label.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon sascaledlog = new ImageIcon(imgScaleslog);
        logimg_label.setIcon(sascaledlog);
        
        JLabel log_label = new JLabel();
        log_label.setText("LOGOUT");
        log_label.setBounds(40,550,200,50);
        log_label.setFont(new Font("Verdana",Font.BOLD,22));
        log_label.setForeground(Color.WHITE);
        JPanel apanel = new JPanel();
       // ImageIcon img = new ImageIcon("shop.jpg")
        apanel.setBounds(0,0,1500,70);
        apanel.setBackground(new Color(102,0,153));
        apanel.setLayout(null);
       
        //vertical panel
        
        JPanel bpanel = new JPanel();
        bpanel.setLayout(null);
        bpanel.setBounds(0,70,200,740);
        bpanel.setBackground(new Color(102,0,153));
        bpanel.add(simg_label);
        bpanel.add(h_label);
        bpanel.add(home_label);
        bpanel.add(cimg_label);
        bpanel.add(pp_label);
        bpanel.add(pro_label);
        bpanel.add(emp_imglabel);
        bpanel.add(e_label);
         bpanel.add(saimg_label);
         bpanel.add(purimg_label);
         bpanel.add(calimg_label);
        //bpanel.add(cus_label);
        bpanel.add(c_label);
        bpanel.add(bimg_label);
        bpanel.add(b_label);
        bpanel.add(s_label);
        bpanel.add(sale_label);
        bpanel.add(purc_label);
        bpanel.add(cal_label);
        bpanel.add(log_label);
        bpanel.add(logimg_label);
        apanel.add(firstimg_label);
        //Creating JLabel
        JLabel label = new JLabel();
        label.setText("SHOP MANAGEMENT SYSTEM");
        label.setBounds(400,15,800,200);
        label.setVerticalAlignment(JLabel.TOP);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Showcard Gothic",Font.PLAIN,50));
        apanel.add(label);
        
        //Panel For 
        JPanel panel = new JPanel();
        panel.setBounds(200,70,1270,630);
        panel.setLayout(null);
    //    panel.setBackground(Color.RED);
        
        //Product Mouse Click
      
        
        //addding 
        
        
        
       JFrame frame = new JFrame();
        JPanel f_panel = new JPanel();
        f_panel.setBackground(Color.BLACK);
        JLabel wel = new JLabel();
        wel.setText("WELCOME, ");  
        wel.setBounds(450,200,800,40);
        wel.setFont(new Font("Verdana",Font.BOLD,28));
        wel.setForeground(Color.ORANGE);
        f_panel.add(wel);
        JLabel name = new JLabel();
        name.setText("MUHAMMAD FURQAN ABBAS");  
        name.setBounds(320,250,800,60);
        name.setFont(new Font("MV Boli",Font.PLAIN,28));
        name.setForeground(Color.ORANGE);
        f_panel.add(name);
        f_panel.setLayout(null);
        panel.add(f_panel);
        f_panel.setVisible(true);
        f_panel.setBounds(200,70,1270,630);
        f_panel.setLayout(null);
        frame.add(f_panel);
        
        
        //Home Navbar
        h_label.addMouseListener(new MouseAdapter(){
        public void mouseClicked(MouseEvent home){
       
        
        JPanel h_panel = new JPanel();
        h_panel.setBackground(Color.BLACK);
        JLabel wel = new JLabel();
        wel.setText("WELCOME, ");  
        wel.setBounds(450,200,800,40);
        wel.setFont(new Font("MV Boli",Font.BOLD,28));
        wel.setForeground(Color.ORANGE);
        h_panel.add(wel);
        JLabel name = new JLabel();
        name.setText("MUHAMMAD FURQAN ABBAS");  
        name.setBounds(320,250,800,60);
        name.setFont(new Font("MV Boli",Font.PLAIN,28));
        name.setForeground(Color.ORANGE);
        h_panel.add(name);
        panel.add(h_panel);
        h_panel.setVisible(true);
        h_panel.setBounds(200,70,1270,630);
        h_panel.setLayout(null);
        frame.add(h_panel);
        
               }       
               });
        pp_label.addMouseListener(new MouseAdapter(){
               public void mouseClicked(MouseEvent pro){
        JPanel pro_panel = new JPanel();
        //for product id label
        //for product name label
        JLabel lapro = new JLabel();
        lapro.setText("Prodcuts List");
        lapro.setFont(new Font("Segoe UI",Font.BOLD,26));
        lapro.setForeground(new Color(0,71,160));
        lapro.setBounds(500,250,200,50);
        pro_panel.add(lapro);
        JLabel label = new JLabel();
        label.setText("Product Menu");
        label.setForeground(Color.BLUE);
        label.setFont(new Font("Segoe UI",Font.BOLD,20));
        label.setBounds(500,10,200,30);
        pro_panel.add(label);
        JLabel lp_name = new JLabel();
        lp_name.setForeground(new Color(0,71,160));
        lp_name.setFont(new Font("Segoe UI",Font.BOLD,16));
        lp_name.setText("Product Name");
        lp_name.setBounds(10,50,150,30);
        pro_panel.add(lp_name);
       
     
        //for product name textfield
        JTextField tp_name = new JTextField();
        tp_name.setBounds(10,80,180,30);
        pro_panel.add(tp_name);
        //for product quantity label
        JLabel lp_qty = new JLabel();
        lp_qty.setForeground(new Color(0,71,160));
        lp_qty.setFont(new Font("Segoe UI",Font.BOLD,16));
        lp_qty.setText("Product Quantity");
        lp_qty.setBounds(210,50,150,30);
        pro_panel.add(lp_qty);
        //for product qunatity textfield
        JTextField tp_qty = new JTextField();
        tp_qty.setBounds(210,80,180,30);
        pro_panel.add(tp_qty);
        //for product purchasing_price label
        JLabel lp_pp = new JLabel();
        lp_pp.setForeground(new Color(0,71,160));
        lp_pp.setFont(new Font("Segoe UI",Font.BOLD,16));
        lp_pp.setText("P Price");
        lp_pp.setBounds(400,50,120,30);
        pro_panel.add(lp_pp);
        //for product purchasing price textfield
        JTextField tp_pp = new JTextField();
        tp_pp.setBounds(400,80,180,30);
        pro_panel.add(tp_pp);
        //for product retail price label
        JLabel lp_rp = new JLabel();
        lp_rp.setForeground(new Color(0,71,160));
        lp_rp.setFont(new Font("Segoe UI",Font.BOLD,16));
        lp_rp.setText("R Price");
        lp_rp.setBounds(590,50,150,30);
        pro_panel.add(lp_rp);
        //for product retail price textfield
        JTextField tp_rp = new JTextField();
        tp_rp.setBounds(590,80,180,30);
        pro_panel.add(tp_rp);
           
       //Creating the pro-table
       JTable protable = new JTable();
       protable.setFont(new Font("Segoe UI",Font.PLAIN,14));
       JScrollPane sp = new JScrollPane(protable);
       sp.setBounds(10,300,1140,350);
       
       protable.addMouseListener(new MouseAdapter()
       {
           Connection con = CP.CreateC();
           public void mouseClicked(MouseEvent e)
           {
        String name = tp_name.getText();
        int pquan = Integer.parseInt(tp_qty.getText());
        int pprice = Integer.parseInt(tp_pp.getText().trim());
        int rprice = Integer.parseInt(tp_rp.getText().trim());
        try{
       DefaultTableModel m = (DefaultTableModel)protable.getModel();
       int SelectedRow = protable.getSelectedRow();
      // String table_click= (protable.getModel().getValueAt(SelectedRow,0).toString());
       tp_name.setText(m.getValueAt(SelectedRow, 1).toString());
       tp_qty.setText(m.getValueAt(SelectedRow, 2).toString());
       tp_pp.setText(m.getValueAt(SelectedRow, 3).toString());
       tp_rp.setText(m.getValueAt(SelectedRow, 4).toString());
       String q = "Select *from productss";
       PreparedStatement pst = con.prepareStatement(q);
       ResultSet rs = pst.executeQuery();
       
       if(rs.next())
       {
           String add1 = rs.getString("pname");
           tp_name.setText(add1);
           int add2 = rs.getInt("pqty");
           tp_qty.setText(""+add2);
           int add3 = rs.getInt("pprice");
           tp_pp.setText(""+add3);
           int add4 = rs.getInt("rprice");
           tp_rp.setText(""+add4);
       }
        }
        catch(Exception er)
        {
            er.printStackTrace();
        }
           }
       });
      
       Connection con = CP.CreateC();
         try{
             Statement st = con.createStatement();
             String q = "Select * from productss";
             ResultSet rs = st.executeQuery(q);
             ResultSetMetaData rsm = rs.getMetaData();
             DefaultTableModel model = (DefaultTableModel) protable.getModel();
            
             int col = rsm.getColumnCount();
             String[] column = new String[col];
             for(int i=0;i<col;i++)
             {
                 column[i] = rsm.getColumnName(i+1);
                 model.setColumnIdentifiers(column);
                 while(rs.next())
                 {
                     int id = rs.getInt(1);
                     String name = rs.getString(2);
                     int pqty = rs.getInt(3);
                     int pprice = rs.getInt(4);
                     int rprice = rs.getInt(5);
                     Object[] row = {id,name,pqty,pprice,rprice};
                     model.addRow(row);
                 }
                 
                 
             }
             
             
         }
         catch(Exception e)
         {
             e.printStackTrace();
         }
       pro_panel.add(sp);
        //Creating Of Button 
        JButton add_btn = new JButton("Add");
        add_btn.setBackground(new Color(0,71,160));
        add_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        add_btn.setForeground(Color.WHITE);
        add_btn.setBounds(200,140,110,30);
        pro_panel.add(add_btn);
        
        
        
        add_btn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
        String name = tp_name.getText();
        int pquan = Integer.parseInt(tp_qty.getText().trim());
        int pprice = Integer.parseInt(tp_pp.getText().trim());
        int rprice = Integer.parseInt(tp_rp.getText().trim());
        if(pprice>rprice)
        {
            JOptionPane.showMessageDialog(null, "You're entering invalid inforamtion");
        }
               Products pro = new Products(name,pquan,pprice,rprice);
               pro.AddProducts(pro);
               tp_name.setText("");
               tp_qty.setText("");
               tp_pp.setText("");
               tp_rp.setText("");
            }
        });
        JButton upd_btn = new JButton("Update");
        upd_btn.setBackground(new Color(0,71,160));
        upd_btn.setBounds(350,140,110,30);
        upd_btn.setForeground(Color.WHITE);
        upd_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        pro_panel.add(upd_btn);
        
        upd_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
               Connection con = CP.CreateC();
               String name = tp_name.getText();
               int pquan = Integer.parseInt(tp_qty.getText().trim());
               int pprice = Integer.parseInt(tp_pp.getText().trim());
               int rprice = Integer.parseInt(tp_rp.getText().trim());
               Products products = new Products(name,pquan,pprice,rprice);
               products.UpdateProducts(products);
               tp_name.setText("");
               tp_qty.setText("");
               tp_pp.setText("");
               tp_rp.setText("");
            }
        });
        
        JButton del_btn = new JButton("Delete");
        del_btn.setBackground(new Color(0,71,160));
        del_btn.setForeground(Color.WHITE);
        del_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        del_btn.setBounds(500,140,110,30);
        pro_panel.add(del_btn);
        del_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                Connection con = CP.CreateC();
                String name = tp_name.getText();
                Products p = new Products(name);
                p.RemoveProducts(p);
                tp_name.setText("");
                tp_qty.setText("");
                tp_pp.setText("");
                tp_rp.setText("");
            }
        });
        JButton can_btn = new JButton("Cancel");
        can_btn.setBackground(new Color(0,71,160));
        can_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        can_btn.setForeground(Color.WHITE);
        can_btn.setBounds(650,140,110,30);
        pro_panel.add(can_btn);
        can_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
               tp_name.setText("");
               tp_qty.setText("");
               tp_pp.setText("");
               tp_rp.setText("");
            }
        });
        panel.add(pro_panel);
        pro_panel.setVisible(true);
        pro_panel.setBounds(200,70,1275,630);
        pro_panel.setLayout(null);
        pro_panel.setBackground(Color.WHITE);  
        frame.add(pro_panel);
               }       
               });
        //For Employee
        e_label.addMouseListener(new MouseAdapter(){
               public void mouseClicked(MouseEvent emp){
        panel.setBounds(200,70,1270,630);
        JPanel emp_panel = new JPanel();
        JLabel label = new JLabel();
        label.setText("Employee Menu");
        label.setForeground(Color.BLUE);
        label.setFont(new Font("Segoe UI",Font.PLAIN,30));
        label.setBounds(450,10,250,40);
        emp_panel.add(label);
        JLabel lp_name = new JLabel();
        lp_name.setForeground(new Color(0,71,160));
        lp_name.setFont(new Font("Segoe UI",Font.BOLD,16));
        lp_name.setText("Employee Name");
        lp_name.setBounds(10,50,150,30);
        emp_panel.add(lp_name);
        //for product name textfield
        JTextField te_name = new JTextField();
        te_name.setBounds(10,80,180,30);
        emp_panel.add(te_name);
        //for product quantity label
        JLabel le_cnic = new JLabel();
        le_cnic.setForeground(new Color(0,71,160));
        le_cnic.setFont(new Font("Segoe UI",Font.BOLD,16));
        le_cnic.setText("CNIC Number");
        le_cnic.setBounds(210,50,150,30);
        emp_panel.add(le_cnic);
        //for product qunatity textfield
        JTextField te_cnic = new JTextField();
        te_cnic.setBounds(210,80,180,30);
        emp_panel.add(te_cnic);
       
        JLabel le_phone = new JLabel();
        le_phone.setForeground(new Color(0,71,160));
        le_phone.setFont(new Font("Segoe UI",Font.BOLD,16));
        le_phone.setText("Phone Number");
        le_phone.setBounds(400,50,120,30);
        emp_panel.add(le_phone);
        //for product purchasing price textfield
        JTextField te_phone = new JTextField();
        te_phone.setBounds(400,80,180,30);
        emp_panel.add(te_phone);
        //for product retail price label
        JLabel le_address = new JLabel();
        le_address.setForeground(new Color(0,71,160));
        le_address.setFont(new Font("Segoe UI",Font.BOLD,16));
        le_address.setText("Address");
        le_address.setBounds(590,50,150,30);
        emp_panel.add(le_address);
        //for product retail price textfield
        JTextField te_address = new JTextField();
        te_address.setBounds(590,80,180,30);
        emp_panel.add(te_address);
        JLabel le_salary = new JLabel();
        le_salary.setForeground(new Color(0,71,160));
        le_salary.setFont(new Font("Segoe UI",Font.BOLD,16));
        le_salary.setText("Salary");
        le_salary.setBounds(780,50,150,30);
        emp_panel.add(le_salary);
        JTextField te_salary = new JTextField();
        te_salary.setBounds(780,80,180,30);
        emp_panel.add(te_salary);
        
        
        //Creating Of Button 
        JButton add_btn = new JButton("Add");
        add_btn.setBackground(new Color(0,71,160));
        add_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        add_btn.setForeground(Color.WHITE);
        add_btn.setBounds(200,140,110,30);
        emp_panel.add(add_btn);
        
        add_btn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
        String name = te_name.getText().trim();
        String cnic = te_cnic.getText().trim();
        String phone = te_phone.getText().trim();
        String address = te_address.getText().trim();
        String salary = te_salary.getText().trim(); 
                Employee employee = new Employee(name,cnic,phone,address,salary);
                employee.AddEmployee(employee);
                te_name.setText("");
                te_cnic.setText("");
                te_phone.setText("");
                te_address.setText("");
                te_salary.setText("");
            }
        });
        JButton upd_btn = new JButton("Update");
        upd_btn.setBackground(new Color(0,71,160));
        upd_btn.setBounds(350,140,110,30);
        upd_btn.setForeground(Color.WHITE);
        upd_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        emp_panel.add(upd_btn);
        upd_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
        String name = te_name.getText();
        String cnic = te_cnic.getText();
        String phone = te_phone.getText();
        String address = te_address.getText();
        String salary = te_salary.getText();
        Employee employee = new Employee(name,cnic,phone,address,salary);
        employee.UpdateEmployee(employee);
        te_name.setText("");
                te_cnic.setText("");
                te_phone.setText("");
                te_address.setText("");
                te_salary.setText("");
            }
        });
        JButton del_btn = new JButton("Delete");
        del_btn.setBackground(new Color(0,71,160));
        del_btn.setForeground(Color.WHITE);
        del_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        del_btn.setBounds(500,140,110,30);
        emp_panel.add(del_btn);
        del_btn.addActionListener(new ActionListener()
        {
           public void actionPerformed(ActionEvent e)
           {
               String name = te_name.getText();
               Employee em = new Employee(name);
               em.RemoveEmployee(em);
               te_name.setText("");
                te_cnic.setText("");
                te_phone.setText("");
                te_address.setText("");
                te_salary.setText("");
           }
        });
        JButton can_btn = new JButton("Clear");
        can_btn.setBackground(new Color(0,71,160));
        can_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        can_btn.setForeground(Color.WHITE);
        can_btn.setBounds(650,140,110,30);
        emp_panel.add(can_btn);
        can_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                te_name.setText("");
                te_cnic.setText("");
                te_phone.setText("");
                te_address.setText("");
                te_salary.setText("");
            }
        });
        JLabel lapro = new JLabel();
        lapro.setText("Employee's List");
        lapro.setFont(new Font("Segoe UI",Font.BOLD,26));
        lapro.setForeground(new Color(0,71,160));
        lapro.setBounds(500,200,200,50);
        emp_panel.add(lapro);
      //Creating employee table
      JTable emptable = new JTable();
       emptable.setFont(new Font("Segoe UI",Font.PLAIN,14));
       JScrollPane sp = new JScrollPane(emptable);
       sp.setBounds(10,250,1140,350);
       
       Connection con = CP.CreateC();
         try{
            
             Statement st = con.createStatement();
             String q = "Select * from employee";
             ResultSet rs = st.executeQuery(q);
             ResultSetMetaData rsm = rs.getMetaData();
             DefaultTableModel model = (DefaultTableModel) emptable.getModel();
            
             int col = rsm.getColumnCount();
             String[] column = new String[col];
             for(int i=0;i<col;i++)
             {
                 column[i] = rsm.getColumnName(i+1);
                 model.setColumnIdentifiers(column);
                 while(rs.next())
                 {
                     int id = rs.getInt(1);
                     String na = rs.getString(2);
                     String cn = rs.getString(3);
                     String ephon = rs.getString(4);
                     String add = rs.getString(5);
                     String salr = rs.getString(6);
                     Object[] row = {id,na,cn,ephon,add,salr};
                     model.addRow(row);
                 }
                 
                 
             }
             
             
         }
         catch(Exception e)
         {
             e.printStackTrace();
         }
         emp_panel.add(sp);
        panel.add(emp_panel);
        emp_panel.setVisible(true);
        emp_panel.setBounds(200,70,1270,630);
        emp_panel.setLayout(null);
        emp_panel.setBackground(Color.WHITE); 
        frame.add(emp_panel);
        
               }       
               });
        //For 
         c_label.addMouseListener(new MouseAdapter(){
               public void mouseClicked(MouseEvent cus){
                   
        JPanel cus_panel = new JPanel();
        JLabel label = new JLabel();
        label.setText("Customer Menu");
        label.setForeground(Color.BLUE);
        label.setFont(new Font("Segoe",Font.BOLD,20));
        label.setBounds(500,10,200,30);
        cus_panel.add(label);
        JLabel lc_name = new JLabel();
        lc_name.setForeground(new Color(0,71,160));
        lc_name.setFont(new Font("Segoe UI",Font.BOLD,16));
        lc_name.setText("Customer Name");
        lc_name.setBounds(10,50,150,30);
        cus_panel.add(lc_name);
        
     
        
        //for customer name textfield
        JTextField tc_name = new JTextField();
        tc_name.setBounds(10,80,180,30);
        cus_panel.add(tc_name);
        //for product quantity label
        JLabel lc_cnic = new JLabel();
        lc_cnic.setForeground(new Color(0,71,160));
        lc_cnic.setFont(new Font("Segoe UI",Font.BOLD,16));
        lc_cnic.setText("Customer CNIC");
        lc_cnic.setBounds(210,50,150,30);
        cus_panel.add(lc_cnic);
        //for product qunatity textfield
        JTextField tc_cnic = new JTextField();
        tc_cnic.setBounds(210,80,180,30);
        cus_panel.add(tc_cnic);
        //for product purchasing_price label
        JLabel lc_address = new JLabel();
        lc_address.setForeground(new Color(0,71,160));
        lc_address.setFont(new Font("Segoe UI",Font.BOLD,16));
        lc_address.setText("Address");
        lc_address.setBounds(400,50,150,30);
        cus_panel.add(lc_address);
        //for product purchasing price textfield
        JTextField tc_address = new JTextField();
        tc_address.setBounds(400,80,180,30);
        cus_panel.add(tc_address);
        //for product retail price label
        JLabel lc_phone = new JLabel();
        lc_phone.setForeground(new Color(0,71,160));
        lc_phone.setFont(new Font("Segoe UI",Font.BOLD,16));
        lc_phone.setText("Phone");
        lc_phone.setBounds(590,50,150,30);
        cus_panel.add(lc_phone);
        //for product retail price textfield
        JFormattedTextField tc_phone = new JFormattedTextField();
        tc_phone.setBounds(590,80,180,30);
        try{
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
            
        cus_panel.add(tc_phone);
        JLabel lc_amount = new JLabel();
        lc_amount.setForeground(new Color(0,71,160));
        lc_amount.setFont(new Font("Segoe UI",Font.BOLD,16));
        lc_amount.setText("Amount");
        lc_amount.setBounds(780,50,150,30);
        cus_panel.add(lc_amount);
        //for product retail price textfield
        JTextField tc_amount = new JTextField();
        tc_amount.setBounds(780,80,180,30);
        cus_panel.add(tc_amount);
        //Creating Of Button 
        JButton add_btn = new JButton("Add");
        add_btn.setBackground(new Color(0,71,160));
        add_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        add_btn.setForeground(Color.WHITE);
        add_btn.setBounds(200,140,110,30);
        cus_panel.add(add_btn);
        
        
         //Creating the pro-table
        
//       String name = tc_name.getText();
//       String cnic  = tc_cnic.getText();  
//       String address = tc_address.getText();
//       String phone = tc_phone.getText();
//       String amount = tc_amount.getText();
       JLabel lapro = new JLabel();
        lapro.setText("Customer List");
        lapro.setFont(new Font("Segoe UI",Font.BOLD,26));
        lapro.setForeground(new Color(0,71,160));
        lapro.setBounds(500,250,200,50);
        cus_panel.add(lapro);
       JTable custable = new JTable();
       custable.setFont(new Font("Segoe UI",Font.PLAIN,14));
       JScrollPane sp = new JScrollPane(custable);
       sp.setBounds(10,300,1140,350);  
       Connection con = CP.CreateC();
         try{
            
             Statement st = con.createStatement();
             String q = "Select * from cust";
             ResultSet rs = st.executeQuery(q);
             ResultSetMetaData rsm = rs.getMetaData();
             DefaultTableModel model = (DefaultTableModel)custable.getModel();
            
             int col = rsm.getColumnCount();
             String[] column = new String[col];
             for(int i=0;i<col;i++)
             {
                 column[i] = rsm.getColumnName(i+1);
                 model.setColumnIdentifiers(column);
                 while(rs.next())
                 {
                     int id = rs.getInt(1);
                     String name = rs.getString(2);
                     String cnic = rs.getString(3);
                     String address = rs.getString(4);
                     String phone = rs.getString(5);
                     String amount = rs.getString(6);
                     Object[] row = {id,name,cnic,address,phone,amount};
                     model.addRow(row);
                 }
                 
                 
             }
             
             
         }
         catch(Exception e)
         {
             e.printStackTrace();
         }
      cus_panel.add(sp);
       
        add_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent event)
            {
                if(tc_name.getText().equals("")||tc_cnic.getText().equals("")||tc_address.getText().equals("")||tc_phone.getText().equals("")||tc_amount.getText().equals(""))     
                {
                    JOptionPane.showMessageDialog(null,"Fill The Form");
                }
                else{
             String name = tc_name.getText();
             String cnic = tc_cnic.getText();
             String address = tc_address.getText();
             String phone = tc_phone.getText();
             int amount = Integer.parseInt(tc_amount.getText());
             Customer customer = new Customer(name,cnic,address,phone,amount);
             customer.AddCustomer(customer);
             //model.addRow(row);
             if(event.getSource()==add_btn)
                {
                    tc_name.setText("");
                    tc_cnic.setText("");
                    tc_address.setText("");
                    tc_phone.setText("");
                    tc_amount.setText("");
                    JOptionPane.showMessageDialog(null,"Added Successfully");
                }
                }
                
                }
                
        });
        JButton upd_btn = new JButton("Update");
        upd_btn.setBackground(new Color(0,71,160));
        upd_btn.setBounds(350,140,110,30);
        upd_btn.setForeground(Color.WHITE);
        upd_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        cus_panel.add(upd_btn);
        upd_btn.addActionListener(new ActionListener()
                {
                    public void actionPerformed(ActionEvent e)
                    {
                    String name = tc_name.getText();
                    String cnic = tc_cnic.getText();
                    String address = tc_address.getText();
                    String phone = tc_phone.getText();
                    int amount = Integer.parseInt(tc_amount.getText());
                    Customer customer = new Customer(name,cnic,address,phone,amount);
                    customer.AddCustomer(customer);
                    tc_name.setText("");
                    tc_cnic.setText("");
                    tc_address.setText("");
                    tc_phone.setText("");
                    tc_amount.setText("");
                    }
                }
        );
        
        JButton del_btn = new JButton("Delete");
        del_btn.setBackground(new Color(0,71,160));
        del_btn.setForeground(Color.WHITE);
        del_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        del_btn.setBounds(500,140,110,30);
        cus_panel.add(del_btn);
        del_btn.addActionListener(new ActionListener()
        {
           public void actionPerformed(ActionEvent e)
           {
               String name = tc_name.getText();
              Customer customer = new Customer(name);
              customer.RemoveCustomer(customer);
               System.out.println(name);
                tc_name.setText("");
                    tc_cnic.setText("");
                    tc_address.setText("");
                    tc_phone.setText("");
                    tc_amount.setText("");
               
           }
        });
        JButton can_btn = new JButton("Cancel");
        can_btn.setBackground(new Color(0,71,160));
        can_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        can_btn.setForeground(Color.WHITE);
        can_btn.setBounds(650,140,110,30);
        cus_panel.add(can_btn);
        can_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                    tc_name.setText("");
                    tc_cnic.setText("");
                    tc_address.setText("");
                    tc_phone.setText("");
                    tc_amount.setText("");
            }
        });
        
        panel.add(cus_panel);
        cus_panel.setVisible(true);
        cus_panel.setBounds(200,70,1270,630);
        cus_panel.setLayout(null);
        cus_panel.setBackground(Color.WHITE);
        frame.add(cus_panel);
               }       
               });
        b_label.addMouseListener(new MouseAdapter()
        {
            public void mouseClicked(MouseEvent bill)
            {
        JPanel bi_panel = new JPanel();
        JLabel label = new JLabel();
        label.setText("Bill Menu");
        label.setForeground(Color.BLUE);
        label.setFont(new Font("Segoe",Font.BOLD,20));
        label.setBounds(500,10,200,30);
        bi_panel.add(label);
        JLabel lb_name = new JLabel();
        lb_name.setForeground(new Color(0,71,160));
        lb_name.setFont(new Font("Segoe UI",Font.BOLD,16));
        lb_name.setText("Cashier Name");
        lb_name.setBounds(10,50,150,30);
        bi_panel.add(lb_name);
        JLabel lapro = new JLabel();
        lapro.setText("Generated Bill");
        lapro.setFont(new Font("Segoe UI",Font.BOLD,26));
        lapro.setForeground(new Color(0,71,160));
        lapro.setBounds(500,250,200,50);
        bi_panel.add(lapro);
        //for product name textfield
        JTextField tb_name = new JTextField();
        tb_name.setBounds(10,80,180,30);
        bi_panel.add(tb_name);
        //for product quantity label
        JLabel lb_cname = new JLabel();
        lb_cname.setForeground(new Color(0,71,160));
        lb_cname.setFont(new Font("Segoe UI",Font.BOLD,16));
        lb_cname.setText("Customer Name");
        lb_cname.setBounds(210,50,150,30);
        bi_panel.add(lb_cname);
        //for product qunatity textfield
        JTextField tb_cname = new JTextField();
        tb_cname.setBounds(210,80,180,30);
        bi_panel.add(tb_cname);
        //for product purchasing_price label
        JLabel lb_address = new JLabel();
        lb_address.setForeground(new Color(0,71,160));
        lb_address.setFont(new Font("Segoe UI",Font.BOLD,16));
        lb_address.setText("Address");
        lb_address.setBounds(400,50,120,30);
        bi_panel.add(lb_address);
        //for product purchasing price textfield
        JTextField tb_address = new JTextField();
        tb_address.setBounds(400,80,180,30);
        bi_panel.add(tb_address);
        //for product retail price label
        JLabel lb_phone = new JLabel();
        lb_phone.setForeground(new Color(0,71,160));
        lb_phone.setFont(new Font("Segoe UI",Font.BOLD,16));
        lb_phone.setText("Phone");
        lb_phone.setBounds(590,50,150,30);
        bi_panel.add(lb_phone);
        //for product retail price textfield
        JTextField tb_phone = new JTextField();
        tb_phone.setBounds(590,80,180,30);
        bi_panel.add(tb_phone);
        JLabel lb_amount = new JLabel();
        lb_amount.setForeground(new Color(0,71,160));
        lb_amount.setFont(new Font("Segoe UI",Font.BOLD,16));
        lb_amount.setText("Amount");
        lb_amount.setBounds(780,50,150,30);
        bi_panel.add(lb_amount);
        //for product retail price textfield
        JTextField tb_amount = new JTextField();
        tb_amount.setBounds(780,80,180,30);
        bi_panel.add(tb_amount);
        //Creating Of Button 
        JButton generate_btn = new JButton("Generate");
        generate_btn.setBackground(new Color(0,71,160));
        generate_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        generate_btn.setForeground(Color.WHITE);
        generate_btn.setBounds(200,140,130,30);
        bi_panel.add(generate_btn);
        JTextArea ta = new JTextArea();
        ta.setText("");
        ta.setFont(new Font("Segoe UI",Font.PLAIN,20));
        ta.setForeground(Color.BLACK);
        ta.setBounds(500,300,700,200);
        bi_panel.add(ta);
        generate_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
           String cashier_name = tb_name.getText();
           String customer_name = tb_cname.getText();
           String address = tb_address.getText();
           String phone = tb_phone.getText();
           String amount = tb_amount.getText();
           ta.append("Furqan Shopping Mart"+"\n"+
   "----------------"+"\n"+
   "Cashier Name: "+cashier_name+"\n"+
   "Customer Name: "+customer_name+"\n"+
   "Address: "+address+"\n"+"Phone: "+phone+"\n"+
   "Amount: "+amount
                   );
           tb_name.setText("");
           tb_cname.setText("");
           tb_address.setText("");
           tb_phone.setText("");
           tb_amount.setText("");
           
           
             }
                
        });
        
        JButton can_btn = new JButton("Cancel");
        can_btn.setBackground(new Color(0,71,160));
        can_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        can_btn.setForeground(Color.WHITE);
        can_btn.setBounds(650,140,110,30);
        bi_panel.add(can_btn);
         //Creating The Search TextField
         JTextField te_search = new JTextField();
         te_search.setBounds(900,180,250,30);
         te_search.setText("Type Here To Search");
         te_search.setFont(new Font("Segoe UI",Font.PLAIN,18));
         te_search.setForeground(Color.BLACK);
        bi_panel.add(te_search);
         

       
  
       
       
        panel.add(bi_panel);
        bi_panel.setVisible(true);
        bi_panel.setBounds(200,70,1270,630);
        bi_panel.setLayout(null);
        bi_panel.setBackground(Color.WHITE);    
        frame.add(bi_panel);
      
                frame.add(bi_panel);
            }
        });
        s_label.addMouseListener(new MouseAdapter()
        {
            public void mouseClicked(MouseEvent supp)
            {
                JPanel s_panel = new JPanel();
        JLabel label = new JLabel();
        label.setText("Supplier Menu");
        label.setForeground(Color.BLUE);
        label.setFont(new Font("Segoe",Font.BOLD,20));
        label.setBounds(500,10,200,30);
        s_panel.add(label);
        JLabel lapro = new JLabel();
        lapro.setText("Supplier List");
        lapro.setFont(new Font("Segoe UI",Font.BOLD,26));
        lapro.setForeground(new Color(0,71,160));
        lapro.setBounds(500,250,200,50);
        s_panel.add(lapro);
        JLabel ls_name = new JLabel();
        ls_name.setForeground(new Color(0,71,160));
        ls_name.setFont(new Font("Segoe UI",Font.BOLD,16));
        ls_name.setText("Supplier Name");
        ls_name.setBounds(10,50,150,30);
        s_panel.add(ls_name);
        
        //for product name textfield
        JTextField ts_name = new JTextField();
        ts_name.setBounds(10,80,180,30);
        s_panel.add(ts_name);
        //for product quantity label
        JLabel ls_vname = new JLabel();
        ls_vname.setForeground(new Color(0,71,160));
        ls_vname.setFont(new Font("Segoe UI",Font.BOLD,16));
        ls_vname.setText("Company");
        ls_vname.setBounds(210,50,150,30);
        s_panel.add(ls_vname);
        //for product qunatity textfield
        JTextField ts_company = new JTextField();
        ts_company.setBounds(210,80,180,30);
        s_panel.add(ts_company);
        //for product purchasing_price label
        JLabel ls_phone = new JLabel();
        ls_phone.setForeground(new Color(0,71,160));
        ls_phone.setFont(new Font("Segoe UI",Font.BOLD,16));
        ls_phone.setText("Phone");
        ls_phone.setBounds(400,50,120,30);
        s_panel.add(ls_phone);
        //for product purchasing price textfield
        JTextField ts_phone = new JTextField();
        ts_phone.setBounds(400,80,180,30);
        s_panel.add(ts_phone);
        //for product retail price label
        JLabel ls_dues = new JLabel();
        ls_dues.setForeground(new Color(0,71,160));
        ls_dues.setFont(new Font("Segoe UI",Font.BOLD,16));
        ls_dues.setText("Dues");
        ls_dues.setBounds(590,50,150,30);
        s_panel.add(ls_dues);
        //for product retail price textfield
        JTextField ts_dues = new JTextField();
        ts_dues.setBounds(590,80,180,30);
        s_panel.add(ts_dues);
        
        //Creating Of Button 
        JButton add_btn = new JButton("Add");
        add_btn.setBackground(new Color(0,71,160));
        add_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        add_btn.setForeground(Color.WHITE);
        add_btn.setBounds(200,140,110,30);
        s_panel.add(add_btn);
        add_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
            
                String name = ts_name.getText();
                String dues = ts_dues.getText();
                String phone = ts_phone.getText();
                String company = ts_company.getText();
                Supplies supplies = new Supplies(name,dues,phone,company);
                supplies.addSupplier(supplies);
                ts_name.setText("");
                ts_company.setText("");
                ts_dues.setText("");
                ts_phone.setText("");
                }
                
        });
        JButton upd_btn = new JButton("Update");
        upd_btn.setBackground(new Color(0,71,160));
        upd_btn.setBounds(350,140,110,30);
        upd_btn.setForeground(Color.WHITE);
        upd_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        s_panel.add(upd_btn);
        upd_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
               String name = ts_name.getText();
                String dues = ts_dues.getText();
                String phone = ts_phone.getText();
                String company = ts_company.getText();
                Supplies supplies = new Supplies(name,dues,phone,company);
                supplies.updateSupplier(supplies);
                ts_name.setText("");
                ts_company.setText("");
                ts_dues.setText("");
                ts_phone.setText("");
                
            }
        });
        
        JButton del_btn = new JButton("Delete");
        del_btn.setBackground(new Color(0,71,160));
        del_btn.setForeground(Color.WHITE);
        del_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        del_btn.setBounds(500,140,110,30);
        s_panel.add(del_btn);
        del_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                String name = ts_name.getText();
                Supplies supplies = new Supplies(name);
                supplies.removeSupplier(supplies);
                ts_name.setText("");
                ts_dues.setText("");
                ts_company.setText("");
                ts_phone.setText("");
                //Code here
            }
        });
        JButton can_btn = new JButton("Cancel");
        can_btn.setBackground(new Color(0,71,160));
        can_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        can_btn.setForeground(Color.WHITE);
        can_btn.setBounds(650,140,110,30);
        s_panel.add(can_btn);
        can_btn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
                ts_name.setText("");
                ts_dues.setText("");
                ts_company.setText("");
                ts_phone.setText("");
            }
        });
         
        JTable supptable = new JTable();
       supptable.setFont(new Font("Segoe UI",Font.PLAIN,14));
       JScrollPane sp = new JScrollPane(supptable);
       sp.setBounds(10,300,1140,350);  
       s_panel.add(sp);
       
       //Creating the supplier table
        Connection con = CP.CreateC();
         try{
             Statement st = con.createStatement();
             String q = "Select * from supplies";
             ResultSet rs = st.executeQuery(q);
             ResultSetMetaData rsm = rs.getMetaData();
             DefaultTableModel model = (DefaultTableModel) supptable.getModel();
            
             int col = rsm.getColumnCount();
             String[] column = new String[col];
             for(int i=0;i<col;i++)
             {
                 column[i] = rsm.getColumnName(i+1);
                 model.setColumnIdentifiers(column);
                 while(rs.next())
                 {
                     int id = rs.getInt(1);
                     String name = rs.getString(2);
                     String pqty = rs.getString(3);
                     String pprice = rs.getString(4);
                     String rprice = rs.getString(5);
                     Object[] row = {id,name,pqty,pprice,rprice};
                     model.addRow(row);
                 }
                 
                 
             }
             
             
         }
         catch(Exception e)
         {
             e.printStackTrace();
         }
      
       
       
        panel.add(s_panel);
        s_panel.setVisible(true);
        s_panel.setBounds(200,70,1270,630);
        s_panel.setLayout(null);
        s_panel.setBackground(Color.WHITE);    
        frame.add(s_panel);
      
                frame.add(s_panel);
            }
        });
        sale_label.addMouseListener(new MouseAdapter()
        {
            public void mouseClicked(MouseEvent sale)
            {
               JPanel sale_panel = new JPanel();
               sale_panel.setBackground(Color.WHITE);
               JLabel l_total = new JLabel();
               l_total.setText("TOTAL SALE");
               l_total.setBounds(10,10,250,70);
               l_total.setForeground(Color.WHITE);
               l_total.setFont(new Font("Microsot JhengHei UI Light",Font.BOLD,36));
               sale_panel.add(l_total);
               JLabel ln_total = new JLabel();
               ln_total.setText("31,400 PKR");
               ln_total.setBounds(10,80,250,70);
               ln_total.setForeground(Color.ORANGE);
               ln_total.setFont(new Font("Microsot JhengHei UI Light",Font.BOLD,36));
               sale_panel.add(ln_total);
               JLabel l_purc = new JLabel();
               l_purc.setText("TOTAL PURCHASE");
               l_purc.setBounds(500,10,400,70);
               l_purc.setForeground(Color.WHITE);
               l_purc.setFont(new Font("Microsot JhengHei UI Light",Font.BOLD,36));
               sale_panel.add(l_purc);
               JLabel ln_purc = new JLabel();
               ln_purc.setText("10,450 PKR");
               ln_purc.setBounds(500,80,400,70);
               ln_purc.setForeground(Color.ORANGE);
               ln_purc.setFont(new Font("Microsot JhengHei UI Light",Font.BOLD,36));
               sale_panel.add(ln_purc);
               
               panel.add(sale_panel);
               sale_panel.setVisible(true);
               sale_panel.setBounds(200,70,1270,630);
               sale_panel.setLayout(null);
               sale_panel.setBackground(Color.gray);
               frame.add(sale_panel);
            }
        });
        purc_label.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent e)
            {
        JPanel purc_panel = new JPanel();
        JLabel label = new JLabel();
        label.setText("Purchasing Menu");
        label.setForeground(Color.BLUE);
        label.setFont(new Font("Segoe",Font.BOLD,20));
        label.setBounds(500,10,200,30);
        purc_panel.add(label);
        JLabel lpp_name = new JLabel();
        lpp_name.setForeground(new Color(0,71,160));
        lpp_name.setFont(new Font("Segoe UI",Font.BOLD,16));
        lpp_name.setText("Company Name");
        lpp_name.setBounds(10,50,150,30);
        purc_panel.add(lpp_name);
     
        //for company name textfield
        JTextField tpp_name = new JTextField();
        tpp_name.setBounds(10,80,180,30);
        purc_panel.add(tpp_name);
        //for product quantity label
        JLabel lpp_pay = new JLabel();
        lpp_pay.setForeground(new Color(0,71,160));
        lpp_pay.setFont(new Font("Segoe UI",Font.BOLD,16));
        lpp_pay.setText("Pay Amount");
        lpp_pay.setBounds(210,50,150,30);
        purc_panel.add(lpp_pay);
        //for product qunatity textfield
        JTextField tpp_pay = new JTextField();
        tpp_pay.setBounds(210,80,180,30);
        purc_panel.add(tpp_pay);
        //for product purchasing_price label
        JLabel lpp_total = new JLabel();
        lpp_total.setForeground(new Color(0,71,160));
        lpp_total.setFont(new Font("Segoe UI",Font.BOLD,16));
        lpp_total.setText("Toal Amount");
        lpp_total.setBounds(400,50,120,30);
        purc_panel.add(lpp_total);
        JLabel lapro = new JLabel();
        lapro.setText("Purchasing List");
        lapro.setFont(new Font("Segoe UI",Font.BOLD,26));
        lapro.setForeground(new Color(0,71,160));
        lapro.setBounds(500,250,200,50);
        purc_panel.add(lapro);
        //for product purchasing price textfield
        JTextField tpp_total = new JTextField();
        tpp_total.setBounds(400,80,180,30);
        purc_panel.add(tpp_total);
        //for product retail price label
        JLabel lp_phone = new JLabel();
        lp_phone.setForeground(new Color(0,71,160));
        lp_phone.setFont(new Font("Segoe UI",Font.BOLD,16));
        lp_phone.setText("Left Amount");
        lp_phone.setBounds(590,50,150,30);
        purc_panel.add(lp_phone);
        //for product retail price textfield
        JTextField tpp_left = new JTextField();
        tpp_left.setBounds(590,80,180,30);
        purc_panel.add(tpp_left);
        //Creating Of Button 
        JButton add_btn = new JButton("Add");
        add_btn.setBackground(new Color(0,71,160));
        add_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        add_btn.setForeground(Color.WHITE);
        add_btn.setBounds(200,140,110,30);
        purc_panel.add(add_btn);
       
        add_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
               String cname = tpp_name.getText().trim();
               int pay = Integer.parseInt(tpp_pay.getText().trim());
               int total = Integer.parseInt(tpp_total.getText().trim());
               int left = total-pay; 
               tpp_left.setText(String.valueOf(left));
               Purchase purchase = new Purchase(cname,pay,total,left);
               purchase.AddPurchase(purchase);
               tpp_name.setText("");
               tpp_pay.setText("");
               tpp_total.setText("");
               tpp_left.setText("");
               
            }
        });
        JButton upd_btn = new JButton("Update");
        upd_btn.setBackground(new Color(0,71,160));
        upd_btn.setBounds(350,140,110,30);
        upd_btn.setForeground(Color.WHITE);
        upd_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        purc_panel.add(upd_btn);
        upd_btn.addActionListener(new ActionListener()
        {
           public void actionPerformed(ActionEvent e)
           {
               String cname = tpp_name.getText().trim();
               int pay = Integer.parseInt(tpp_pay.getText().trim());
               int total = Integer.parseInt(tpp_total.getText().trim());
               int left = total-pay; 
               Purchase purchase = new Purchase(cname,pay,total,left);
               purchase.UpdatePurchase(purchase);
               tpp_name.setText("");
               tpp_pay.setText("");
               tpp_total.setText("");
               tpp_left.setText("");
               
               //Code here
           }
        });
        
        JButton del_btn = new JButton("Delete");
        del_btn.setBackground(new Color(0,71,160));
        del_btn.setForeground(Color.WHITE);
        del_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        del_btn.setBounds(500,140,110,30);
        purc_panel.add(del_btn);
        del_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
               String compname = tpp_name.getText();
               Purchase purchase = new Purchase(compname);
               purchase.RemovePurchase(purchase);
                tpp_name.setText("");
               tpp_pay.setText("");
               tpp_total.setText("");
               tpp_left.setText("");
                //Code here
            } 
        });
        JButton can_btn = new JButton("Cancel");
        can_btn.setBackground(new Color(0,71,160));
        can_btn.setFont(new Font("Segoe UI",Font.BOLD,20));
        can_btn.setForeground(Color.WHITE);
        can_btn.setBounds(650,140,110,30);
        purc_panel.add(can_btn);
        can_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
               tpp_name.setText("");
               tpp_pay.setText("");
               tpp_total.setText("");
               tpp_left.setText("");
            }
        });
         
       JTable purctable = new JTable();
       purctable.setFont(new Font("Segoe UI",Font.PLAIN,14));
       JScrollPane sp = new JScrollPane(purctable);
       sp.setBounds(10,300,1140,350);  
       Connection con = CP.CreateC();
         try{
             Statement st = con.createStatement();
             String q = "Select * from purch";
             ResultSet rs = st.executeQuery(q);
             ResultSetMetaData rsm = rs.getMetaData();
             DefaultTableModel model = (DefaultTableModel)purctable.getModel();
             int col = rsm.getColumnCount();
             String[] column = new String[col];
             for(int i=0;i<col;i++)
             {
                 column[i] = rsm.getColumnName(i+1);
                 model.setColumnIdentifiers(column);
                 while(rs.next())
                 {
                     int id = rs.getInt(1);
                     String compname = rs.getString(2);
                     int pays = rs.getInt(3);
                     int dues = rs.getInt(4);
                     int lefts = rs.getInt(5);
                     Object[] row = {id,compname,pays,dues,lefts};
                     model.addRow(row);
                 }
                 
                 
             }
             
             
         }
         catch(Exception ex)
         {
             ex.printStackTrace();
         }
      purc_panel.add(sp);
      
        panel.add(purc_panel);
        purc_panel.setVisible(true);
        purc_panel.setBounds(200,70,1270,630);
        purc_panel.setLayout(null);
        purc_panel.setBackground(Color.WHITE);
        frame.add(purc_panel);
            }
        });
        
        
        cal_label.addMouseListener(new MouseAdapter()
        {
            public void mouseClicked(MouseEvent cal)
            {
                Runtime run = Runtime.getRuntime();
                try{
                    run.exec("calc");
                }
                catch(Exception e)
                {
                    JOptionPane.showMessageDialog(null,"Facing Issue");
                }
            }
        });
        log_label.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent log)
            {
                frame.dispose();
            }
            
        });
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1500,740);
        frame.setLayout(null);
        //adding components
        bpanel.setLayout(null);
        frame.add(apanel);
        frame.add(bpanel);
        frame.add(panel);
    }
}
