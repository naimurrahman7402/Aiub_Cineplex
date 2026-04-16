import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Login extends JFrame implements MouseListener,ActionListener

{
	JLabel namel,passl,imgLabel;
	JTextField nfield;
	JPasswordField pfield;
	JButton signin,exitbtn,signup,forgotpassbtn,conbtn,adminbtn;
	JPanel panel, panel1;
	Color mycolor;
	Font myfont;
	ImageIcon img,backgroung;
	public Login()
	{
		super("Login");
		this.setSize(1300,780);
		
		
		mycolor=new Color(0,0,0);
		myfont=new Font("Cambria",Font.PLAIN,16);
		
		panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBackground(new Color(0,0,0));
		
		
		
		panel= new JPanel();
		panel.setLayout(null);
		panel.setBounds(305,90,650,520);		
		panel.setBackground(new Color(230,180,200));
		
		namel=new JLabel("Name");
		namel.setBounds(530,250,80,30);
		namel.setOpaque(true);
		namel.setBackground(Color.WHITE);
		namel.setFont(myfont);
		panel.add(namel);
		
		nfield=new JTextField();
		nfield.setBounds(610,250,120,30);
		panel.add(nfield);
		
		passl=new JLabel("Password");
		passl.setBounds(530,300,80,30);
		passl.setBackground(Color.WHITE);
		passl.setFont(myfont);
		passl.setOpaque(true);
		panel.add(passl);
		
		pfield=new JPasswordField();
		pfield.setBounds(610,300,120,30);
		pfield.setEchoChar('*');
		panel.add(pfield);
		
		signin =new JButton("SIGN IN");
		signin.setBounds(530,400,80,30);
		signin.setBackground(Color.BLUE);
		signin.setForeground(Color.BLACK);
		signin.addMouseListener(this);
		signin.addActionListener(this);
		panel.add(signin);
		
		forgotpassbtn=new JButton("Forget Password");
		forgotpassbtn.setBounds(530, 450, 200,30);
		forgotpassbtn.setBackground(Color.PINK);
		forgotpassbtn.addActionListener(this);
		panel.add(forgotpassbtn);
		
		exitbtn=new JButton("Exit");
		exitbtn.setBounds(800,500,70,30);
		exitbtn.setBackground(Color.RED);
		exitbtn.addMouseListener(this);
		exitbtn.addActionListener(this);
		panel.add(exitbtn);
		
		signup=new JButton("Register");
		signup.setBounds(640,400,90,30);
		signup.addActionListener(this);
		panel.add(signup);
		
		adminbtn = new JButton("Admin");
		adminbtn.setBounds(580,550,90,30);
		adminbtn.setForeground(new Color(255,255,255));
		adminbtn.setBackground(new Color(0,0,0));
		adminbtn.setFocusPainted(false);
		adminbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		adminbtn.addActionListener(this);
		panel.add(adminbtn);
		
		conbtn = new JButton("Contribution");
		conbtn.setBounds(03,700,120,30);
		conbtn.setForeground(new Color(255,255,255));
		conbtn.setBackground(new Color(0,0,0));
		conbtn.setFocusPainted(false);
		conbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		conbtn.addActionListener(this);
		panel.add(conbtn);
	   
	   
	    img = new ImageIcon("image/old2.jpg");
		imgLabel = new JLabel(img);
		imgLabel.setBounds(0,0,1300,750);
		panel.add(imgLabel);
		

        //panel1.add (panel);
		this.add(panel);		
	}
	
		
    
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me){
		
		if(me.getSource()==signin)
		{
			signin.setBackground(Color.BLUE);
		}
		else if(me.getSource()==exitbtn)
		{
			exitbtn.setBackground(Color.RED);
		}
		else{
			
		}
		
	}
	public void mouseExited(MouseEvent me){
		
		if(me.getSource()==signin)
		{
			signin.setBackground(Color.BLUE);
		}
		else if(me.getSource()==exitbtn)
		{
			exitbtn.setBackground(Color.RED);
		}
	}
	
	public void actionPerformed(ActionEvent ae){
		
		String command=ae.getActionCommand();
		
		String s1 = nfield.getText();
		String s2 = pfield.getText();
		
		Account a1 = new Account();
		
		if(signin.getText().equals(command))
		{
			
			if(s1.isEmpty()||s2.isEmpty())
			{
				JOptionPane.showMessageDialog(null,"Fill Up");
			}
			else if(a1.getAccount(s1,s2) == true)
			{
			MovieDashboard m1=new MovieDashboard();
			this.setVisible(false);
			m1.setVisible(true);
			}
			
			else{
				JOptionPane.showMessageDialog(null,"Wrong Password");
			}
			
			
		}
		
		else if(signup.getText().equals(command))
		{
			Registration r1 = new Registration();
			r1.setVisible(true);
			this.setVisible(false);
		}
		
		
		else if(forgotpassbtn.getText().equals(command))
		{
			ForgotPassword f1 = new ForgotPassword();
			f1.setVisible(true);
			this.setVisible(false);
		}
		else if(conbtn.getText().equals(command))
		{
			Contribution c1=new Contribution();
			this.setVisible(false);
			c1.setVisible(true);
		}
		else if(adminbtn.getText().equals(command))
		{
			AdminLogin ad1=new AdminLogin();
			this.setVisible(false);
			ad1.setVisible(true);
		}
		
		else if(exitbtn.getText().equals(command))
		{
			System.exit(0);
		}
		
	}
	
	/*public void actionPerformed(ActionEvent e) {  
         
        if(e.getSource() == signin)
		{  
	
	        String command = e.getActionCommand();
			
			String s1 = nfield.getText();
		    String s2 = pfield.getText();
			
			int flag = 0;
		
			if(signin.getText().equals(command))
			{
				if(s1.equals.(getusername()) && s2.equals.(getuserpass()))
				{
					flag = 1;
					
					//new Dashboard();
					//frame.setVisible(false);
				
				}
			}
			
			if (flag == 1)
			{
			home h1 = new home(this);
			h1.setVisible(true);
			this.setVisible(false);
			}
			else
			{
				JOptionPane.showMessageDialog(null, "Invalid Username or password!");
			}
            
			
        }  
		else if(e.getSource() == exitbtn)
		{
			System.exit(0);
		}
    }*/
}