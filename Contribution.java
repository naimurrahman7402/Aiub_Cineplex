import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Contribution extends JFrame implements ActionListener
{
	JPanel panel1,panel2;
	ImageIcon Homeiconm1, bgm1;
	JLabel background,con;
	JButton backbtn;
	public Contribution()
	{
		this.setTitle("Contribution Page");
		this.setSize(1366,768);
		panel1= new JPanel();
		panel1.setLayout(null);
		panel1.setBackground(Color.BLACK);
		con = new JLabel();
		con.setIcon(new ImageIcon("image/conimage.png"));
        con.setBounds(380, 60, 603, 631);
		con.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		
		// BACK BUTTON
		backbtn = new JButton("BACK");
		backbtn.setBounds(03,700,100,30);
		backbtn.setForeground(new Color(255,255,255));
		backbtn.setBackground(new Color(0,0,0));
		backbtn.setFocusPainted(false);
		backbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		backbtn.addActionListener(this);
		
		
		
		
		//ADDING
		panel1.add(backbtn);
		panel1.add(con);
		
		
		this.add(panel1);
	}
	public void actionPerformed(ActionEvent ae)
	{
		
		if(ae.getSource()==backbtn)
		{
			Login l1=new Login();
			this.setVisible(false);
			l1.setVisible(true);
		}
	}
	
}