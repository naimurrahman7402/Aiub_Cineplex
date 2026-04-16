import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class MovieDashboard extends JFrame implements ActionListener
{
	ImageIcon Homeicon6, bg6;
	JLabel background6, pageName6;
	JTextField searchf;
	JButton searchlbl,moviebtn,seriaesbtn,raeqbtn,udashbackbtn,exit6,popbtn,s;
	JButton m1,m1lbl,m2,m2lbl,m3,m3lbl,m4,m4lbl,m5,m5lbl,m6,m6lbl,m7,m7lbl,m8,m8lbl;
	JPanel userdashpanel;
	
	public MovieDashboard()
	{
		this.setSize(1366,768);
		userdashpanel= new JPanel();
		userdashpanel.setLayout(null);
		//PROJECT NAME
		pageName6 = new JLabel("AIUB Cineplex");
		pageName6.setBounds(15,18,400,30);
		pageName6.setForeground(new Color(255,0,0));
		pageName6.setFont(new Font("Algerian",Font.PLAIN,35));
		
		//SEARCH BUTTON
		searchlbl = new JButton("Search");
		searchlbl.setBounds(350,18,80,34);
		searchlbl.setForeground(new Color(211,211,211));
		searchlbl.setFont(new Font("serif",Font.PLAIN,25));
		searchlbl.setBorder(BorderFactory.createEmptyBorder());
		searchlbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
		searchlbl.setContentAreaFilled(false);
		searchlbl.setFocusPainted(false);
		
		//SEARCH FIELD
		searchf = new JTextField();
		searchf.setBounds(430,18,300,34);
		searchf.setForeground(new Color(0,0,0));
		searchf.setBackground(new Color(211,211,211));
		searchf.setBorder(BorderFactory.createEmptyBorder());
		searchf.setFont(new Font("serif",Font.PLAIN,18));
		
		s = new JButton("0");
		s.setBounds(740,18,34,34);
		s.setForeground(new Color(0,0,0));
		s.setBackground(new Color(211,211,211));
		s.setCursor(new Cursor(Cursor.HAND_CURSOR));
		s.addActionListener(this);
		
		//MOVIE BUTTON
		moviebtn = new JButton("Movies");
		moviebtn.setBounds(850,18,75,34);
		moviebtn.setForeground(new Color(211,211,211));
		moviebtn.setFont(new Font("serif",Font.PLAIN,20));
		moviebtn.setBorder(BorderFactory.createEmptyBorder());
		moviebtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		moviebtn.setContentAreaFilled(false);
		moviebtn.setFocusPainted(false);
		moviebtn.addActionListener(this);
		
		
		//MOVIE 1
		m1 = new JButton();
        m1.setIcon(new ImageIcon("image/mo1.jpg"));
        m1.setBounds(265, 90, 170, 255);
        m1.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m1.addActionListener(this);
        m1lbl = new JButton("Oppenheimer");
        m1lbl.setBounds(245, 345, 200, 35);
        m1lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m1lbl.setForeground(new Color(211,211,211));
        m1lbl.setFocusPainted(false);
        m1lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m1lbl.setContentAreaFilled(false);
		m1lbl.setBorder(BorderFactory.createEmptyBorder());
		m1lbl.addActionListener(this);
		
		
		//MOVIE 2
		m2 = new JButton();
        m2.setIcon(new ImageIcon("image/mo2.jpg"));
        m2.setBounds(485, 90, 170, 255);
        m2.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m2.addActionListener(this);
        m2lbl = new JButton("Barbie");
        m2lbl.setBounds(465, 345, 200, 35);
        m2lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m2lbl.setForeground(new Color(211,211,211));
        m2lbl.setFocusPainted(false);
        m2lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m2lbl.setContentAreaFilled(false);
		m2lbl.setBorder(BorderFactory.createEmptyBorder());
		m2lbl.addActionListener(this);
		
		
		//MOVIE 3
		m3 = new JButton();
        m3.setIcon(new ImageIcon("image/mo3.jpg"));
        m3.setBounds(705,90, 170, 255);
        m3.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m3.addActionListener(this);
        m3lbl = new JButton("Suzumae");
        m3lbl.setBounds(685, 345, 200, 35);
        m3lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m3lbl.setForeground(new Color(211,211,211));
		m3lbl.setContentAreaFilled(false);
        m3lbl.setFocusPainted(false);
        m3lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m3lbl.setBorder(BorderFactory.createEmptyBorder());
		m3lbl.addActionListener(this);
		
		
		
		//MOVIE 4
		m4 = new JButton();
        m4.setIcon(new ImageIcon("image/mo4.jpg"));
        m4.setBounds(925, 90, 170, 255);
        m4.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m4.addActionListener(this);
        m4lbl = new JButton("Surongo");
        m4lbl.setBounds(905, 345, 200, 35);
        m4lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m4lbl.setForeground(new Color(211,211,211));
        m4lbl.setFocusPainted(false);
        m4lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m4lbl.setContentAreaFilled(false);
		m4lbl.setBorder(BorderFactory.createEmptyBorder());
		m4lbl.addActionListener(this);
		
		
		//MOVIE 5
		m5 = new JButton();
        m5.setIcon(new ImageIcon("image/mo5.jpg"));
        m5.setBounds(1145,90, 170, 255);
        m5.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m5.addActionListener(this);
		m5lbl = new JButton("Taeaenagae mutant ninja turtlaes: mutant mayhaem");
        m5lbl.setBounds(1125, 345, 200, 35);
        m5lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m5lbl.setForeground(new Color(211,211,211));
		m5lbl.setContentAreaFilled(false);
        m5lbl.setFocusPainted(false);
        m5lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m5lbl.setBorder(BorderFactory.createEmptyBorder());
		m5lbl.addActionListener(this);
		
		
		//MOVIE 6
		m6 = new JButton();
        m6.setIcon(new ImageIcon("image/mo6.jpg"));
        m6.setBounds(265, 400, 170, 255);
        m6.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m6.addActionListener(this);
        m6lbl = new JButton("Aynabaji");
        m6lbl.setBounds(245, 660, 200, 35);
        m6lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m6lbl.setForeground(new Color(211,211,211));
		m6lbl.setContentAreaFilled(false);
        m6lbl.setFocusPainted(false);
        m6lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m6lbl.setBorder(BorderFactory.createEmptyBorder());
		m6lbl.addActionListener(this);
		
		
		//MOVIE 7
		m7 = new JButton();
        m7.setIcon(new ImageIcon("image/mo7.jpg"));
        m7.setBounds(485, 400, 170, 255);
        m7.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m7.addActionListener(this);
        m7lbl = new JButton("Tenet");
        m7lbl.setBounds(465, 660, 200, 35);
        m7lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m7lbl.setForeground(new Color(211,211,211));
		m7lbl.setContentAreaFilled(false);
        m7lbl.setFocusPainted(false);
        m7lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m7lbl.setBorder(BorderFactory.createEmptyBorder());
		m7lbl.addActionListener(this);
		
		//MOVIE 8
		m8 = new JButton();
        m8.setIcon(new ImageIcon("image/mo8.jpg"));
        m8.setBounds(705, 400, 170, 255);
        m8.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m8.addActionListener(this);
        m8lbl = new JButton("Kisi Ka Bhai Kisi Ki Jaan");
        m8lbl.setBounds(685, 660, 200, 35);
        m8lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m8lbl.setForeground(new Color(211,211,211));
		m8lbl.setContentAreaFilled(false);
        m8lbl.setFocusPainted(false);
        m8lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m8lbl.setBorder(BorderFactory.createEmptyBorder());
		m8lbl.addActionListener(this);
		
		
		//BACK BUTTON
		udashbackbtn = new JButton("BACK");
		udashbackbtn.setBounds(03,700,100,30);
		udashbackbtn.setForeground(new Color(255,255,255));
		udashbackbtn.setBackground(new Color(0,0,0));
		udashbackbtn.setFocusPainted(false);
		udashbackbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		udashbackbtn.addActionListener(this);
		
		
		//EXIT BUTTON
		exit6 = new JButton("EXIT");
		exit6.setBounds(1250,700,100,30);
		exit6.setForeground(new Color(255,255,255));
		exit6.setBackground(new Color(0,0,0));
		exit6.setFocusPainted(false);
		exit6.setCursor(new Cursor(Cursor.HAND_CURSOR));
		exit6.addActionListener(this);
		
		
		//PANaeL
        userdashpanel.setBounds(25,70,1307,630);
        userdashpanel.setBackground(new Color(37,37,37,210));
		
		//ADDING
		userdashpanel.add(pageName6);
		userdashpanel.add(searchlbl);
		userdashpanel.add(searchf);
		userdashpanel.add(s);
		userdashpanel.add(moviebtn);
		userdashpanel.add(udashbackbtn);
		userdashpanel.add(exit6);
		userdashpanel.add(m1);
		userdashpanel.add(m1lbl);
		userdashpanel.add(m2);
		userdashpanel.add(m2lbl);
		userdashpanel.add(m3);
		userdashpanel.add(m3lbl);
		userdashpanel.add(m4);
		userdashpanel.add(m4lbl);
		userdashpanel.add(m5);
		userdashpanel.add(m5lbl);
		userdashpanel.add(m6);
		userdashpanel.add(m6lbl);
		userdashpanel.add(m7);
		userdashpanel.add(m7lbl);
		userdashpanel.add(m8);
		userdashpanel.add(m8lbl);
		this.add(userdashpanel);
	}
	public void actionPerformed(ActionEvent ae)
	{
		
		if(ae.getSource()==udashbackbtn)
		{
			Login l1=new Login();
			userdashpanel.setVisible(false);
			l1.setVisible(true);
		}
		
		else if(ae.getSource()==m1 || ae.getSource()==m1lbl)
		{
			M1click m1=new M1click();
			m1.setVisible(true);
			this.setVisible(false);
		}
		
		else if(ae.getSource()==m2 || ae.getSource()==m2lbl)
		{
			M2click m2=new M2click();
			m2.setVisible(true);
			this.setVisible(false);
		}
		
		else if(ae.getSource()==m3 || ae.getSource()==m3lbl)
		{
			M3click m3=new M3click();
			m3.setVisible(true);
			this.setVisible(false);
		}
		
		else if(ae.getSource()==m4 || ae.getSource()==m4lbl)
		{
			M4click m4=new M4click();
			m4.setVisible(true);
			this.setVisible(false);
		}
		
		else if(ae.getSource()==m5 || ae.getSource()==m5lbl)
		{
			M5click m5=new M5click();
			m5.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==m6 || ae.getSource()==m6lbl)
		{
			M6click m6=new M6click();
			m6.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==m7 || ae.getSource()==m7lbl)
		{
			M7click m7=new M7click();
			m7.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==m8 || ae.getSource()==m8lbl)
		{
			M8click m8=new M8click();
			m8.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==exit6)
		{
			System.exit(0);
		}
	}
}