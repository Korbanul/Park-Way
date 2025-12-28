package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Rentals extends JFrame 
{
	JLabel l1;
	JButton b1, b2, b3, b4, b5, b6, b7, b8, b9, b10, b11, b12;
	JPanel p1;

public Rentals() 
{
    super("Rentals");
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
	this.add(p1);
	
	l1=new JLabel("Rentals");
	l1.setFont(new Font("Uber Move",Font.BOLD,45));
	l1.setForeground(new java.awt.Color(255,102,0));
	l1.setBounds(400,50,300,70);
	p1.add(l1);
	
	b1 = new JButton("Dhaka");
    b1.setFont(new Font("Uber Move", Font.BOLD, 16));
    b1.setForeground(Color.white);
    b1.setBackground(new java.awt.Color(205,127,50));
	b1.setBounds(200,150,300,60);
    // b1.addActionListener(this);
    p1.add(b1);
	b1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Dhaka dh=new Dhaka();
				dispose();
				dh.setVisible(true);
			}
		});

    b2 = new JButton("Chattogram");
    b2.setFont(new Font("Uber Move", Font.BOLD, 16));
    b2.setForeground(Color.white);
    b2.setBackground(new java.awt.Color(192,192,192));
	b2.setBounds(200,250,300,60);
    // b2.addActionListener(this);
    p1.add(b2);
	b2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Chattogram ch=new Chattogram();
				dispose();
				ch.setVisible(true);
			}
		});

    b3 = new JButton("Sylhet");
    b3.setFont(new Font("Uber Move", Font.BOLD, 16));
    b3.setForeground(Color.white);
    b3.setBackground(new java.awt.Color(255,204,51));
	b3.setBounds(200,350,300,60);
    // b3.addActionListener(this);
    p1.add(b3);
	b3.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Sylhet sy=new Sylhet();
				dispose();
				sy.setVisible(true);
			}
		});
	
	b4 = new JButton("Rangpur");
	b4.setFont(new Font("Uber Move", Font.BOLD, 16));
    b4.setForeground(Color.white);
    b4.setBackground(new java.awt.Color(255, 36, 0));
    b4.setBounds(350, 450, 300, 60);
	// b4.addActionListener(this);
    p1.add(b4);
	b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Rangpur ra=new Rangpur();
				dispose();
				ra.setVisible(true);
			}
		});
	
	b5 = new JButton("Khulna");
	b5.setFont(new Font("Uber Move", Font.BOLD, 16));
    b5.setForeground(Color.white);
    b5.setBackground(new java.awt.Color(173, 216, 230));
    b5.setBounds(550, 150, 300, 60);
	// b5.addActionListener(this);
    p1.add(b5);
	b5.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Khulna k=new Khulna();
				dispose();
				k.setVisible(true);
			}
		});
	
	b6 = new JButton("Barishal");
	b6.setFont(new Font("Uber Move", Font.BOLD, 16));
    b6.setForeground(Color.white);
    b6.setBackground(new java.awt.Color(46, 139, 87));
    b6.setBounds(550, 250, 300, 60);
	// b6.addActionListener(this);
    p1.add(b6);
	b6.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Barishal br=new Barishal();
				dispose();
				br.setVisible(true);
			}
		});
	
	b7 = new JButton("Rajshahi");
	b7.setFont(new Font("Uber Move", Font.BOLD, 16));
    b7.setForeground(Color.white);
    b7.setBackground(new java.awt.Color(143, 0, 255));
    b7.setBounds(550, 350, 300, 60);
	// b7.addActionListener(this);
    p1.add(b7);
	b7.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Rajshahi rj=new Rajshahi();
				dispose();
				rj.setVisible(true);
			}
		});
	
	b8 = new JButton("Back");
	b8.setFont(new Font("Uber Move", Font.BOLD, 16));
    b8.setForeground(Color.white);
    b8.setBackground(new java.awt.Color(0,255,51));
    b8.setBounds(50, 500, 200, 30);
	// b8.addActionListener(this);
    p1.add(b8);
	b8.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s2=new Services();
				dispose();
				s2.setVisible(true);
			}
		});

    	JButton b9=new JButton();
		ImageIcon home = new ImageIcon("Home1.png");
		b9.setIcon(home);
		b9.setBounds(310,560,80,80);
		b9.setBackground(Color.decode("#ffffff"));
		b9.setContentAreaFilled(false);
		b9.setBorderPainted(false);
		p1.add(b9);
		
		b9.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Home h=new Home();
				dispose();
				h.setVisible(true);
			}
		});
		
		JButton b10=new JButton();
		ImageIcon service = new ImageIcon("Service.png");
		b10.setIcon(service);
		b10.setBounds(460,560,80,80);
		b10.setBackground(Color.decode("#ffffff"));
		b10.setContentAreaFilled(false);
		b10.setBorderPainted(false);
		p1.add(b10);
		
		b10.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton b11=new JButton();
		ImageIcon account = new ImageIcon("Activity1.png");
		b11.setIcon(account);
		b11.setBounds(610,560,80,80);
		b11.setBackground(Color.decode("#ffffff"));
		b11.setContentAreaFilled(false);
		b11.setBorderPainted(false);
		p1.add(b11);
		
		b11.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Activity a=new Activity();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		JButton b12=new JButton();
		ImageIcon activity = new ImageIcon("Account1.png");
		b12.setIcon(activity);
		b12.setBounds(760,560,80,80);
		b12.setBackground(Color.decode("#ffffff"));
		b12.setContentAreaFilled(false);
		b12.setBorderPainted(false);
		p1.add(b12);
		
		b12.addActionListener(new ActionListener(){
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
				Dhaka dh = new Dhaka();
				this.setVisible(false);                                                    // Handle button click events here
				dh.setVisible(true);
			}
		else if(ae.getSource()==b2)
			{
				Chattogram ct = new Chattogram();
				this.setVisible(false);                                                    
				ct.setVisible(true);
			}			
		else if(ae.getSource()==b3)
			{
				Sylhet sy = new Sylhet();
				this.setVisible(false);                                                    
				sy.setVisible(true);
			}
		else if(ae.getSource()==b4)
			{
				Khulna kh = new Khulna();
				this.setVisible(false);                                                    
				kh.setVisible(true);
			}
		else if(ae.getSource()==b5)
			{
				Barishal bar = new Barishal();
				this.setVisible(false);                                                    
				bar.setVisible(true);
			}
		else if(ae.getSource()==b6)
			{
				Rajshahi rj = new Rajshahi();
				this.setVisible(false);                                                    
				rj.setVisible(true);
			}
		else if(ae.getSource()==b7)
			{
				Rangpur rg = new Rangpur();
				this.setVisible(false);                                                    
				rg.setVisible(true);
			}
		else if(ae.getSource()==b8)
			{
				Services services = new Services();
				this.setVisible(false);
				services.setVisible(true);
			}*/
	}
	
	/*public static void main(String[] args) 
	{
		Rentals ren = new Rentals();
		ren.setVisible(true);
	}*/
}