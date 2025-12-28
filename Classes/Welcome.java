package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Welcome extends JFrame
{
	JPanel panel;
	public Welcome()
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
                ImageIcon image = new ImageIcon(".\\Picture\\Parking.jpg");
                g.drawImage(image.getImage(), 0, 0, null);
            }
        };

        JButton button=new JButton();
		ImageIcon icon=new ImageIcon(".\\Picture\\startButton.png");
		button.setIcon(icon);
		button.setBounds(500,550,200,100);
		button.setBackground(Color.WHITE);
		button.setContentAreaFilled(false);
		button.setBorderPainted(false);
		panel.add(button);
		button.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				Welcome1 r=new Welcome1();
				dispose();
				r.setVisible(true);
			}
		});

        this.add(panel);
		
		
		
		
	}
	
	
}