package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Packages extends JFrame 
{
	JLabel l1;
	JButton b1, b2, b3, b4, b5, b6, b7, b8;
	JPanel p1;

public Packages() 
{
    super("Packages");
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

    l1=new JLabel("Packages");
	l1.setFont(new Font("Uber Move",Font.BOLD,45));
	l1.setForeground(new java.awt.Color(255,102,0));
	l1.setBounds(250,50,300,70);
	p1.add(l1);

    b1 = new JButton("Bronze pack");
    b1.setFont(new Font("Uber Move", Font.BOLD, 16));
    b1.setForeground(Color.white);
    b1.setBackground(new java.awt.Color(205,127,50));
	b1.setBounds(200,150,300,60);
    // b1.addActionListener(this);
    p1.add(b1);
	b1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				BronzePack br=new BronzePack();
				dispose();
				br.setVisible(true);
			}
		});

    b2 = new JButton("Silver pack");
    b2.setFont(new Font("Uber Move", Font.BOLD, 16));
    b2.setForeground(Color.white);
    b2.setBackground(new java.awt.Color(192,192,192));
	b2.setBounds(200,250,300,60);
    // b2.addActionListener(this);
    p1.add(b2);
	b2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				SilverPack sv=new SilverPack();
				dispose();
				sv.setVisible(true);
			}
		});

    b3 = new JButton("Gold pack");
    b3.setFont(new Font("Uber Move", Font.BOLD, 16));
    b3.setForeground(Color.white);
    b3.setBackground(new java.awt.Color(255,204,51));
	b3.setBounds(200,350,300,60);
    // b3.addActionListener(this);
    p1.add(b3);
	b3.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				GoldPack go=new GoldPack();
				dispose();
				go.setVisible(true);
			}
		});
	
	b4 = new JButton("Back");
	b4.setFont(new Font("Uber Move", Font.BOLD, 16));
    b4.setForeground(Color.white);
    b4.setBackground(new java.awt.Color(0,255,51));
    b4.setBounds(50, 500, 200, 30);
	// b4.addActionListener(this);
    p1.add(b4);
	b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});

    	JButton b5=new JButton();
		ImageIcon home = new ImageIcon("Home1.png");
		b5.setIcon(home);
		b5.setBounds(310,560,80,80);
		b5.setBackground(Color.decode("#ffffff"));
		b5.setContentAreaFilled(false);
		b5.setBorderPainted(false);
		p1.add(b5);
		b5.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Home h=new Home();
				dispose();
				h.setVisible(true);
			}
		});
		
		JButton b6=new JButton();
		ImageIcon service = new ImageIcon("Service.png");
		b6.setIcon(service);
		b6.setBounds(460,560,80,80);
		b6.setBackground(Color.decode("#ffffff"));
		b6.setContentAreaFilled(false);
		b6.setBorderPainted(false);
		p1.add(b6);
		
		
		b6.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton b7=new JButton();
		ImageIcon account = new ImageIcon("Activity1.png");
		b7.setIcon(account);
		b7.setBounds(610,560,80,80);
		b7.setBackground(Color.decode("#ffffff"));
		b7.setContentAreaFilled(false);
		b7.setBorderPainted(false);
		p1.add(b7);
		
		b7.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Activity a=new Activity();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		JButton b8=new JButton();
		ImageIcon activity = new ImageIcon("Account1.png");
		b8.setIcon(activity);
		b8.setBounds(760,560,80,80);
		b8.setBackground(Color.decode("#ffffff"));
		b8.setContentAreaFilled(false);
		b8.setBorderPainted(false);
		p1.add(b8);
		
		b8.addActionListener(new ActionListener(){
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
				BronzePack bp = new BronzePack();
				this.setVisible(false);                                                    // Handle button click events here
				bp.setVisible(true);
			}
		else if(ae.getSource()==b2)
			{
				SilverPack sp = new SilverPack();
				this.setVisible(false);                                                    
				sp.setVisible(true);
			}			
		else if(ae.getSource()==b3)
			{
				GoldPack gp = new GoldPack();
				this.setVisible(false);                                                    
				gp.setVisible(true);
			}
		else if(ae.getSource()==b4)
			{
				Services s= new Services();
				this.setVisible(false);
				s.setVisible(true);
			}*/
	}
/*public static void main(String[] args) 
{
    Packages packages = new Packages();
    packages.setVisible(true);
}*/
}