package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Settings extends JFrame implements ActionListener {
	JPanel p1;
	JLabel l1;
	JButton EditInfo,ChangePassword,b1,b2,b3,b4;
	
	Settings()
	{
		super("Parkway");
		this.setSize(1200,700);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		p1 = new JPanel(null) {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon image = new ImageIcon(".\\Picture\\Bg.jpeg");
                g.drawImage(image.getImage(), 0, 0, null);
            }
        };
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		
		l1=new JLabel("Settings");
		l1.setFont(new Font("Uber Move",Font.BOLD,32));
		l1.setForeground(Color.white);
		l1.setBounds(540,0,140,140);
		p1.add(l1);
		
		EditInfo=new JButton("Edit Info");
		EditInfo.setBounds(450,250,130,35);
		EditInfo.setFont(new Font("Uber Move",Font.BOLD,10));
		EditInfo.setBackground(new java.awt.Color(8, 12, 39));
		EditInfo.setForeground(Color.white);
		EditInfo.addActionListener(this);
		p1.add(EditInfo);
		
		ChangePassword=new JButton("Change Password");
		ChangePassword.setBounds(700,250,130,35);
		ChangePassword.setFont(new Font("Uber Move",Font.BOLD,10));
		ChangePassword.setBackground(new java.awt.Color(8, 12, 39));
		ChangePassword.setForeground(Color.white);
		ChangePassword.addActionListener(this);
		p1.add(ChangePassword);
		
		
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
		ImageIcon account = new ImageIcon(".\\Picture\\Account1.png");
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
		if (ae.getSource()==EditInfo)
		{
			EditInfo e1=new EditInfo();
			this.setVisible(false);
			e1.setVisible(true);
		}else if(ae.getSource()==ChangePassword)
		{
			ChangePassword cp1=new ChangePassword();
			this.setVisible(false);
			cp1.setVisible(true);
		}
	}
	
	
	
	
}