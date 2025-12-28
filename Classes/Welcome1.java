package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Welcome1 extends JFrame
{
	JPanel panel;
	Welcome1()
	{
		super("ParkWay");
		setSize(1200,700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false); 
		
		
		panel = new JPanel(null) {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon image = new ImageIcon(".\\Picture\\Parking1.jpg");
                g.drawImage(image.getImage(), 0, 0, null);
            }
        };

        
        
		//login
		JButton login=new JButton();
		ImageIcon log=new ImageIcon(".\\Picture\\loginButton.png");
		login.setIcon(log);
		login.setBounds(500,250,200,100);
		login.setBackground(Color.WHITE);
		login.setContentAreaFilled(false);
		login.setBorderPainted(false);
		panel.add(login);
		
		login.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				LoginForm l=new LoginForm();
				dispose();
				l.setVisible(true);
			}
		});
		
		//signUP
		JButton signup=new JButton();
		ImageIcon sign=new ImageIcon(".\\Picture\\signupButton.png");
		signup.setIcon(sign);
		signup.setBounds(500,350,200,100);
		signup.setBackground(Color.WHITE);
		signup.setContentAreaFilled(false);
		signup.setBorderPainted(false);
		panel.add(signup);
		
		signup.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				RegisterPage r=new RegisterPage();
				dispose();
				r.setVisible(true);
			}
		});
		
		this.add(panel);
		
		
	}

}