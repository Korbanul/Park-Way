package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Reserve extends JFrame implements ActionListener {
    private JLabel l1, spotLabel;
    private JComboBox<String> spotComboBox;
    private JLabel dateLabel;
    private JSpinner dateSpinner;
    private JButton b1, b2, b3, b4, reserveButton, cancel;
    private JPanel panel;

    public Reserve() {
        super("Reserve");
        initializeFrame();
        this.setVisible(true);
    }

    private void initializeFrame() {
        this.setSize(1200, 700);
        this.setLocationRelativeTo(null);
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel= new JPanel(null) {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon image = new ImageIcon(".\\Picture\\Bg.jpeg");
                g.drawImage(image.getImage(), 0, 0, null);
            }
        };
        this.add(panel);

        Font customFont = new Font("Uber Move", Font.BOLD, 30);
		
		l1=new JLabel("Parking Reservation");
		l1.setFont(customFont);
		l1.setForeground(new java.awt.Color(128,128,128));
		l1.setBounds(250,50,700,70);
		

        spotLabel = new JLabel("Select Parking Spot:");
        spotLabel.setForeground(Color.WHITE);
        spotLabel.setBounds(100, 200, 700, 35);
        spotLabel.setFont(customFont);

        spotComboBox = new JComboBox<>(new String[]{"Dhaka", "Chattogram", "Sylhet", "Rangpur", "Khulna", "Barishal", "Rajshahi"});
        spotComboBox.setBounds(450, 200, 200, 30);

        dateLabel = new JLabel("Select Date and Time:");
        dateLabel.setForeground(Color.WHITE);
        dateLabel.setBounds(100, 350, 700, 35);
        dateLabel.setFont(customFont);

        dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setBounds(450, 350, 200, 30);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy hh:mm a");
        dateSpinner.setEditor(dateEditor);

        reserveButton = new JButton("Reserve");
        reserveButton.setBounds(500, 450, 100, 30);
		reserveButton.setBackground(new java.awt.Color(147, 233, 190));
        reserveButton.addActionListener(this);
		
		cancel = new JButton("Cancel");
        cancel.setBounds(250, 450, 100, 30);
		cancel.setForeground(Color.white);
		cancel.setBackground(new java.awt.Color(255, 36, 0));
        cancel.addActionListener(this);
		
		cancel.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton b1=new JButton();
		ImageIcon home = new ImageIcon("Home1.png");
		b1.setIcon(home);
		b1.setBounds(310,560,80,80);
		b1.setBackground(Color.decode("#ffffff"));
		b1.setContentAreaFilled(false);
		b1.setBorderPainted(false);
		panel.add(b1);
		
		b1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Home h=new Home();
				dispose();
				h.setVisible(true);
			}
		});
		
		JButton b2=new JButton();
		ImageIcon service = new ImageIcon("Service.png");
		b2.setIcon(service);
		b2.setBounds(460,560,80,80);
		b2.setBackground(Color.decode("#ffffff"));
		b2.setContentAreaFilled(false);
		b2.setBorderPainted(false);
		panel.add(b2);
		
		b2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Services s=new Services();
				dispose();
				s.setVisible(true);
			}
		});
		
		JButton b3=new JButton();
		ImageIcon account = new ImageIcon("Activity1.png");
		b3.setIcon(account);
		b3.setBounds(610,560,80,80);
		b3.setBackground(Color.decode("#ffffff"));
		b3.setContentAreaFilled(false);
		b3.setBorderPainted(false);
		panel.add(b3);
		
		b3.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Activity a=new Activity();
				dispose();
				a.setVisible(true);
			}
		});
		
		
		JButton b4=new JButton();
		ImageIcon activity = new ImageIcon("Account1.png");
		b4.setIcon(activity);
		b4.setBounds(760,560,80,80);
		b4.setBackground(Color.decode("#ffffff"));
		b4.setContentAreaFilled(false);
		b4.setBorderPainted(false);
		panel.add(b4);
		
		b4.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				Account a=new Account();
				dispose();
				a.setVisible(true);
			}
		});

        panel.add(spotLabel);
        panel.add(spotComboBox);
        panel.add(dateLabel);
        panel.add(dateSpinner);
        panel.add(reserveButton);
		panel.add(cancel);
		panel.add(l1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == reserveButton) {
            String selectedSpot = (String) spotComboBox.getSelectedItem();
            Date selectedDate = (Date) dateSpinner.getValue();

            // Perform reservation logic here
            // ...

            JOptionPane.showMessageDialog(this, "Parking spot : " + selectedSpot + " \n Reserved on : " + selectedDate);
        }
    }

   /* public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Reserve());
    }*/
}
