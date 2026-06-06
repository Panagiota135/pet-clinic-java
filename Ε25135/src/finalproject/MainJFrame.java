package finalproject;

import java.awt.BorderLayout;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class MainJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel JPanelCenter;
	private Shelter shelter;
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainJFrame frame = new MainJFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainJFrame() {
		this.shelter=Main.getMyShelter();
		setTitle("MainWindow");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		JPanelCenter = new JPanel();
		JPanelCenter.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(JPanelCenter);
		JPanelCenter.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 85));
		
		JButton btnShelterStaff = new JButton("ShelterStaff");
		JPanelCenter.add(btnShelterStaff);
		
		
		JButton btnVet = new JButton("Vet");
		JPanelCenter.add(btnVet);
		
		btnVet.addActionListener(new ActionListener() {
		    
		   
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        
		       
		        System.out.println("Loading");
		        
		        VetJframe vetWindow = new VetJframe();
		        vetWindow.setVisible(true);
		        dispose(); 
		        
		    } 
		}); 
		
		JButton btnAdopter = new JButton("Adopter");
		JPanelCenter.add(btnAdopter);
		
		JPanel panel = new JPanel();
		JPanelCenter.add(panel);

	}
}
	
	
