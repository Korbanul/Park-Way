package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.*;
import java.io.FileNotFoundException;
import java.util.Scanner;
import Classes.*;
import Interfaces.*;
public class LoginForm extends JFrame implements ActionListener,AddUser{
	private static String FirstName,LastName,Birthdate,Address,username,password,password1;
	private static int LineNumber,LineNumber2;
		
	
	
		
	JLabel l1,l2,l3,lh;
	JTextField t1;
	JPasswordField pass1;
	JButton b1,b2,b3,b4;
	JPanel p1;
	LoginForm()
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
		//this.setUndecorated(true);
		
		lh=new JLabel("LogIn");
		lh.setFont(new Font("Open Sans",Font.BOLD,45));
		lh.setForeground(Color.white);
		lh.setBounds(400,90,200,70);
		p1.add(lh);
		
		l1=new JLabel("Username:");
		l1.setFont(new Font("Uber Move",Font.BOLD,15));
		//Korbanul
		l1.setForeground(Color.white);
		l1.setBounds(300,190,200,70);
		p1.add(l1);
		
		l2=new JLabel("Password:");
		l2.setFont(new Font("Uber Move",Font.BOLD,15));
		l2.setForeground(Color.white);
		l2.setBounds(300,250,200,70);
		p1.add(l2);
		
		l3=new JLabel();
		l3.setFont(new Font("Open Sans",Font.BOLD,18));
		l3.setForeground(Color.red);
		l3.setBounds(400,390,215,32);
		p1.add(l3);
		
		
		
		t1=new JTextField();
		t1.setBounds(410,212,200,30);
		p1.add(t1);
		
		pass1=new JPasswordField();
		pass1.setBounds(410,271,200,30);
		p1.add(pass1);
		
		b1=new JButton("Cancel");
		b1.setBackground(new java.awt.Color(0, 93, 166));
		b1.setForeground(Color.WHITE);

		b1.setFont(new Font("Open Sans",Font.BOLD,15));
		b1.setBounds(400,335,90,25);
		b1.addActionListener(this);
		p1.add(b1);
		
		b2=new JButton("Login");
		b2.setBackground(new java.awt.Color(0, 93, 166));
		b2.setForeground(Color.WHITE);// SHANTO
		b2.setFont(new Font("Open Sans",Font.BOLD,15));
		b2.setBounds(525,335,90,25);
		b2.addActionListener(this);
		p1.add(b2);
		
		b3=new JButton("Click here to create account");
		b3.setBorderPainted(false);
		b3.setForeground(Color.WHITE);
		b3.setBackground(new java.awt.Color(0, 93, 166));
		b3.setFont(new Font("Open Sans",Font.BOLD,12));
		b3.setBounds(405,440,205,22);
		b3.addActionListener(this);
		p1.add(b3);
		this.add(p1);
	}	
		public void actionPerformed(ActionEvent ae)
		{
			String path="H:/2nd Semester/OBJECT ORIENTED PROGRAMMING 1  LAB/Final/Project-ParkWay/UserData/UserDetails.txt";
			
			if (ae.getSource()==b1)
			{
				t1.setText("");
				pass1.setText("");
				
				
				
			}else if(ae.getSource()==b2)
			{
		       username=t1.getText();
			   
			   int index1=0;
		       long lines = 0;
				
				int index2=0;
			//	username=t1.getText();
			   
				boolean usernameFlag=false;
				boolean passwordFlag=false;
				
				//READING HOW MANY LINE HAS IN  A FILE:
				

		try {
            BufferedReader reader = new BufferedReader(new FileReader(path));
            //int lines = 0;
            while (reader.readLine() != null) lines++;
            reader.close();
           // System.out.println("Number of lines: " + lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
////////////////////////////////////////////SHANTO//////////////////////////////////////////END OF READING LINE NUMBER				
				
				
						
		
			try{
	                  	File F1=new File(path);
	
	                   	Scanner input=new Scanner(F1);
						
						for (int i=1;i<=lines;i++)
						{

							 String x=input.nextLine();
							 String uname="username:"+t1.getText();
							 
							 String pname="password:"+pass1.getText();
			                 if (x.equals(uname))
				              {
								usernameFlag=true;
								
                                index1=i;
                                LineNumber=i;  
								
							  }  
							  if (x.equals(pname))
				              {
								passwordFlag=true;
                                index2=i; 	
								LineNumber2=i;
								password1=pname;
								
							  } 
							  if(index2!=0&&(index2==i-1)){
								  Address=x;
								  //index2++;
							  }
							  if (index2!=0&&(index2+1==i-1))
							  {
								  Birthdate=x;
								
							  }
							  					  
							  
		                  
						}
		                
		                
		            }catch(Exception e)
				    {
						
					}
				
				        if (usernameFlag==true&&passwordFlag==true&&index1==(index2-1))
				            {
					                l3.setText("Login Successfull!");
					                l3.setForeground(Color.green);
					                Home H1=new Home();

				                    H1.setVisible(true);
					                this.setVisible(false);
				            }
		
				else{
					l3.setText("Login Unsuccessfull!!");
				}
			}else if(ae.getSource()==b3)
			{
				RegisterPage RP1= new RegisterPage();
				this.setVisible(false);
				RP1.setVisible(true);
			}
		}
		
		
		
		
		public void CreateUser(String FirstName,String LastName,String Birthdate,String Address,String username,String password)
		{
			this.FirstName=FirstName;
			this.LastName=LastName;
			this.Birthdate=Birthdate;
			this.Address=Address;
			this.username=username;
			this.password=password;
					
					 //CREATING FOLDER.
			File Data=new File("H:/2nd Semester/OBJECT ORIENTED PROGRAMMING 1  LAB/Final/Project-ParkWay/UserData");
			Data.mkdir();
			
			//CREATING FILE
			String path=Data.getAbsolutePath();
			File Data1=new File(path+"/UserDetails.txt");
			try{
				Data1.createNewFile();
			}catch(Exception e){
				
			}	
			
			//WRITING INTO FILE
			try{
				FileWriter obj=new FileWriter(path+"/UserDetails.txt",true);
				obj.write("\nFirstName:"+this.FirstName+"\nLastName:"+this.LastName+"\nusername:"+this.username+"\npassword:"+this.password+"\nBirthdate:"+this.Birthdate+"\nAddress:"+this.Address+"\n\n");
			    obj.close();
			}catch(Exception e)
			{
				
			}
					
					

			
			
			
			
			
		}
		public static  String getUsername()
		{
			return username;
		}
		public static String getPassword()
		{
			return password1;
		}
		public static  String getBirthdate()
		{
			return Birthdate;
		}
	   
	   public static  String getAddress()
		{
			return Address;
		}
		
		public static int getUserLineNo()
		{
			return LineNumber;
		}
		public static int getPassLineNo()
		{
			return LineNumber2;
		}
		
		
	
	

		
	
	
	
}
 