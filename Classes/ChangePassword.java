package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
public class ChangePassword extends JFrame implements ActionListener{
	
	JPanel p1;
	JPasswordField currPass,repassField,passChField;
	JLabel  l0,l1,l2,lh;
	JButton b1,b2,b3,b4,submit;
	ChangePassword()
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
		
		lh=new JLabel("Change Password");
		lh.setFont(new Font("Open Sans",Font.BOLD,32));
		lh.setForeground(Color.white);
		lh.setBounds(480,100,290,35);
		p1.add(lh);
		
		l0=new JLabel("Current Password:");
		l0.setFont(new Font("Open Sans",Font.BOLD,15));
		l0.setForeground(Color.white);
		l0.setBounds(150,179,200,70);
		p1.add(l0);
		
		l1=new JLabel("New Password:");
		l1.setFont(new Font("Open Sans",Font.BOLD,15));
		l1.setForeground(Color.white);
		l1.setBounds(155,255,200,70);
		p1.add(l1);
		
		l2=new JLabel("Retype Password:");
		l2.setFont(new Font("Open Sans",Font.BOLD,15));
		l2.setForeground(Color.white);
		l2.setBounds(160,331,200,70);
		p1.add(l2);
		
		submit=new JButton("Submit");
		submit.setBackground(new java.awt.Color(0, 93, 166));
		submit.setForeground(Color.WHITE);
		submit.setFont(new Font("Open Sans",Font.BOLD,15));
		submit.setBounds(200,470,90,25);
		submit.addActionListener(this);
		p1.add(submit);
		
		
		currPass=new JPasswordField();
		currPass.setBounds(340,200,250,30);
		p1.add(currPass);
		
		passChField=new JPasswordField();
		passChField.setBounds(340,280,250,30);
		p1.add(passChField);
		
		repassField=new JPasswordField();
		repassField.setBounds(340,360,250,30);
		p1.add(repassField);
		
		
		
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
				String path="H:/2nd Semester/OBJECT ORIENTED PROGRAMMING 1  LAB/Final/Project-ParkWay/UserData";
			int lines=1;
		if (ae.getSource()==submit)
		 {
			 String x=LoginForm.getPassword();
			 //checking current password right or wrong
		 if (x.equals("password:"+currPass.getText())&&repassField.getText()!=null&&passChField.getText()!=null)
		 {
			 //checking new password and retypepassword same or not
			 String repass=repassField.getText();
			    if (repass.equals(passChField.getText()))
			{
					  File temp=new File(path+"/temp.txt");
				int lineno=LoginForm.getPassLineNo();
				
				try {
            BufferedReader reader = new BufferedReader(new FileReader(path+"/UserDetails.txt"));
            //int lines = 0;
			String currentline;
			FileWriter objtemp=new FileWriter(path+"/temp.txt",true);
            while ((currentline=reader.readLine()) != null) 
			{
				if (lines==lineno)
				{
					objtemp.write("password:"+passChField.getText()+"\n");					
				}else 
				{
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
			// making null or blank text field
				currPass.setText(null);
				repassField.setText(null);
				passChField.setText(null);
				JOptionPane.showMessageDialog(null,"Password Changed ","Success",-1);
		   }else{
				JOptionPane.showMessageDialog(null,"Password and Re-type password don't match!!","Alert",-1);
		  }
				
			 
		 }else{
				JOptionPane.showMessageDialog(null,"Current Password Wrong !!","Alert",-1);
		 }
				
				
			
			
		}
			
			
	 }
		
	
}