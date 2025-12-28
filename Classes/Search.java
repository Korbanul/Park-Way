package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.*;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;

public class Search extends JFrame{
	
	public static String Area,Address;
	
	public float total=0;
	public float Rate=0;
	JLabel l1,l2,l3,l4,l5,l6;
	JButton b5;
	JTextField t1;
	public Search()
	{
		super("ParkWay");
		this.setSize(1200,700);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setLocationRelativeTo(null);
		
		JPanel p = new JPanel(null) {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon image = new ImageIcon(".\\Picture\\Bg.jpeg");
                g.drawImage(image.getImage(), 0, 0, null);
            }
        };
		
		this.add(p);
		
		
		
		JButton b1=new JButton();
		ImageIcon home = new ImageIcon(".\\Picture\\Home1.png");
		b1.setIcon(home);
		b1.setBounds(310,560,80,80);
		b1.setBackground(Color.decode("#ffffff"));
		b1.setContentAreaFilled(false);
		b1.setBorderPainted(false);
		p.add(b1);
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
		p.add(b2);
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
		p.add(b3);
		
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
		p.add(b4);
		
		b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Account a=new Account();
				dispose();
				a.setVisible(true);
			}
		});
		
	
		

		
		
		l1=new JLabel("Select a location");
		l1.setBounds(500,50,300,50);
		l1.setFont(new Font("Uber Move",Font.BOLD,24));
		l1.setForeground(new java.awt.Color(203, 203, 203));		
		p.add(l1);
		
		
		String[] locations={"no area", "Bashundhara", "Gulshan", "Khilgaon", "Banani"};
		
		JComboBox<String> dropdown=new JComboBox<>(locations);
		dropdown.setSelectedIndex(0);
		
		dropdown.setBounds(500,120,200,30);
		p.add(dropdown);
		
		
		JLabel l2=new JLabel();
		l2.setBounds(500,270,400,30);
		l2.setForeground(Color.white);
		l2.setFont(new Font("Uber Move",Font.BOLD,18));
		l2.setForeground(new java.awt.Color(203, 203, 203));		
		p.add(l2);
		
		JLabel l3=new JLabel();
		l3.setBounds(500,300,400,30);
		l3.setForeground(Color.white);
		l3.setFont(new Font("Uber Move",Font.BOLD,14));
		l3.setForeground(new java.awt.Color(203, 203, 203));		
		p.add(l3);
		
		JLabel l4=new JLabel();
		l4.setBounds(500,330,200,30);
		l4.setForeground(Color.white);
		l4.setFont(new Font("Uber Move",Font.BOLD,16));
		l4.setForeground(new java.awt.Color(203, 203, 203));		
		p.add(l4);
		
		JLabel l5=new JLabel("Time: ");
		l5.setBounds(500,360,100,30);
		l5.setFont(new Font("Uber Move",Font.BOLD,16));
		l5.setForeground(Color.white);
		l5.setForeground(new java.awt.Color(203, 203, 203));
		l5.setVisible(false);
		p.add(l5);
		
		String[] time={"1", "2", "3", "4", "5"};
		
		JComboBox<String> dp=new JComboBox<>(time);
		dp.setSelectedIndex(0);
		
		dp.setBounds(550,360,60,30);
		dp.setVisible(false);
		p.add(dp);
		
		JButton book=new JButton("Book");
		book.setBounds(500,450,80,20);
		book.setFont(new Font("Uber Move",Font.BOLD,18));
		p.add(book);
		book.setVisible(false);
		
		book.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Payment a=new Payment();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		
		
		
		
		
		dropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the selected item
                String selected = (String) dropdown.getSelectedItem();
                
                // Perform the mouse action based on the selected item
                if (selected.equals("Bashundhara")) {
					Area="Bashundhara";
				   Address="Plot#15, Block-B, Dhaka-1229";
				   Rate=60;
                   l2.setText("Bashundhara");
                   l3.setText("Plot#15, Block-B, Dhaka-1229");
                   l4.setText("Rate: 60 TK/Hour");
				   book.setVisible(true);
				   l5.setVisible(true);
				   dp.setVisible(true);
				   
                } 
				else if (selected.equals("Khilgaon")) {
                   Area="Khilgaon";
				   Address="House-433, Block-C, Road-33, Dhaka-1219";
				   Rate=50;
				   l2.setText("Khilgaon");
                   l3.setText("House-433, Block-C, Road-33, Dhaka-1219");
                   l4.setText("Rate: 50 TK/Hour");
				   book.setVisible(true);
				   l5.setVisible(true);
				   dp.setVisible(true);
				 
                }
				else if (selected.equals("Gulshan")) {
					Area="Gulshan";
					Address="210/B Tejgaon - Gulshan Link Road Dhaka- 1208";
					Rate=70;
                   l2.setText("Gulshan");				  
                   l3.setText("210/B Tejgaon - Gulshan Link Road Dhaka- 1208");				    
                   l4.setText("Rate: 70 TK/Hour");				   
				   book.setVisible(true);
				   l5.setVisible(true);
				   dp.setVisible(true);
				}
				else if (selected.equals("Banani")) {
					Area="Banani";
					Address="76b Rd No. 11, Dhaka 1212";
					Rate=70;
                   l2.setText("Banani");
                   l3.setText("76b Rd No. 11, Dhaka 1212");
				   
				   l4.setText("Rate: 70 TK/Hour");
				   book.setVisible(true);
				   l5.setVisible(true);
				   dp.setVisible(true);
				   }
				   
				else{
					l2.setText("");
					l3.setText("");
					l4.setText("");
					book.setVisible(false);
					l5.setVisible(false);
					dp.setVisible(false);
				}
				
        }
		
		
		});

		
		
		
		
		
		
		dp.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					String selected = (String) dp.getSelectedItem();
			
					if (selected.equals("1")) {
						total = 1 * Rate;
					} else if (selected.equals("2")) {
						total = 2 * Rate;
					} else if (selected.equals("3")) {
						total = 3 * Rate;
					} else if (selected.equals("4")) {
						total = 4 * Rate;
					} else if (selected.equals("5")) {
						total = 5 * Rate;
					}
			
					if (l6 != null) {
						p.remove(l6);
					}
			
					l6 = new JLabel("Total Amount: " + Float.toString(total) + " TK");
					l6.setBounds(500, 390, 200, 30);
					l6.setForeground(Color.white);
					l6.setFont(new Font("Uber Move", Font.BOLD, 16));
					l6.setForeground(new java.awt.Color(203, 203, 203));
					p.add(l6);

					p.revalidate();
								p.repaint();
				}
			});
		
		
		
	}
	
	
	
	
	
	public static void main(String[]args)
	{
		Search s=new Search();
		s.setVisible(true);
	}
}