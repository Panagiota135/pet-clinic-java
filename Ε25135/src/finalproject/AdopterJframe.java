package finalproject;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;
import javax.swing.SwingConstants;
import java.awt.FlowLayout;
import javax.swing.table.DefaultTableModel;
import javax.swing.BoxLayout;
import javax.swing.JTabbedPane;

public class AdopterJframe extends JFrame {
	public AdopterJframe(Shelter shelter,Adopter currentUser) {
		this.shelter=shelter;
		this.currentUser= currentUser;
		
	}

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Shelter shelter;
	private Adopter currentUser;
	private JTable animalsTable;
	private JTable tablePets;
    
   	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdopterJframe frame = new AdopterJframe();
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
	
		
	public AdopterJframe() {
		this.shelter=shelter;
		this.currentUser=currentUser;
		setTitle("Adopter Window");
		setAlwaysOnTop(true);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		contentPane.add(tabbedPane);
		
		JPanel JPanelNorth = new JPanel();
		JPanelNorth.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JLabel lblNewLabel = new JLabel("Filter By Type");
		JPanelNorth.add(lblNewLabel);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"ALL", "DOG", "CAT", "BIRD", "RABBIT"}));
		JPanelNorth.add(comboBox);
		
		JButton btnSelect = new JButton("Select");
		JPanelNorth.add(btnSelect);
		
		JScrollPane JscrollPaneCenter = new JScrollPane();
		
		animalsTable = new JTable();
		animalsTable.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "NAME", "ANIMALTYPE", "AGE"
			}
		));
		JscrollPaneCenter.setViewportView(animalsTable);
		
		JPanel tabAvailableAnimals = new JPanel();
		tabAvailableAnimals.setLayout(new BorderLayout()); 

		
		tabAvailableAnimals.add(JPanelNorth, BorderLayout.NORTH);

		tabAvailableAnimals.add(JscrollPaneCenter, BorderLayout.CENTER);

		
		tabbedPane.addTab("Available Animals", tabAvailableAnimals);


		
		JPanel tabMyApplication = new JPanel();
		tabMyApplication.setLayout(null); 
		
		JLabel lblTitle = new JLabel("My Application");
		lblTitle.setBounds(20, 20, 250, 25);
		lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 14));
		tabMyApplication.add(lblTitle);

		
		JLabel lblAnimalName = new JLabel("Name:Loading...");
		lblAnimalName.setBounds(20, 70, 400, 20);
		tabMyApplication.add(lblAnimalName);

		JLabel lblAppStatus = new JLabel("Application Status:Loading...");
		lblAppStatus.setBounds(20, 100, 400, 20);
		tabMyApplication.add(lblAppStatus);

		
		tabbedPane.addTab("My Application", tabMyApplication);
		
		JPanel tabMyPets = new JPanel();
		tabbedPane.addTab("My Pets", null, tabMyPets, null);
		tabMyPets.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPanePets = new JScrollPane();
		tabMyPets.add(scrollPanePets, BorderLayout.CENTER);
		
		tablePets = new JTable();
		tablePets.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "Name", "Type", "Age"
			}
		));
		scrollPanePets.setViewportView(tablePets);
        populateTable();
	 }
	}
	public void populateTable() {
		DefaultTableModel model=(DefaultTableModel) animalsTable.getModel();
		model.setRowCount(0);
		String selectedType = (String) comboBox.getSelectedItem();
		for (Animal a : shelter.getAnimallist()) {
			if (selectedType.equals("ALL")|| a.getAnimaltype().toString().equals(selectedType)) {
				Object[] rowData = {
						a.getId(),
						a.getName(),
						a.getAnimaltype(),
						a.getAge()
				};
				model.addRow(rowData);
			}
			public void populateMyPetsTable() {
			    
			    DefaultTableModel model = (DefaultTableModel) tablePets.getModel();
			    model.setRowCount(0); 
			    
			    for (AdoptionApplication app : shelter.getApplicationlist()) {
			        
			       
			        if (app.getAdopter().getUsername().equals(currentUser.getUsername()) && 
			            app.getStatus().toString().equals("APPROVED")) {
			            
			            
			            Object[] rowData = {
			                app.getAnimal().getId(),
			                app.getAnimal().getName(),
			                app.getAnimal().getAnimaltype()
			            };
			            model.addRow(rowData);
			        }
			    }
			}
		}
		
	}

}




