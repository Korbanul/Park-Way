package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;


public class Refere extends JFrame{
	
	
	public Refere()
	{
		super("ParkWay");
		this.setSize(1200,700);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setLocationRelativeTo(null);
		
		
	JPanel p= new JPanel(null) {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon image = new ImageIcon(".\\Picture\\Bg.jpeg");
                g.drawImage(image.getImage(), 0, 0, null);
            }
        };
		
	
		this.add(p);
		
		
		
		JButton b1=new JButton();
		ImageIcon home = new ImageIcon(".\\Picture\\Home1.png");
		b1.setIcon(home);
		b1.setBounds(310,560,80,80);
		b1.setBackground(Color.decode("#ffffff"));
		b1.setContentAreaFilled(false);
		b1.setBorderPainted(false);
		p.add(b1);
		b1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Home h=new Home();
				dispose();
				h.setVisible(true);
			}
		});
		
		JButton b2=new JButton();
		ImageIcon service = new ImageIcon(".\\Picture\\Service1.png");
		b2.setIcon(service);
		b2.setBounds(460,560,80,80);
		b2.setBackground(Color.decode("#ffffff"));
		b2.setContentAreaFilled(false);
		b2.setBorderPainted(false);
		p.add(b2);
		b2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton b3=new JButton();
		ImageIcon account = new ImageIcon(".\\Picture\\Activity1.png");
		b3.setIcon(account);
		b3.setBounds(610,560,80,80);
		b3.setBackground(Color.decode("#ffffff"));
		b3.setContentAreaFilled(false);
		b3.setBorderPainted(false);
		p.add(b3);
		
		b3.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Activity a=new Activity();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		JButton b4=new JButton();
		ImageIcon activity = new ImageIcon(".\\Picture\\Account1.png");
		b4.setIcon(activity);
		b4.setBounds(760,560,80,80);
		b4.setBackground(Color.decode("#ffffff"));
		b4.setContentAreaFilled(false);
		b4.setBorderPainted(false);
		p.add(b4);
		
		b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Account a=new Account();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		
		
		
		JButton reserve4=new JButton();
		ImageIcon icon4=new ImageIcon(".\\Picture\\invite.jpg");
		reserve4.setIcon(icon4);
		reserve4.setBounds(400,50,300,150);
		reserve4.setBackground(Color.decode("#ffffff"));
		reserve4.setContentAreaFilled(false);
		reserve4.setBorderPainted(false);
		p.add(reserve4);
		
		JLabel l1=new JLabel("Refere a friend and win 50 reward points!");
		l1.setBounds(380,250,800,50);
		l1.setFont(new Font("Uber Move",Font.BOLD,20));
		l1.setForeground(new java.awt.Color(203, 203, 203));
		p.add(l1);
		
		JLabel l2=new JLabel("Enter an email address:");
		l2.setBounds(380,300,800,50);
		l2.setFont(new Font("Uber Move",Font.BOLD,20));
		l2.setForeground(new java.awt.Color(203, 203, 203));
		p.add(l2);
		
		JTextField t1=new JTextField();
		t1.setBounds(380,350,350,30);
		t1.setFont(new Font("Uber Move",Font.BOLD,16));
		t1.setBorder(BorderFactory.createEmptyBorder());
		t1.setForeground(new java.awt.Color(8, 12, 39));
		p.add(t1);
		JButton submit=new JButton("Submit");
		submit.setBackground(new java.awt.Color(0, 93, 166));
		submit.setForeground(Color.WHITE);
		submit.setFont(new Font("Open Sans",Font.BOLD,15));
		submit.setBounds(500,400,90,25);
		p.add(submit);
		
		submit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				t1.setText(null);
				JOptionPane.showMessageDialog(null,"Refer Successful","Refer",-1);
			}
		});
		
		
	}
	public static void main(String[]args)
	{
		Refere r=new Refere();
		r.setVisible(true);
		
		
		
	}
}