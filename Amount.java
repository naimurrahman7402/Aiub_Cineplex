import java.lang.*;
import javax.swing. * ;
import java.awt. * ;
import java.awt.Font;
import java.awt.event. * ;
import java.awt.Color;
import java.awt.Cursor;
import static javax.swing.JOptionPane.showMessageDialog;

public class Amount {
    JFrame frame;
    JPanel p1,
    p2;
    JLabel hms,
    wm,
    method,
    payment,
    just,
    just1,
    just2,
    just3,
    seat,
    fare,
    totalLabel;
    JButton exitbtn,
    minibtn,
    backbtn,
    proceedbtn,
    b4,
    ok;
    JTextField sn;

    JComboBox movie;
    boolean isMovieSelected = false;

    private JRadioButton radioButton1 = new JRadioButton("Card");
    private JRadioButton radioButton2 = new JRadioButton("bkash");
    private JRadioButton radioButton3 = new JRadioButton("Rocket");
    private JRadioButton radioButton4 = new JRadioButton("upai");

    private ButtonGroup buttonGroup = new ButtonGroup();

    public Amount() {
        frame = new JFrame();
        frame.setUndecorated(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(1366, 768);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        p1 = new JPanel();
        p1.setBounds(0, 0, 300, 768);
        p1.setBackground(new Color(238, 75, 43));
        p2 = new JPanel();
        p2.setBounds(300, 0, 350, 768);
        p2.setBackground(new Color(65, 105, 225));

        just = new JLabel("Time For");
        just.setBounds(50, 100, 300, 200);
        just.setFont(new Font("Times New Roman", Font.BOLD, 56));
        frame.add(just);

        just1 = new JLabel("selecting");
        just1.setBounds(55, 160, 200, 200);
        just1.setFont(new Font("Times New Roman", Font.BOLD, 46));
        frame.add(just1);

        just2 = new JLabel("Tickets ");
        just2.setBounds(50, 220, 200, 200);
        just2.setFont(new Font("Times New Roman", Font.BOLD, 56));
        frame.add(just2);

        just3 = new JLabel("  For YOU!");
        just3.setBounds(50, 270, 400, 200);
        just3.setFont(new Font("Times New Roman", Font.BOLD, 66));
        frame.add(just3);

        hms = new JLabel("Select Movie");
        hms.setBounds(310, 50, 150, 90);
        hms.setFont(new Font("Times New Roman", Font.BOLD, 23));
        frame.add(hms);

        method = new JLabel("Select one to Payment :");
        method.setBounds(310, 470, 250, 100);
        method.setFont(new Font("Times New Roman", Font.BOLD, 23));
        frame.add(method);
        totalLabel = new JLabel("Total Amount: ");
        totalLabel.setBounds(660, 150, 300, 100);
        totalLabel.setFont(new Font("Times New Roman", Font.BOLD, 23));
        frame.add(totalLabel);

        seat = new JLabel();
        seat.setIcon(new ImageIcon("image/seat.jpg"));
        Dimension size = new Dimension(650, 385);
        seat.setBounds(660, 230, 650, 385);
        frame.add(seat);

        wm = new JLabel("Seat count : ____________");
        wm.setBounds(660, 50, 300, 100);
        wm.setFont(new Font("Times New Roman", Font.BOLD, 23));
        frame.add(wm);

        sn = new JTextField();
        sn.setBounds(800, 45, 290, 90);
        sn.setFont(new Font("Times New Roman", Font.BOLD, 23));
        sn.setForeground(Color.black);
        sn.setCursor(new Cursor(Cursor.TEXT_CURSOR));
        sn.setCaretColor(Color.black);
        sn.setBorder(null);
        sn.setOpaque(false);
        frame.add(sn);

        b4 = new JButton("Go to Pay");
        b4.setBounds(1050, 650, 150, 40);
        b4.setFont(new Font("Times New Roman", Font.PLAIN, 25));
        b4.setBackground(Color.pink);
        b4.setForeground(Color.black);
        b4.setFocusPainted(false);
        b4.setCursor(new Cursor(Cursor.HAND_CURSOR));
        frame.add(b4);

        backbtn = new JButton("Back");
        backbtn.setBounds(800, 650, 150, 40);
        backbtn.setFont(new Font("Times New Roman", Font.PLAIN, 25));
        backbtn.setBackground(Color.pink);
        backbtn.setForeground(Color.red);
        backbtn.setFocusPainted(false);
        backbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        frame.add(backbtn);

        ok = new JButton("ok");
        ok.setBounds(1100, 65, 50, 40);
        ok.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        ok.setBackground(Color.pink);
        ok.setCursor(new Cursor(Cursor.HAND_CURSOR));
        ok.setFocusPainted(false);
        frame.add(ok);

        String[]option = {
            "Choose Movie",
            "oppenheimer   1000 BDT",
            "Suzume   750 BDT",
            "Barbie   1000 BDT",
            "Surongo   500 BDT",
            "Ayanbaji   400 BDT"
        };
        movie = new JComboBox(option);
        movie.setBounds(370, 110, 240, 40);
        movie.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        movie.setSelectedIndex(0);
        movie.setBackground(Color.white);
        movie.setForeground(Color.black);
        frame.add(movie);

        //radio button set
        radioButton1.setBounds(360, 550, 100, 30);
        radioButton1.setFont(new Font("Times New Roman", Font.BOLD, 16));
        radioButton1.setBackground(Color.orange);
        radioButton1.setForeground(Color.black);
        radioButton2.setBounds(360, 600, 100, 30);
        radioButton2.setFont(new Font("Times New Roman", Font.BOLD, 16));
        radioButton2.setBackground(Color.orange);
        radioButton2.setForeground(Color.black);
        radioButton3.setBounds(360, 650, 100, 30);
        radioButton3.setFont(new Font("Times New Roman", Font.BOLD, 16));
        radioButton3.setBackground(Color.orange);
        radioButton3.setForeground(Color.black);
        radioButton4.setBounds(360, 700, 100, 30);
        radioButton4.setFont(new Font("Times New Roman", Font.BOLD, 16));
        radioButton4.setBackground(Color.orange);
        radioButton4.setForeground(Color.black);

        buttonGroup.add(radioButton1);
        buttonGroup.add(radioButton2);
        buttonGroup.add(radioButton3);
        buttonGroup.add(radioButton4);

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
        //button
        frame.add(radioButton1);
        frame.add(radioButton2);
        frame.add(radioButton3);
        frame.add(radioButton4);
        frame.add(exitbtn);
        frame.add(minibtn);
        //panel
        frame.add(p1);
        frame.add(p2);
        //label


        radioButton2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Payment option unavailable. Select another one.");
            }
        });

        radioButton3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Payment option unavailable. Select another one.");
            }
        });

        radioButton4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Payment option unavailable. Select another one.");
            }
        });
        //actionPerformed

        backbtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                Color c = backbtn.getBackground(); // When the mouse moves over a label, the background color changed.
                backbtn.setBackground(new Color(238, 75, 43));
                backbtn.setForeground(c);
            }
            public void mouseExited(MouseEvent evt) {
                Color c = backbtn.getBackground();
                backbtn.setBackground(backbtn.getForeground());
                backbtn.setForeground(Color.red);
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

        ok.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedMovie = (String)movie.getSelectedItem();
                int seatCount = Integer.parseInt(sn.getText());

                int totalAmount = calculateTotal(selectedMovie, seatCount);

                totalLabel.setText("Total Amount: " + totalAmount + " BDT");
            }
        });

        backbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // Close the payment window
                MovieDashboard m1=new MovieDashboard();
				frame.setVisible(false);
				m1.setVisible(true);

                // new movie();
            }
        });
        movie.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedMovie = (String)movie.getSelectedItem();
                if (selectedMovie.equals("Choose Movie")) {
                    isMovieSelected = false;
                    b4.setEnabled(false); // Disable the "Go to Pay" button
                } else {
                    isMovieSelected = true;
                    b4.setEnabled(true); // Enable the "Go to Pay" button
                }
            }
        });

        b4.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                if (sn.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please select at least one seat.");
                }
                if (!radioButton1.isSelected() && !radioButton2.isSelected() &&
                    !radioButton3.isSelected() && !radioButton4.isSelected()) {
                    JOptionPane.showMessageDialog(null, "Please select a payment method.");
                }
                if (!isMovieSelected) {
                    JOptionPane.showMessageDialog(null, "Please select a movie.");
                    return;
                }

                int selectedSeats = Integer.parseInt(sn.getText());

                if (selectedSeats > 4) {
                    JOptionPane.showMessageDialog(null, "You can't buy more than 4 tickets.");
                } else {
                    frame.setVisible(false);
                    new Payment();
                }

            }
        });

        frame.setVisible(true);

    }
    private int calculateTotal(String selectedMovie, int seatCount) {

        int moviePrice = 0;

        switch (selectedMovie) {
        case "oppenheimer   1000 BDT":
            moviePrice = 1000;
            break;
        case "Suzume   750 BDT":
            moviePrice = 750;
            break;
        case "Barbie   1000 BDT":
            moviePrice = 1000;
            break;
        case "Surongo   500 BDT":
            moviePrice = 500;
            break;
        case "Ayanbaji   400 BDT":
            moviePrice = 400;
            break;
        }

        return moviePrice * seatCount;
    }

	public void setVisible(boolean visible) 
	{
        frame.setVisible(visible);
    }
}