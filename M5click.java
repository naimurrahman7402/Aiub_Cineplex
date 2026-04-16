
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class M5click extends JFrame implements ActionListener
{
	JPanel panel1,m1panel,m1panel3;;
	ImageIcon Homeiconm1, bgm1;
	JLabel backgroundm1, pageNamem1,movielbl,imdblbl,releaselbl,genrelbl,moviename,imdb, release,genre,ticket,ticketlbl;
	JTextField m1searchf;
	JButton m1searchlbl,m1moviebtn,m1seriesbtn,m1reqbtn,search,m1backbtn,exitm1,m1,m1lbl,m2,m2lbl,m1popbtn,addlistbtn;
	
	
	public M5click()
	{
		this.setSize(1366,768);
		panel1= new JPanel();
		panel1.setLayout(null);
		//PROJECT NAME
		pageNamem1 = new JLabel("AIUB Cineplex");
		pageNamem1.setBounds(15,18,400,30);
		pageNamem1.setForeground(new Color(255,0,0));
		pageNamem1.setFont(new Font("Algerian",Font.PLAIN,35));
		
		//SEARCH BUTTON
		m1searchlbl = new JButton("Search");
		m1searchlbl.setBounds(340,18,80,34);
		m1searchlbl.setForeground(new Color(211,211,211));
		m1searchlbl.setFont(new Font("serif",Font.PLAIN,25));
		m1searchlbl.setBorder(BorderFactory.createEmptyBorder());
		m1searchlbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m1searchlbl.setContentAreaFilled(false);
		m1searchlbl.setFocusPainted(false);
		
		//SEARCH FIELD
		m1searchf = new JTextField();
		m1searchf.setBounds(430,18,300,34);
		m1searchf.setForeground(new Color(255,255,255));
		m1searchf.setBackground(new Color(211,211,211));
		m1searchf.setBorder(BorderFactory.createEmptyBorder());
		m1searchf.setFont(new Font("serif",Font.PLAIN,18));
		
		search = new JButton("0");
		search.setBounds(740,18,34,34);
		search.setForeground(new Color(0,0,0));
		search.setBackground(new Color(211,211,211));
		search.setCursor(new Cursor(Cursor.HAND_CURSOR));
		//search.addActionListener(this);
		
		//MOVIE BUTTON
		m1moviebtn = new JButton("Movies");
		m1moviebtn.setBounds(850,18,75,34);
		m1moviebtn.setForeground(new Color(211,211,211));
		m1moviebtn.setFont(new Font("serif",Font.PLAIN,20));
		m1moviebtn.setBorder(BorderFactory.createEmptyBorder());
		m1moviebtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m1moviebtn.setContentAreaFilled(false);
		m1moviebtn.setFocusPainted(false);
		//m1moviebtn.addActionListener(this);
		
		//MOVIE 1
		
		m1 = new JButton();
        m1.setIcon(new ImageIcon("image/mo5.jpg"));
        m1.setBounds(350, 150, 230, 355);
        m1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m1lbl = new JButton("Teenage Mutant Ninja Turtles: Mutant Mayhem");
        m1lbl.setBounds(370, 520, 200, 35);
        m1lbl.setFont(new Font("serif", Font.PLAIN, 23));
		m1lbl.setForeground(new Color(211,211,211));
        m1lbl.setFocusPainted(false);
        m1lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        m1lbl.setContentAreaFilled(false);
		m1lbl.setBorder(BorderFactory.createEmptyBorder());
		
		movielbl = new JLabel("Name");
		movielbl.setBounds(650,180,80,34);
		movielbl.setForeground(new Color(211,211,211));
		movielbl.setFont(new Font("serif",Font.PLAIN,25));
		
		moviename = new JLabel("Teenage Mutant Ninja Turtles: Mutant Mayhem");
		moviename.setBounds(770,180,300,34);
		moviename.setForeground(new Color(211,211,211));
		moviename.setBackground(new Color(37,37,37));
		moviename.setBorder(BorderFactory.createEmptyBorder());
		moviename.setFont(new Font("serif",Font.PLAIN,25));
		
		
		imdblbl = new JLabel("Ratings");
		imdblbl.setBounds(650,230,100,34);
		imdblbl.setForeground(new Color(211,211,211));
		imdblbl.setFont(new Font("serif",Font.PLAIN,25));
		
		imdb = new JLabel("7.5 star");
		imdb.setBounds(770,230,300,34);
		imdb.setForeground(new Color(211,211,211));
		imdb.setBackground(new Color(37,37,37));
		imdb.setBorder(BorderFactory.createEmptyBorder());
		imdb.setFont(new Font("serif",Font.PLAIN,23));
		
		releaselbl = new JLabel("Year");
		releaselbl.setBounds(650,280,100,34);
		releaselbl.setForeground(new Color(211,211,211));
		releaselbl.setFont(new Font("serif",Font.PLAIN,25));
		
		release = new JLabel("2023");
		release.setBounds(770,280,300,34);
		release.setForeground(new Color(211,211,211));
		release.setBackground(new Color(37,37,37));
		release.setBorder(BorderFactory.createEmptyBorder());
		release.setFont(new Font("serif",Font.PLAIN,23));
		
		genrelbl = new JLabel("Genre");
		genrelbl.setBounds(650,330,100,34);
		genrelbl.setForeground(new Color(211,211,211));
		genrelbl.setFont(new Font("serif",Font.PLAIN,25));
		
		genre = new JLabel("Comedy/Sci-fi");
		genre.setBounds(770,330,300,34);
		genre.setForeground(new Color(211,211,211));
		genre.setBackground(new Color(37,37,37));
		genre.setBorder(BorderFactory.createEmptyBorder());
		genre.setFont(new Font("serif",Font.PLAIN,23));
		
		ticketlbl=new JLabel("Available Ticket");
		ticketlbl.setBounds(650,380,100,34);
		ticketlbl.setForeground(new Color(211,211,211));
		ticketlbl.setFont(new Font("serif",Font.PLAIN,25));
		
		ticket=new JLabel("00");
		ticket.setBounds(770,380,300,34);
		ticket.setForeground(new Color(211,211,211));
		ticket.setBackground(new Color(37,37,37));
		ticket.setBorder(BorderFactory.createEmptyBorder());
		ticket.setFont(new Font("serif",Font.PLAIN,23));
		
		//BUY BUTTON
		addlistbtn = new JButton("Buy ticket");
		addlistbtn.setBounds(770,450,200,40);
		addlistbtn.setForeground(new Color(255,255,255));
		addlistbtn.setBackground(new Color(255,0,0));
		addlistbtn.setFont(new Font("serif",Font.PLAIN,23));
		addlistbtn.setFocusPainted(false);
		addlistbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		addlistbtn.addActionListener(this);
		
		// BACK BUTTON
		m1backbtn = new JButton("BACK");
		m1backbtn.setBounds(03,700,100,30);
		m1backbtn.setForeground(new Color(255,255,255));
		m1backbtn.setBackground(new Color(0,0,0));
		m1backbtn.setFocusPainted(false);
		m1backbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		m1backbtn.addActionListener(this);
		
		//EXIT BUTTON
		exitm1 = new JButton("EXIT");
		exitm1.setBounds(1250,700,100,30);
		exitm1.setForeground(new Color(255,255,255));
		exitm1.setBackground(new Color(0,0,0));
		exitm1.setFocusPainted(false);
		exitm1.setCursor(new Cursor(Cursor.HAND_CURSOR));
		exitm1.addActionListener(this);
		
		//panel2
		m1panel = new JPanel();
        m1panel.setBounds(145,80,1060,620);
        m1panel.setBackground(new Color(37,37,37,210));
		
		//panel3
		m1panel3 = new JPanel();
        m1panel3.setBounds(0,0,1366,70);
        m1panel3.setBackground(new Color(37,37,37,210));
		
		//BACKGROUND IMAGE
		ImageIcon bgm1 = new ImageIcon("image/bgm5.jpg");
		backgroundm1 = new JLabel("",bgm1,JLabel.CENTER);
		//backgroundm1.setIcon(bgm1);
		backgroundm1.setBounds(0,0,1366,768);
		
		//ADDING
		panel1.add(pageNamem1);
		panel1.add(m1searchlbl);
		panel1.add(m1searchf);
		panel1.add(search);
		panel1.add(m1moviebtn);
		panel1.add(m1);
		panel1.add(m1lbl);
		panel1.add(movielbl);
		panel1.add(moviename);
		panel1.add(imdblbl);
		panel1.add(imdb);
		panel1.add(releaselbl);
		panel1.add(release);
		panel1.add(genrelbl);
		panel1.add(genre);
		panel1.add(ticketlbl);
		panel1.add(ticket);
		panel1.add(addlistbtn);
		panel1.add(m1backbtn);
		panel1.add(exitm1);
		panel1.add(m1panel);
		panel1.add(m1panel3);
		panel1.add(backgroundm1);
		this.add(panel1);
	}
	public void actionPerformed(ActionEvent ae)
	{
		
		if(ae.getSource()==m1backbtn)
		{
			MovieDashboard m1=new MovieDashboard();
			this.setVisible(false);
			m1.setVisible(true);
			
		}
		else if(ae.getSource()==exitm1)
		{
			System.exit(0);
		}
		else if(ae.getSource()==addlistbtn)
		{
			JOptionPane.showMessageDialog(null,"HOUSEFULL");
		}
	}
}