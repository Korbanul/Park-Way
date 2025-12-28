package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import Interfaces.*;
public class EditInfo extends JFrame implements ActionListener{
	
	JLabel l1,l2,l3,l4,l5,l6,l7,lh;
	JTextField t1,t2,t3,t4;
	JTextArea ta1;
	JPasswordField pass1,pass2;
	JButton b1,b2,b3,Submit,b4;
	JPanel p1;
	JComboBox Box1,Box2,Box3;
	EditInfo()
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
		
		
		lh=new JLabel("Edit Info");
		lh.setFont(new Font("Open Sans",Font.BOLD,32));
		lh.setForeground(Color.white);
		lh.setBounds(540,100,150,35);
		p1.add(lh);
		
		
		l1=new JLabel("First Name:");
		l1.setFont(new Font("Open Sans",Font.BOLD,15));
		l1.setForeground(Color.white);
		l1.setBounds(100,160,200,70);
		p1.add(l1);
		
		l2=new JLabel("Last Name:");
		l2.setFont(new Font("Open Sans",Font.BOLD,15));
		l2.setForeground(Color.white);
		//korbanul
		l2.setBounds(100,220,200,70);
		p1.add(l2);
		
		l3=new JLabel("Username:");
		l3.setFont(new Font("Open Sans",Font.BOLD,15));
		l3.setForeground(Color.white);
		l3.setBounds(100,280,200,70);
		p1.add(l3);
		
		
		
		l6=new JLabel("Birth Date:");
		l6.setFont(new Font("Open Sans",Font.BOLD,15));
		l6.setForeground(Color.white);
		l6.setBounds(100,330,200,70);
		p1.add(l6);
		
		
		
		l7=new JLabel("Address:");
		l7.setFont(new Font("Open Sans",Font.BOLD,15));
		l7.setForeground(Color.white);
		l7.setBounds(105,405,200,70);
		p1.add(l7);
		
		// Text Field
		
		t1=new JTextField();
		t1.setBounds(210,178,200,30);
		p1.add(t1);
		
		t2=new JTextField();
		t2.setBounds(210,239,200,30);
		p1.add(t2);
		
		t3=new JTextField();
		t3.setBounds(210,300,200,30);
		p1.add(t3);
		
		t4=new JTextField();
		t4.setBounds(210,480,200,30);
		t4.setText(null);
		//p1.add(t4);
		
		String [] valus1={"1","2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};
		Box1 =new JComboBox(valus1);
		Box1.setBounds(210,350,42,25);
		Box1.setFont(new Font("Uber Move",Font.BOLD,11));
		Box1.setEditable(true);
		p1.add(Box1);
		
		String [] valus2={"1","2","3","4","5","6","7","8","9","10","11","12"};
		Box2 =new JComboBox(valus2);
		Box2.setFont(new Font("Uber Move",Font.BOLD,11));
		Box2.setBounds(260,350,42,25);
		Box2.setEditable(true);
		p1.add(Box2);
		
		
		String  valus3[]=new String[74];
		for(int i=0;i<=73;i++)
		{
			int x=1950+i;
			valus3[i]=Integer.toString(x);
		}
		
		//{"1950","1951","1952","1953","1954","1955","1956","1957","1958","1959","1960","1961","1962","1963","1964",,"1965","1966","1967","1968","1969",//korbanul//"1970","1971","1972","1973","1974","1975","1976","1977","1978","1979","1980",,"1981","1982","1983,","1984","1985","1986","1987","1988","1989","1990","1991","1992",,"1993","1994","1995","1996","1997","1998","1999","2000","2001","2002","2003","2004","2005","2006","2007","2008","2009","2010"};
		Box3 =new JComboBox(valus3);
		Box3.setBounds(310,350,55,25);
		Box3.setFont(new Font("Uber Move",Font.BOLD,11));
		Box3.setEditable(true);
		p1.add(Box3);
		
		
		
		
		ta1=new JTextArea ();
		ta1.setBounds(200,420,240,40);
		p1.add(ta1);
		
		Submit=new JButton("Submit");
		Submit.setBackground(new java.awt.Color(0, 93, 166));
		Submit.setForeground(Color.WHITE);
		Submit.setFont(new Font("Open Sans",Font.BOLD,15));
		Submit.setBounds(200,470,90,25);
		Submit.addActionListener(this);
		p1.add(Submit);
		
		
		
		JButton b1=new JButton();
		ImageIcon home = new ImageIcon(".\\Picture\\Home1.png");
		b1.setIcon(home);
		b1.setBounds(310,560,80,80);
		b1.setBackground(Color.decode("#ffffff"));
		//korbanul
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
			String path="H:/2nd Semester/OBJECT ORIENTED PROGRAMMING 1  LAB/Final/Project-ParkWay/UserData";
			int lines=1;
		if (ae.getSource()==Submit)
		 {
				String con=(String)Box1.getSelectedItem()+"-"+(String)Box2.getSelectedItem()+"-"+(String)Box3.getSelectedItem();
				File temp=new File(path+"/temp.txt");
				int lineno=LoginForm.getUserLineNo();
				lineno=lineno-2;
				try {
            BufferedReader reader = new BufferedReader(new FileReader(path+"/UserDetails.txt"));
            //int lines = 0;
			String currentline;
			FileWriter objtemp=new FileWriter(path+"/temp.txt",true);
            while ((currentline=reader.readLine()) != null) 
			{
				if (lines==lineno)
				{
					objtemp.write("\nFirstName:"+t1.getText());
					
				}else if(lines==(lineno+1))
				{
					objtemp.write("\nLastName:"+t2.getText());
					
				}else if(lines==(lineno+2))
				{
				objtemp.write("\nusername:"+t3.getText()+"\n");	
				}else if(lines==(lineno+3))
				{
					objtemp.write(currentline+"\n");
				}else if(lines==(lineno+4))
				{
					objtemp.write("Birthdate:"+con+"\n");
				}else if(lines==(lineno+5))
				{
					objtemp.write("Address:"+ta1.getText()+"\n");
				}
				else{
					objtemp.write(currentline+"\n");
					
				}
		       lines++;
			}
			 objtemp.close();
			
            reader.close();
			
			
        
         
				} catch (IOException e) {
           // e.printStackTrace();
                }
				
			File file=new File(path+"/UserDetails.txt");
			  if (file.exists()) {
         // If the file already exists, delete it before creating a new file
                    file.delete();
            }

			try{
				file.createNewFile();
				 FileWriter writer = new FileWriter(file);
				  writer.write(" ");
				 FileWriter writer1 = new FileWriter(file,true);
				  BufferedReader reader1 = new BufferedReader(new FileReader(path+"/temp.txt"));
            //int lines = 0;
			String currentline;
			
            while ((currentline=reader1.readLine()) != null) 
			{
                 writer1.write(currentline+"\n");
			}
			//Deleting temp file
			
                 writer.close();
                 writer1.close();
				 reader1.close();
				 temp.delete();
				
			}catch(Exception e){
				
			}
			
			t1.setText(null);
			t2.setText(null);
			t3.setText(null);
			t4.setText(null);
			ta1.setText(null);
			JOptionPane.showMessageDialog(null,"Info Updated. ReLogin please to see updates. ","Success",-1);
			
		}
			
			
	 }
}	
	