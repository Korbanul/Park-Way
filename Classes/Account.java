package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.io.File;
import java.util.Scanner;

public class Account extends JFrame implements ActionListener{
	LoginForm lf=new LoginForm();
       JPanel p1;
	   JLabel lh,pic,name,age,points,Address,Birthdate;
	   JButton b1,b2,b3,b4,submit,logout,settings;
       
      // String FirstName,LastName,Birthdate,Address,username,password;
	Account()
	{
		super("ParkWay");
		this.setSize(1200,700);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setLocationRelativeTo(null);
		
		
		p1 = new JPanel(null) {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon image = new ImageIcon(".\\Picture\\Bg.jpeg");
                g.drawImage(image.getImage(), 0, 0, null);
            }
        };
		
		lh=new JLabel("Account");
		lh.setFont(new Font("Uber Move",Font.BOLD,35));
		lh.setForeground(Color.white);
		lh.setBounds(450,0,140,140);
		p1.add(lh);
		
		pic =new JLabel();
		ImageIcon pics =new ImageIcon(".\\Picture\\Demoface.png");
		pic.setIcon(pics);
		pic.setBounds(250,150,140,140);
		pic.setBackground(Color.WHITE);
		p1.add(pic);
		
		
		
		name=new JLabel("Name:"+LoginForm.getUsername());
		name.setFont(new Font("Uber Move",Font.BOLD,18));
		name.setForeground(Color.white);
		name.setBounds(430,150,250,50);
		p1.add(name);
		
		Birthdate=new JLabel(LoginForm.getBirthdate());
		Birthdate.setFont(new Font("Uber Move",Font.BOLD,18));
		Birthdate.setForeground(Color.white);
		Birthdate.setBounds(430,200,250,50);
		p1.add(Birthdate);
		
		Address=new JLabel(LoginForm.getAddress());
		Address.setFont(new Font("Uber Move",Font.BOLD,18));
		Address.setForeground(Color.white);
		Address.setBounds(430,250,250,50);
		p1.add(Address);
		
		age=new JLabel("Age: 21");
		age.setFont(new Font("Uber Move",Font.BOLD,18));
		age.setForeground(Color.white);
		age.setBounds(430,300,200,50);
		p1.add(age);
		
		points=new JLabel("Points: 50");
		points.setFont(new Font("Uber Move",Font.BOLD,18));
		points.setBounds(430,350,200,50);
		points.setForeground(Color.white);
		p1.add(points);
		
		settings=new JButton("Settings");
		settings.setFont(new Font("Uber Move",Font.BOLD,10));
		settings.setBounds(233,300,88,32);
		settings.setBackground(new java.awt.Color(0, 93, 166));
		settings.addActionListener(this);
		settings.setForeground(Color.WHITE);
		p1.add(settings);
		
	
		
		
		logout=new JButton("Logout");
		logout.setFont(new Font("Uber Move",Font.BOLD,10));
		logout.setBounds(330,300,72,32);
		logout.setBackground(new java.awt.Color(0, 93, 166));
		logout.setForeground(Color.WHITE);
		logout.addActionListener(this);
		p1.add(logout);
		
		
		
		
		
		JButton b1=new JButton();
		ImageIcon home = new ImageIcon(".\\Picture\\Home1.png");
		b1.setIcon(home);
		b1.setBounds(310,560,80,80);
		b1.setBackground(Color.decode("#ffffff"));
		b1.setContentAreaFilled(false);
		b1.setBorderPainted(false);
		p1.add(b1);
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
		p1.add(b2);
		
		
		b2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton b3=new JButton();
		ImageIcon activity = new ImageIcon(".\\Picture\\Activity1.png");
		b3.setIcon(activity);
		b3.setBounds(610,560,80,80);
		b3.setBackground(Color.decode("#ffffff"));
		b3.setContentAreaFilled(false);
		b3.setBorderPainted(false);
		p1.add(b3);
		
		b3.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Activity a=new Activity();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		JButton b4=new JButton();
		ImageIcon account = new ImageIcon(".\\Picture\\Account.png");
		b4.setIcon(account);
		b4.setBounds(760,560,80,80);
		b4.setBackground(Color.decode("#ffffff"));
		b4.setContentAreaFilled(false);
		b4.setBorderPainted(false);
		p1.add(b4);
		
		b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Account a=new Account();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		
		this.add(p1);
		
	}
	public void actionPerformed(ActionEvent ae)
	{
		if (ae.getSource()==submit)
		{
			
		}else if(ae.getSource()==logout){
			LoginForm LF1=new LoginForm();
			this.setVisible(false);
				LF1.setVisible(true);
			
		}else if(ae.getSource()==settings)
		{
		Settings s1=new Settings();
			this.setVisible(false);
		   s1.setVisible(true);
		}
	
	}
		
		
	
	
}
 