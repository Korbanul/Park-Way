package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class RegisterPage extends JFrame implements ActionListener{
				
	public LoginForm LF1=new LoginForm();
	JLabel l1,l2,l3,l4,l5,l6,l7,lh;
	JTextField t1,t2,t3,t4;
	JTextArea ta1;
	JPasswordField pass1,pass2;
	JButton b1,b2,b3;
	JPanel p1;
	JComboBox Box1,Box2,Box3;
	RegisterPage()
	{
		super("ParkWay");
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
		
		lh=new JLabel("Register");
		lh.setFont(new Font("Open Sans",Font.BOLD,35));
		
		lh.setForeground(Color.white);
		lh.setBounds(400,10,200,70);
		p1.add(lh);
		
		l1=new JLabel("First Name:");
		l1.setFont(new Font("Open Sans",Font.BOLD,15));
		l1.setForeground(Color.white);
		l1.setBounds(300,100,200,70);
		p1.add(l1);
		
		l2=new JLabel("Last Name:");
		l2.setFont(new Font("Open Sans",Font.BOLD,15));
		l2.setForeground(Color.white);
		l2.setBounds(300,150,200,70);
		p1.add(l2);
		
		l3=new JLabel("Username:");
		l3.setFont(new Font("Open Sans",Font.BOLD,15));
		l3.setForeground(Color.white);
		l3.setBounds(300,195,200,70);
		p1.add(l3);
		
		l4=new JLabel("Password:");
		l4.setFont(new Font("Open Sans",Font.BOLD,15));
		l4.setForeground(Color.white);
		l4.setBounds(300,235,200,70);
		p1.add(l4);
		
		l5=new JLabel("Retype Password:");
		l5.setFont(new Font("Open Sans",Font.BOLD,15));
		l5.setForeground(Color.white);
		l5.setBounds(255,285,200,70);
		p1.add(l5);
		
		l6=new JLabel("Birth Date:");
		l6.setFont(new Font("Open Sans",Font.BOLD,15));
		l6.setForeground(Color.white);
		l6.setBounds(300,335,200,70);
		p1.add(l6);
		
		
		
		l7=new JLabel("Address:");
		l7.setFont(new Font("Open Sans",Font.BOLD,15));
		l7.setForeground(Color.white);
		l7.setBounds(305,385,200,70);
		p1.add(l7);
		
		// Text Field
		
		t1=new JTextField();
		t1.setBounds(410,118,200,30);
		p1.add(t1);
		
		t2=new JTextField();
		t2.setBounds(410,170,200,30);
		p1.add(t2);
		
		t3=new JTextField();
		t3.setBounds(410,210,200,30);
		p1.add(t3);
		
		t4=new JTextField();
		t4.setBounds(410,300,200,30);
		t4.setText(null);
		//p1.add(t4);
		
		String [] valus1={"1","2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};
		Box1 =new JComboBox(valus1);
		Box1.setBounds(410,360,42,25);
		Box1.setFont(new Font("Uber Move",Font.BOLD,11));
		Box1.setEditable(true);
		p1.add(Box1);
		
		String [] valus2={"1","2","3","4","5","6","7","8","9","10","11","12"};
		Box2 =new JComboBox(valus2);
		Box2.setFont(new Font("Uber Move",Font.BOLD,11));
		Box2.setBounds(460,360,42,25);
		Box2.setEditable(true);
		p1.add(Box2);
		
		
		String  valus3[]=new String[74];
		for(int i=0;i<=73;i++)
		{
			int x=1950+i;
			valus3[i]=Integer.toString(x);
		}
		
		//{"1950","1951","1952","1953","1954","1955","1956","1957","1958","1959","1960","1961","1962","1963","1964",,"1965","1966","1967","1968","1969","1970","1971","1972","1973","1974","1975","1976","1977","1978","1979","1980",,"1981","1982","1983,","1984","1985","1986","1987","1988","1989","1990","1991","1992",,"1993","1994","1995","1996","1997","1998","1999","2000","2001","2002","2003","2004","2005","2006","2007","2008","2009","2010"};
		Box3 =new JComboBox(valus3);
		Box3.setBounds(510,360,55,25);
		Box3.setFont(new Font("Uber Move",Font.BOLD,11));
		Box3.setEditable(true);
		p1.add(Box3);
		
		
		pass1=new JPasswordField();
	 	pass1.setBounds(410,250,200,30);
		p1.add(pass1);
		
		pass2=new JPasswordField();
		pass2.setBounds(410,300,200,30);
		p1.add(pass2);
		
		ta1=new JTextArea ();
		ta1.setBounds(400,400,240,40);
		p1.add(ta1);
		
		b1=new JButton("Cancel");
		b1.setBackground(new java.awt.Color(0, 93, 166));
		b1.setForeground(Color.WHITE);
		b1.setFont(new Font("Open Sans",Font.BOLD,15));
		b1.setBounds(400,490,90,25);
		b1.addActionListener(this);
		p1.add(b1);
		
		b2=new JButton("Sign Up");
		b2.setBackground(new java.awt.Color(0, 93, 166));
		b2.setForeground(Color.WHITE);
		b2.setFont(new Font("Open Sans",Font.BOLD,15));
		b2.setBounds(525,490,100,25);
		b2.addActionListener(this);
		p1.add(b2);
		
		b3=new JButton("Click here to Login");
		b3.setBorderPainted(false);
		b3.setForeground(Color.WHITE);
		b3.setBackground(new java.awt.Color(0, 93, 166));
		b3.setFont(new Font("Open Sans",Font.BOLD,12));
		b3.setBounds(410,600,205,22);
		b3.addActionListener(this);
		p1.add(b3);
		this.add(p1);
	}	
	public void actionPerformed(ActionEvent ae)
		{
			if (ae.getSource()==b1)
			{
				t1.setText("");
				t2.setText("");
				t3.setText("");
				t4.setText("");
				pass1.setText("");
				pass2.setText("");
				ta1.setText("");
			}else if(ae.getSource()==b2)
			{
			//	LoginForm LF1;
			String x=t1.getText();
			String y=t2.getText();
			String z=t3.getText();
			String a=pass1.getText();
			String m=pass2.getText();
			String b=t4.getText().trim();
			String con=(String)Box1.getSelectedItem()+"-"+(String)Box2.getSelectedItem()+"-"+(String)Box3.getSelectedItem();
			b=con;
			
			String c=ta1.getText();
			
				
				if(x.isEmpty()||y.isEmpty()||z.isEmpty()||a.isEmpty()||b.isEmpty())
				{
					JOptionPane.showMessageDialog(null,"You have to fill all the field!!","Alert",-1);
				}else if(a.equals(m)==false){
										
                 JOptionPane.showMessageDialog(null,"Password and Re-type password don't match!!","Alert",-1);

				}else {
				LF1.CreateUser(x,y,b,c,z,a);
				t1.setText("");
				t2.setText("");
				t3.setText("");
				t4.setText("");
				pass1.setText("");
				pass2.setText("");
				ta1.setText("");
				JOptionPane.showMessageDialog(null,"Register Successful","Success",-1);
				}
				

				
				
				
			}else if(ae.getSource()==b3)
			{
				//LoginForm LF=new LoginForm();
				this.setVisible(false);
				LF1.setVisible(true);
			}
		}
		
		
		
		

		

		
	
	
	
}