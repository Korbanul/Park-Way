package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Payment extends JFrame implements ActionListener{
	JLabel lh,Number,OtpNumber;
	JTextField Num,Otp;
	JButton Pay,b1,b2,b3,b4,bkash;
	JPanel p1;
	
	public Payment()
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
		
		lh=new JLabel("Payment");
		lh.setFont(new Font("Open Sans",Font.BOLD,32));
		lh.setForeground(Color.white);
		lh.setBounds(510,60,150,35);
		p1.add(lh);
		
		Number =new JLabel("Number: ");
		Number.setFont(new Font("Open Sans",Font.BOLD,22));
		Number.setForeground(Color.white);
		Number.setBounds(230,220,200,100);
		p1.add(Number);
		
		OtpNumber =new JLabel("OTP: ");
		OtpNumber.setFont(new Font("Open Sans",Font.BOLD,22));
		OtpNumber.setForeground(Color.white);
		OtpNumber.setBounds(230,270,200,100);
		p1.add(OtpNumber);
		
		Num =new JTextField();
		Num.setBounds(330,260,220,30);
		p1.add(Num);
		
		Otp =new JTextField();
		Otp.setBounds(330,310,220,30);
		p1.add(Otp);
		
		Pay=new JButton("Pay");
		Pay.setBackground(new java.awt.Color(0, 93, 166));
		Pay.setForeground(Color.WHITE);
		Pay.setFont(new Font("Open Sans",Font.BOLD,15));
		Pay.setBounds(397,370,90,30);
		Pay.addActionListener(this);
		p1.add(Pay);
		
		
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
		ImageIcon account = new ImageIcon(".\\Picture\\Activity1.png");
		b3.setIcon(account);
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
		ImageIcon activity = new ImageIcon(".\\Picture\\Account1.png");
		b4.setIcon(activity);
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
		
		JButton bkash=new JButton();
		ImageIcon aaaa = new ImageIcon(".\\Picture\\Bkash.jpg");
		bkash.setIcon(aaaa);
		bkash.setBounds(330,150,160,100);
		bkash.setBackground(Color.decode("#ffffff"));
		bkash.setContentAreaFilled(false);
		bkash.setBorderPainted(false);
		p1.add(bkash);
		
		
		

	}
	public void actionPerformed(ActionEvent ae)
		{
			if (ae.getSource()==Pay)
			{
				String number=Num.getText();
				String otp=Otp.getText();
				boolean flag1=Payment1.Ncheck(number);
				boolean flag2=Payment1.Ocheck(otp);
				if (flag1==true&&flag2==true)
				{
					Num.setText(null);
					Otp.setText(null);
					JOptionPane.showMessageDialog(null,"Payment Successful","Success",-1);
					
				}else{
					Num.setText(null);
					Otp.setText(null);
					JOptionPane.showMessageDialog(null,"Number should be 11 character and OTP 5 !!","Alert",-1);
					
				}
			}
		}
	public static void main(String[] args)
	{
		Payment pay1= new Payment();
		pay1.setVisible(true);
	}
	
}