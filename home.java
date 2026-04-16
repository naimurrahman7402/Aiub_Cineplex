import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class home extends JFrame implements ActionListener
{
	
	JLabel label1;
	JPanel panel;
	JButton button1;
	Login l1;
	
	public home(Login l1)
	{
		super("Home Page");
        this.setSize(1300,800);
		
		this.l1 = l1;
		
		panel=new JPanel();
		panel.setLayout(null);
		
		
		label1 = new JLabel();
		label1.setBounds(100,200,100,50);
		panel.add(label1);
		
		button1 = new JButton("Back");
		button1.setBounds(1100,650,80,30);
		button1.addActionListener(this);
		panel.add(button1);
		
		this.add(panel);
	}
	
	  public void actionPerformed(ActionEvent ae)
	  {
		  
		  String command = ae.getActionCommand();
		  
		  if(button1.getText().equals(command))
		  {
			  Login l1=new Login();
		      l1.setVisible(true);
			  this.setVisible(false);
		  }
	  }
	
}