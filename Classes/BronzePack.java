package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BronzePack extends JFrame {
    private JLabel l1, l2, l3, l4;
    private JTextField t1;
    private JButton b1, b2, b4, b5, b6;
    private JPanel p1;

    public BronzePack() {
        super("Bronze Pack");
        this.setSize(1200, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        p1 = new JPanel();
        p1.setBackground(new java.awt.Color(205, 127, 50));
        p1.setLayout(null);
        this.add(p1);

        l1 = new JLabel("Bronze Membership");
        l1.setFont(new Font("Uber Move", Font.BOLD, 45));
        l1.setForeground(new java.awt.Color(46, 139, 87));
        l1.setBounds(250, 50, 500, 70);
        p1.add(l1);

        l2 = new JLabel("Two Free parking and extra 50 points only for 1000৳ per month");
        l2.setFont(new Font("Uber Move", Font.ITALIC, 30));
        l2.setForeground(new java.awt.Color(255, 255, 0));
        l2.setBounds(50, 150, 1000, 50);
        p1.add(l2);

        l3 = new JLabel("Enter your Bkash number to buy Bronze Membership");
        l3.setFont(new Font("Uber Move", Font.BOLD, 30));
        l3.setForeground(new java.awt.Color(66, 158, 157));
        l3.setBounds(75, 250, 800, 50);
        p1.add(l3);

        t1 = new JTextField();
        t1.setBounds(200, 300, 500, 50);
        p1.add(t1);

        b1 = new JButton("Cancel");
        b1.setFont(new Font("Uber Move", Font.BOLD, 16));
        b1.setForeground(Color.white);
        b1.setBackground(new java.awt.Color(255, 0, 0));
        b1.setBounds(250, 400, 200, 30);
        p1.add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                Packages s1 = new Packages();
                dispose();
                s1.setVisible(true);
            }
        });

        b2 = new JButton("Confirm");
        b2.setFont(new Font("Uber Move", Font.BOLD, 16));
        b2.setForeground(Color.white);
        b2.setBackground(new java.awt.Color(0, 255, 51));
        b2.setBounds(500, 400, 200, 30);
        p1.add(b2);
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                JOptionPane.showMessageDialog(null, "You are a Bronze member ");
            }
        });

        l4 = new JLabel();
        l4.setFont(new Font("Uber Move", Font.BOLD, 30));
        l4.setForeground(new java.awt.Color(255, 102, 0));
        l4.setBounds(50, 500, 200, 50);
        p1.add(l4);

        JButton b4 = new JButton();
        ImageIcon home = new ImageIcon("Home1.png");
        b4.setIcon(home);
        b4.setBounds(310, 560, 80, 80);
        b4.setBackground(Color.decode("#ffffff"));
        b4.setContentAreaFilled(false);
        b4.setBorderPainted(false);
        p1.add(b4);
		        b4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                Home h = new Home();
                dispose();
                h.setVisible(true);
            }
        });

        JButton b5 = new JButton();
        ImageIcon service = new ImageIcon("Service.png");
        b5.setIcon(service);
        b5.setBounds(460, 560, 80, 80);
        b5.setBackground(Color.decode("#ffffff"));
        b5.setContentAreaFilled(false);
        b5.setBorderPainted(false);
        p1.add(b5);

        b5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                Services s = new Services();
                dispose();
                s.setVisible(true);
            }
        });

        JButton b6 = new JButton();
        ImageIcon account = new ImageIcon("Activity1.png");
        b6.setIcon(account);
        b6.setBounds(610, 560, 80, 80);
        b6.setBackground(Color.decode("#ffffff"));
        b6.setContentAreaFilled(false);
        b6.setBorderPainted(false);
        p1.add(b6);

        b6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                Activity a = new Activity();
                dispose();
                a.setVisible(true);
            }
        });

        JButton b7 = new JButton();
        ImageIcon activity = new ImageIcon("Account1.png");
        b7.setIcon(activity);
        b7.setBounds(760, 560, 80, 80);
        b7.setBackground(Color.decode("#ffffff"));
        b7.setContentAreaFilled(false);
        b7.setBorderPainted(false);
        p1.add(b7);

        b7.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                Account a = new Account();
                dispose();
                a.setVisible(true);
            }
        });
    }

    /*public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BronzePack bp = new BronzePack();
            bp.setVisible(true);
        });
    }*/
}

