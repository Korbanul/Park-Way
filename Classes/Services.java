package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Services extends JFrame implements ActionListener
{
	JLabel l1;
	JButton b1,b2,b3,b4,b5,b6;
	JPanel p1;
	
	public Services()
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
		this.add(p1);
		
		/*
		p1 =new JPanel();
		p1.setBackground(new java.awt.Color(8, 12, 39));
		p1.setLayout(null);
		this.add(p1);
		*/
		
		l1=new JLabel("Services");
		l1.setFont(new Font("Uber Move",Font.BOLD,45));
		l1.setForeground(Color.white);
		l1.setBounds(250,50,200,70);
		p1.add(l1);
		
		b1 = new JButton("Packages");
		b1.setFont(new Font("Uber Move",Font.BOLD,16));
		b1.setForeground(Color.white);
		b1.setBackground(Color.gray);
		b1.setBounds(200,150,300,60);
		//b1.addActionListener(this);
		p1.add(b1);
		b1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Packages p=new Packages();
				dispose();
				p.setVisible(true);
			}
		});
		
		b2 = new JButton("Rentals");
		b2.setFont(new Font("Uber Move",Font.BOLD,16));
		b2.setForeground(Color.white);
		b2.setBackground(Color.gray);
		b2.setBounds(200,250,300,60);
		//b2.addActionListener(this);
		p1.add(b2);
		b2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Rentals re=new Rentals();
				dispose();
				re.setVisible(true);
			}
		});
		
		b3 = new JButton("Reserve");
		b3.setFont(new Font("Uber Move",Font.BOLD,16));
		b3.setForeground(Color.white);
		b3.setBackground(Color.gray);
		b3.setBounds(200,350,300,60);
		//b3.addActionListener(this);
		p1.add(b3);
		b3.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Reserve res=new Reserve();
				dispose();
				res.setVisible(true);
			}
		});
		
		JButton b4=new JButton();
		ImageIcon home = new ImageIcon(".\\Picture\\Home1.png");
		b4.setIcon(home);
		b4.setBounds(310,560,80,80);
		b4.setBackground(Color.decode("#ffffff"));
		b4.setContentAreaFilled(false);
		b4.setBorderPainted(false);
		p1.add(b4);
		b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Home h=new Home();
				dispose();
				h.setVisible(true);
			}
		});
		
		JButton b5=new JButton();
		ImageIcon service = new ImageIcon(".\\Picture\\Service.png");
		b5.setIcon(service);
		b5.setBounds(460,560,80,80);
		b5.setBackground(Color.decode("#ffffff"));
		b5.setContentAreaFilled(false);
		b5.setBorderPainted(false);
		p1.add(b5);
		
		
		b5.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton b6=new JButton();
		ImageIcon account = new ImageIcon(".\\Picture\\Activity1.png");
		b6.setIcon(account);
		b6.setBounds(610,560,80,80);
		b6.setBackground(Color.decode("#ffffff"));
		b6.setContentAreaFilled(false);
		b6.setBorderPainted(false);
		p1.add(b6);
		
		b6.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Activity a=new Activity();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		JButton b7=new JButton();
		ImageIcon activity = new ImageIcon(".\\Picture\\Account1.png");
		b7.setIcon(activity);
		b7.setBounds(760,560,80,80);
		b7.setBackground(Color.decode("#ffffff"));
		b7.setContentAreaFilled(false);
		b7.setBorderPainted(false);
		p1.add(b7);
		
		b7.addActionListener(new ActionListener(){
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
				Packages p = new Packages();
				this.setVisible(false);                                                    // Handle button click events here
				p.setVisible(true);
			}
		else if(ae.getSource()==b2)
			{
				Rentals r = new Rentals();
				this.setVisible(false);                                                    
				r.setVisible(true);
			}			
		else if(ae.getSource()==b3)
			{
				Reserve rs = new Reserve();
				this.setVisible(false);                                                    
				rs.setVisible(true);
			}*/
	}
	
	/*public static void main(String[] args) 
	{
		Services services =new Services();
		//services.setVisible(true);
		services.show();
	}*/
}