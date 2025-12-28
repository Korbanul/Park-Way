package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Home extends JFrame{

		
	Home()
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
		ImageIcon home = new ImageIcon(".\\Picture\\Home.png");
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
		
		
		
		
		
		
		// Main Home Design
		
		
		JButton search=new JButton();
		ImageIcon icon=new ImageIcon(".\\Picture\\searchbar.png");
		search.setIcon(icon);
		search.setBounds(300,50,600,67);
		search.setBackground(Color.decode("#ffffff"));
		search.setContentAreaFilled(false);
		search.setBorderPainted(false);
		p.add(search);
		search.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Search s=new Search();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton reserve=new JButton();
		ImageIcon icon1=new ImageIcon(".\\Picture\\Discount.png");
		reserve.setIcon(icon1);
		reserve.setBounds(200,100,800,250);
		reserve.setBackground(Color.decode("#ffffff"));
		reserve.setContentAreaFilled(false);
		reserve.setBorderPainted(false);
		p.add(reserve);
		
		
		
		
		JButton reserve3=new JButton();
		ImageIcon icon3=new ImageIcon(".\\Picture\\Park.png");
		reserve3.setIcon(icon3);
		reserve3.setBounds(200,380,350,150);
		reserve3.setBackground(Color.decode("#ffffff"));
		reserve3.setContentAreaFilled(false);
		reserve3.setBorderPainted(false);
		p.add(reserve3);
		reserve3.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Search s=new Search();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton reserve4=new JButton();
		ImageIcon icon4=new ImageIcon(".\\Picture\\invite.jpg");
		reserve4.setIcon(icon4);
		reserve4.setBounds(650,380,350,150);
		reserve4.setBackground(Color.decode("#ffffff"));
		reserve4.setContentAreaFilled(false);
		reserve4.setBorderPainted(false);
		p.add(reserve4);
		reserve4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Refere h=new Refere();
				dispose();
				h.setVisible(true);
			}
		});
		
		
		
		/*
		JLabel l1=new JLabel("Book a Spot");
		Font f=new Font("Uber Move",Font.PLAIN,18);
		l1.setFont(f);
		l1.setBounds(80,270,250,150);
		l1.setForeground(Color.BLACK);
		p.add(l1);
		*/
		
		
		
	}
	public void actionPerformed(ActionEvent ae)
		{
			
		}
		
		

	
	
}
 