import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Admin extends JFrame implements ActionListener
{
	JPanel panel1;
	JLabel lbl1;
	JButton btn2,btn3,btn4;
	
	public Admin()
	{
		this.setTitle("Admin");
		this.setSize(1366,768);
		panel1= new JPanel();
		panel1.setLayout(null);
		
		//TITTLE
		lbl1 = new JLabel();
        lbl1.setText("Admin ");
        lbl1.setBounds(450, 50, 500, 90);
		lbl1.setFont(new Font("Algerian",Font.BOLD,60));
		
		 // JButtons
        /*btn1 = new JButton("User Data");
        btn1.setBounds(380, 510, 207, 50);
		btn1.setFont(new Font("serif",Font.PLAIN,25));
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#2E75B6"));
        btn1.addActionListener(this);*/
		
        btn2 = new JButton("Back");
        btn2.setBounds(620, 581, 270, 50);
        btn2.setFont(new Font("serif",Font.PLAIN,25));
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#2E75B6"));
        btn2.addActionListener(this);
		
        btn3 = new JButton("Exit");
        btn3.setBounds(380, 581, 207, 50);
        btn3.setFont(new Font("serif",Font.PLAIN,25));
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#C00000"));
		btn3.addActionListener(this);
		
        btn4 = new JButton("Add");
        btn4.setBounds(500, 510, 270, 50);
        btn4.setFont(new Font("serif",Font.PLAIN,25));
        btn4.setForeground(Color.WHITE);
        btn4.setBackground(Color.decode("#2E75B6"));
        btn4.addActionListener(this);
		
		//ADDING
		panel1.add(lbl1);
		//panel1.add(btn1);
		panel1.add(btn2);
		panel1.add(btn3);
		panel1.add(btn4);
		this.add(panel1);
	}
	public void actionPerformed(ActionEvent ae)
	{
		
		if(ae.getSource()==btn4)
		{
			Registration r1=new Registration();
			this.setVisible(false);
			r1.setVisible(true);
		}
		else if(ae.getSource()==btn2)
		{
			AdminLogin ad1=new AdminLogin();
			this.setVisible(false);
			ad1.setVisible(true);
		}
		else if(ae.getSource()==btn3)
		{
			System.exit(0);
		}
		/*else if(ae.getSource()==btn1)
		{
			ReadTextFile r1=new ReadTextFile();
			
			
		}*/
		
	}
}