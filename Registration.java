import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Registration extends JFrame implements ActionListener
{
	
	JPanel panel;
	JLabel registerUsernameLabel, registerPasswordLabel, confirmPasswordLabel, emailLabel,imgLabel;
	JTextField registerUsernameTextField, emailTextField;
	JPasswordField registerPasswordField, confirmPasswordField;
	JButton bt1,bt2;
	Color mycolor;
	ImageIcon img;
	
	public Registration()
    {
		super("Registration");
		this.setSize(1300,763);
		
		mycolor=new Color(0,0,0);
		
		
		panel=new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);
		
		
		registerUsernameLabel=new JLabel("Name");
		registerUsernameLabel.setBounds(500, 230, 100,50);
		panel.add(registerUsernameLabel);
		
		registerUsernameTextField = new JTextField();
		registerUsernameTextField.setBounds(620, 240, 100,30);
		panel.add(registerUsernameTextField);
		
		registerPasswordLabel=new JLabel("Password");
		registerPasswordLabel.setBounds(500, 280, 100,50);
		panel.add(registerPasswordLabel);
		
		registerPasswordField=new JPasswordField();
		registerPasswordField.setBounds(620, 290, 100,30);
		panel.add(registerPasswordField);
		
		confirmPasswordLabel = new JLabel("Confirm Password");
        confirmPasswordLabel.setBounds(500, 330, 120, 50);
        panel.add(confirmPasswordLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(620, 340, 100, 30);
        panel.add(confirmPasswordField);
		
		emailLabel = new JLabel("Email");
        emailLabel.setBounds(500, 380, 100, 50);
        panel.add(emailLabel);

        emailTextField = new JTextField();
        emailTextField.setBounds(620, 390, 100, 30);
        panel.add(emailTextField);
		
		bt1=new JButton("Sign Up");
		bt1.setBounds(500,450,80,30);
		bt1.addActionListener(this);
		panel.add(bt1);
		
		bt2=new JButton("Back");
		bt2.setBounds(640,450,80,30);
		bt2.addActionListener(this);
		panel.add(bt2);
		
	
		img = new ImageIcon("image/r2.jpg");
		imgLabel = new JLabel(img);
		imgLabel.setBounds(0,0,1300,806);
		panel.add(imgLabel);
		
		
		
		this.add(panel);
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		
		String command=ae.getActionCommand();
		
		String s1 = registerUsernameTextField.getText();
		String s2 = registerPasswordField.getText();
		String s3 = confirmPasswordField.getText();
		String s4 = emailTextField.getText();
		
		if(bt1.getText().equals(command))
		{
			if(s1.isEmpty()||s2.isEmpty()||s3.isEmpty()||s4.isEmpty())
			{
				JOptionPane.showMessageDialog(null,"Fill up All");
			}
			
			else
			{
				Account a1=new Account(s1,s2,s3,s4);
				a1.addaccount();
				JOptionPane.showMessageDialog(null,"Added");
				
				registerUsernameTextField.setText("");
				registerPasswordField.setText("");
				confirmPasswordField.setText("");
				emailTextField.setText("");
				
				Login l1= new Login();
  				l1.setVisible(true);
				this.setVisible(false);
			}
			
		}
		
		else if(bt2.getText().equals(command))
		{
			Login l1 = new Login();
  			l1.setVisible(true);
			this.setVisible(false);
		}
	}
	
}