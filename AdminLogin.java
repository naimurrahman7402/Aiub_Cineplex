import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminLogin extends JFrame implements ActionListener
{
	JPanel panel1;
	JLabel namelbl,passlbl,label1;
	JTextField nametf,passtf;
	JButton btn1,btn2,btn3;
	
	
	public AdminLogin()
	{
		this.setTitle("Admin Page");
		this.setSize(1366,768);
		panel1= new JPanel();
		panel1.setLayout(null);
		
		JOptionPane.showMessageDialog(null, "Username is 'admin' and Password is 'admin'");
		
		label1 = new JLabel();
        label1.setText("Admin Login");
        label1.setBounds(420, 50, 500, 90);
		label1.setFont(new Font("Algerian",Font.BOLD,60));
		
		//NAME
		namelbl = new JLabel("Name");
		namelbl.setBounds(450,180,80,34);
		namelbl.setFont(new Font("serif",Font.PLAIN,25));
		
		nametf = new JTextField();
		nametf.setBounds(570,180,300,34);
		nametf.setForeground(new Color(211,211,211));
		nametf.setBackground(new Color(37,37,37));
		nametf.setBorder(BorderFactory.createEmptyBorder());
		nametf.setFont(new Font("serif",Font.PLAIN,25));
		
		//PASSWORD
		passlbl = new JLabel("Password");
		passlbl.setBounds(450,230,100,34);
		passlbl.setFont(new Font("serif",Font.PLAIN,25));
		
		passtf = new JTextField();
		passtf.setBounds(570,230,300,34);
		passtf.setForeground(new Color(211,211,211));
		passtf.setBackground(new Color(37,37,37));
		passtf.setBorder(BorderFactory.createEmptyBorder());
		passtf.setFont(new Font("serif",Font.PLAIN,25));
		
		
		//JButtons
        btn1 = new JButton("Exit");
        btn1.setBounds(275, 550, 215, 50);
	    btn1.setFont(new Font("serif",Font.PLAIN,25));
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#C00000"));
		btn1.addActionListener(this);

        btn2 = new JButton("Back");
        btn2.setBounds(525, 550, 215, 50);
        btn2.setFont(new Font("serif",Font.PLAIN,25));
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#2E75B6"));
		btn2.addActionListener(this);

        btn3 = new JButton("Login");
        btn3.setBounds(775, 550, 215, 50);
        btn3.setFont(new Font("serif",Font.PLAIN,25));
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#2E75B6"));
		btn3.addActionListener(this);
        
		
		//ADDING
		panel1.add(label1);
		panel1.add(namelbl);
		panel1.add(nametf);
		panel1.add(passlbl);
		panel1.add(passtf);
		panel1.add(btn1);
		panel1.add(btn2);
		panel1.add(btn3);

		this.add(panel1);
	}
	public void actionPerformed(ActionEvent ae)
	{
		
		String s1 = nametf.getText();
		String s2 = passtf.getText();
		if(ae.getSource()==btn2)
		{
			Login l1=new Login();
			this.setVisible(false);
			l1.setVisible(true);
		}
		
		else if(ae.getSource()==btn3)
		{
			if(s1.isEmpty()||s2.isEmpty())
			{
				JOptionPane.showMessageDialog(null,"Fill Up");
			}
			else
			{
				Admin ad2=new Admin();
				this.setVisible(false);
				ad2.setVisible(true);
			}
		}
		
		else if(ae.getSource()==btn1)
		{
			System.exit(0);
		}
		
	}
	
}