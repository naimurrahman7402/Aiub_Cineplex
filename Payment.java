

import javax.swing.*;
import java.awt.*;
import java.awt.Font;
import java.awt.event.*;
import java.awt.Color;
import java.awt.Cursor;
import static javax.swing.JOptionPane.showMessageDialog;

public class Payment {
    JFrame frame;
    JPanel p1,p2;
    JLabel l1, l2, l3, l4, l5, l6,l7,l8,l9,l10,l11,l12,l13,l14;
    JButton exitbtn, minibtn, b4,backbtn;
    JTextField cardnum, nameoncard, exdate, cvv, tf5;
   

    Payment() {

        frame = new JFrame();
        frame.setUndecorated(true);

 

        p1 = new JPanel();
        p1.setBounds(0, 0, 300, 768);
        p1.setBackground(new Color(238, 75, 43));    
		p2 = new JPanel();
        p2.setBounds(300, 0, 350, 768);
        p2.setBackground(new Color(65, 105, 225));

     
        exitbtn = new JButton("X");
        exitbtn.setBounds(1320, 4, 30, 40);
        exitbtn.setFont(new Font("Segoe UI", Font.BOLD, 25));
        exitbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exitbtn.setFocusPainted(false);
        exitbtn.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        exitbtn.setContentAreaFilled(false);

        minibtn = new JButton("-");
        minibtn.setBounds(1290, 4, 25, 30);
        
        minibtn.setFont(new Font("Segoe UI", Font.BOLD, 40));
        minibtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        minibtn.setFocusPainted(false);
        minibtn.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        minibtn.setContentAreaFilled(false);

        

        b4 = new JButton("Confirm");
        b4.setBounds(1050, 550, 150, 40);
        b4.setFont(new Font("Segoe UI", Font.BOLD, 25));
        b4.setBackground(Color.orange);
        b4.setForeground(Color.black);
        b4.setFocusPainted(false);
        b4.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		backbtn=new JButton("Back");
  backbtn.setBounds(800,550,150,40);
         backbtn.setFont(new Font("Segoe UI", Font.BOLD, 25));
		 backbtn.setBackground(Color.orange);
        backbtn.setForeground(Color.black);
		  backbtn.setFocusPainted(false);
		   backbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		   
		     
  
        l2 = new JLabel("Card number");
        l2.setBounds(800, 260, 150, 40);
        l2.setFont(new Font("Serif", Font.PLAIN, 20));
		
		l13 = new JLabel();
        l13.setIcon(new ImageIcon("image/cine.jpg"));
        Dimension size = new Dimension(612,408);
        l13.setBounds(20, 290, 612, 408);
frame.add(l13);

l14 = new JLabel();
        l14.setIcon(new ImageIcon("image/card.png"));
        Dimension size1 = new Dimension(250,40);
        l14.setBounds(835, 170, 250,40);
frame.add(l14);

        l3 = new JLabel("First Name");
        l3.setBounds(800, 340, 100, 40);
        l3.setFont(new Font("Serif", Font.PLAIN, 20));
		
		l8=new JLabel("Last Name");
		l8.setBounds(1050,340, 100, 40);
		l8.setFont(new Font("Serif", Font.PLAIN, 20));

        l4 = new JLabel("Expiration date");
        l4.setBounds(800, 420, 150, 40);
        l4.setFont(new Font("Serif", Font.PLAIN, 20));

        l5 = new JLabel("CVV");
        l5.setBounds(1050, 420, 100, 40);
        l5.setFont(new Font("Serif", Font.PLAIN, 20));

    

        l7 = new JLabel("Payment Gateway ");
        l7.setBounds(800, 120, 400, 50);
        l7.setFont(new Font("Serif", Font.BOLD, 42));
		
		  l9 = new JLabel("Watch  ");
        l9.setBounds(10, 20, 200, 200);
        l9.setFont(new Font("Times New Roman", Font.BOLD, 42)); 

		l10 = new JLabel("MOVIE, ");
        l10.setBounds(150, 10, 300, 200);
        l10.setFont(new Font("Times New Roman", Font.PLAIN, 62)); 

		l11 = new JLabel("Keep ");
        l11.setBounds(20, 75, 300, 200);
        l11.setFont(new Font("Serif", Font.PLAIN, 62));
		
		  l12 = new JLabel("HAPPY!");
        l12.setBounds(150, 75, 400,300);
        l12.setFont(new Font("Times New Roman", Font.PLAIN, 92));

        cardnum = new JTextField();
        cardnum.setBounds(800, 300, 400, 40);
        cardnum.setFont(new Font("Serif", Font.PLAIN, 18));

        nameoncard = new JTextField();
        nameoncard.setBounds(800, 380, 150, 40);
        nameoncard.setFont(new Font("Serif", Font.PLAIN, 18));

        exdate = new JTextField();
        exdate.setBounds(800, 460, 150, 40);
        exdate.setFont(new Font("Serif", Font.PLAIN, 18));

        cvv = new JTextField();
        cvv.setBounds(1050, 460, 100, 40);
        cvv.setFont(new Font("Serif", Font.PLAIN, 18));
		
		tf5= new JTextField();
		tf5.setBounds(1050,380, 150, 40);
		  tf5.setFont(new Font("Serif", Font.PLAIN, 18));

        // addding lebel
        frame.add(l2);
        frame.add(l3);
        frame.add(l4);
        frame.add(l5);
        frame.add(l7);
        frame.add(l8);
        frame.add(l9);
        frame.add(l10);
        frame.add(l11);
        frame.add(l12);

        // adding button
        frame.add(exitbtn);
        frame.add(minibtn);
        frame.add(b4);
        frame.add(backbtn);

        // adding text field
        frame.add(cardnum);
        frame.add(nameoncard);
        frame.add(exdate);
        frame.add(cvv);
        frame.add(tf5);

        // add
       
        frame.add(p1);
        frame.add(p2);

        frame.setSize(1366, 768);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Action
		
		
		 backbtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                Color c = backbtn.getBackground(); // When the mouse moves over a label, the background color changed.
                backbtn.setBackground(new Color(238, 75, 43));
                backbtn.setForeground(c);
            }
            public void mouseExited(MouseEvent evt) {
                Color c = backbtn.getBackground();
                backbtn.setBackground(backbtn.getForeground());
                backbtn.setForeground(Color.black);
            }    
        });

        b4.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                Color c = b4.getBackground(); // When the mouse moves over a label, the background color changed.
                b4.setBackground(new Color(7, 154, 69));
                b4.setForeground(c);
            }
            public void mouseExited(MouseEvent evt) {
                Color c = b4.getBackground();
                b4.setBackground(b4.getForeground());
                b4.setForeground(Color.black);
            }    
        });
		
        exitbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == exitbtn) {
                    frame.setVisible(false);
                }
            }
        });

        minibtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == minibtn) {
                    frame.setState(Frame.ICONIFIED);
                }

            }
        });

        
backbtn.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        
        // Close the payment window
        frame.dispose(); 
        
        
         new Amount();
    }
});

           
     
		  b4.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {

                // Check if all fields are filled up
                if (cardnum.getText().isEmpty() || nameoncard.getText().isEmpty() || exdate.getText().isEmpty() || cvv.getText().isEmpty() ) {
                    JOptionPane.showMessageDialog(null, "Please fill up all fields.");
                    return;
                }

                // Check if card number is 16-digit
                String l2 = cardnum.getText().replaceAll("\\s+","");
                if (!l2.matches("\\d{16}")) {
                    JOptionPane.showMessageDialog(null, "Please enter a 16-digit card number.");
                    return;
                }

                // Check if CVV is 3-digit
                String l5 = cvv.getText();
                if (!l5.matches("\\d{3}")) {
                    JOptionPane.showMessageDialog(null, "Please enter a 3-digit CVV.");
                    return;
                }
				
				String l4=exdate.getText();
				if(!l4.matches("\\d{4}")){
					JOptionPane.showMessageDialog(null, "Please enter a 4-digit Expier date.");
                    return;
				}

                JOptionPane.showMessageDialog(null, "Your Payment Has Completed! Please cheak your phone for a conformation massege.");

              
                frame.setVisible(true); 
              
            }
        });

    }

}
