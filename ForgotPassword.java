import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ForgotPassword extends JFrame implements ActionListener {
    JTextField recoveryEmailTextField;
    JButton recoverButton, backbtn;
    JPanel panel;

    public ForgotPassword() {
        super("ForgotPassword");
        this.setSize(1300, 800);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(238, 75, 43));

        JLabel recoveryEmailLabel = new JLabel("Recovery Email:");
        recoveryEmailLabel.setBounds(20, 5, 100, 25);
        recoveryEmailLabel.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        recoveryEmailLabel.setForeground(Color.black);
        panel.add(recoveryEmailLabel);

        recoveryEmailTextField = new JTextField();
        recoveryEmailTextField.setBounds(120, 5, 260, 25);
        recoveryEmailTextField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        recoveryEmailTextField.setForeground(Color.black);
        recoveryEmailTextField.setCursor(new Cursor(Cursor.TEXT_CURSOR));
        recoveryEmailTextField.setCaretColor(Color.black);
        recoveryEmailTextField.setOpaque(false);
        panel.add(recoveryEmailTextField);

        recoverButton = new JButton("Recover");
        recoverButton.setBounds(120, 35, 100, 25);
        recoverButton.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        recoverButton.setBackground(Color.orange);
        recoverButton.setForeground(Color.black);
        recoverButton.addActionListener(this);
        panel.add(recoverButton);

        backbtn = new JButton("Back");
        backbtn.setBounds(800, 650, 150, 40);
        backbtn.setFont(new Font("Times New Roman", Font.PLAIN, 25));
        backbtn.setBackground(Color.pink);
        backbtn.setForeground(Color.red);
        backbtn.setFocusPainted(false);
        backbtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) 
			{
                Login l1 = new Login();
                setVisible(false);
                l1.setVisible(true);
            }
        });
        panel.add(backbtn);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();

        if ("Recover".equals(command)) {
            if (recoveryEmailTextField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please type your recovery Email.");
            } else {
                JOptionPane.showMessageDialog(null, "Check your email inbox for an email with a verify link to recover password.");
            }
        }
    }

    
}