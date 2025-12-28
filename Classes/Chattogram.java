package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Chattogram extends JFrame 
{
	JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9;
	JButton b1, b2, b3, b4, b5;
	JPanel p1;
	
	public Chattogram() 
{
    super("Chattogram");
    this.setSize(1200,700);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	this.setResizable(false);
	this.setLocationRelativeTo(null);

    p1 =new JPanel();
	p1.setBackground(new java.awt.Color(8, 12, 39));
	p1.setLayout(null);
	this.add(p1);
	
	l1=new JLabel("Chattogram");
	l1.setFont(new Font("Uber Move",Font.BOLD,45));
	l1.setForeground(new java.awt.Color(192,192,192));
	l1.setBounds(400,50,300,70);
	p1.add(l1);
	
	l2=new JLabel("12 parking space available in Brahmanbaria");
	l2.setFont(new Font("Uber Move",Font.BOLD,30));
	l2.setForeground(new java.awt.Color(255,204,51));
	l2.setBounds(50,100,1000,70);
	p1.add(l2);
	
	l3=new JLabel("Per hour parking rent 30৳");
	l3.setFont(new Font("Uber Move",Font.BOLD,30));
	l3.setForeground(new java.awt.Color(255,204,51));
	l3.setBounds(50,150,1000,70);
	p1.add(l3);
	
	l4=new JLabel("6 parking space available in Noakhali");
	l4.setFont(new Font("Uber Move",Font.BOLD,30));
	l4.setForeground(new java.awt.Color(255, 36, 0));
	l4.setBounds(50,200,1000,70);
	p1.add(l4);
	
	l5=new JLabel("Per hour rent 50৳");
	l5.setFont(new Font("Uber Move",Font.BOLD,30));
	l5.setForeground(new java.awt.Color(255, 36, 0));
	l5.setBounds(50,250,1000,70);
	p1.add(l5);
	
	l6=new JLabel("10 parking space available in Cox's Bazar");
	l6.setFont(new Font("Uber Move",Font.BOLD,30));
	l6.setForeground(new java.awt.Color(173, 216, 230));
	l6.setBounds(50,300,1000,70);
	p1.add(l6);
	
	l7=new JLabel("Per hour rent 70৳");
	l7.setFont(new Font("Uber Move",Font.BOLD,30));
	l7.setForeground(new java.awt.Color(173, 216, 230));
	l7.setBounds(50,350,1000,70);
	p1.add(l7);
	
	l8=new JLabel("2 parking spaces available in Comilla");
	l8.setFont(new Font("Uber Move",Font.BOLD,30));
	l8.setForeground(new java.awt.Color(46, 139, 87));
	l8.setBounds(50,400,1000,70);
	p1.add(l8);
	
	l9=new JLabel("Per hour rent 35৳");
	l9.setFont(new Font("Uber Move",Font.BOLD,30));
	l9.setForeground(new java.awt.Color(46, 139, 87));
	l9.setBounds(50,450,1000,70);
	p1.add(l9);
	
	b1 = new JButton("Back");
	b1.setFont(new Font("Uber Move", Font.BOLD, 16));
    b1.setForeground(Color.white);
    b1.setBackground(new java.awt.Color(0,255,51));
    b1.setBounds(50, 520, 200, 30);
	// b1.addActionListener(this);
    p1.add(b1);
	b1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Rentals re=new Rentals();
				dispose();
				re.setVisible(true);
			}
		});
	
		JButton b2=new JButton();
		ImageIcon home = new ImageIcon("Home1.png");
		b2.setIcon(home);
		b2.setBounds(310,560,80,80);
		b2.setBackground(Color.decode("#ffffff"));
		b2.setContentAreaFilled(false);
		b2.setBorderPainted(false);
		p1.add(b2);
		b2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Home h=new Home();
				dispose();
				h.setVisible(true);
			}
		});
		
		JButton b3=new JButton();
		ImageIcon service = new ImageIcon("Service.png");
		b3.setIcon(service);
		b3.setBounds(460,560,80,80);
		b3.setBackground(Color.decode("#ffffff"));
		b3.setContentAreaFilled(false);
		b3.setBorderPainted(false);
		p1.add(b3);
		
		
		b3.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton b4=new JButton();
		ImageIcon account = new ImageIcon("Activity1.png");
		b4.setIcon(account);
		b4.setBounds(610,560,80,80);
		b4.setBackground(Color.decode("#ffffff"));
		b4.setContentAreaFilled(false);
		b4.setBorderPainted(false);
		p1.add(b4);
		
		b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Activity a=new Activity();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		JButton b5=new JButton();
		ImageIcon activity = new ImageIcon("Account1.png");
		b5.setIcon(activity);
		b5.setBounds(760,560,80,80);
		b5.setBackground(Color.decode("#ffffff"));
		b5.setContentAreaFilled(false);
		b5.setBorderPainted(false);
		p1.add(b5);
		
		b5.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Account a=new Account();
				dispose();
				a.setVisible(true);
			}
		});
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		/*if(ae.getSource()==b1)
			{
				Rentals r = new Rentals();
				this.setVisible(false);
				r.setVisible(true);
			}*/
	}
	
	/*public static void main(String[] args) 
	{
		Chattogram ch = new Chattogram();
		ch.setVisible(true);
	}*/
}