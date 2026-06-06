package finalproject;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;

public class ShelterStaffJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTable tableanimals;
	private JTable tableallanimals;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ShelterStaffJFrame frame = new ShelterStaffJFrame();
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
	public ShelterStaffJFrame() {
		setTitle("Shelter Staff Window");
		setAlwaysOnTop(true);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		contentPane.add(tabbedPane);
		
		JPanel managepanel = new JPanel();
		tabbedPane.addTab("Manage Applications", null, managepanel, null);
		GridBagLayout gbl_managepanel = new GridBagLayout();
		gbl_managepanel.columnWidths = new int[]{452, 0};
		gbl_managepanel.rowHeights = new int[]{426, 0};
		gbl_managepanel.columnWeights = new double[]{0.0, Double.MIN_VALUE};
		gbl_managepanel.rowWeights = new double[]{0.0, Double.MIN_VALUE};
		managepanel.setLayout(gbl_managepanel);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		GridBagConstraints gbc_scrollPane_1 = new GridBagConstraints();
		gbc_scrollPane_1.anchor = GridBagConstraints.NORTHWEST;
		gbc_scrollPane_1.gridx = 0;
		gbc_scrollPane_1.gridy = 0;
		managepanel.add(scrollPane_1, gbc_scrollPane_1);
		
		tableanimals = new JTable();
		tableanimals.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Application ID", "Adopter Name", "Animal Name", "Application Status"
			}
		));
		scrollPane_1.setViewportView(tableanimals);
		
		JPanel addpanel = new JPanel();
		tabbedPane.addTab("Add New Animal", null, addpanel, null);
		addpanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JButton btnaddanimal = new JButton("Add Animal");
		addpanel.add(btnaddanimal);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"DOG", "CAT", "BIRD"}));
		addpanel.add(comboBox);
		
		JLabel namelabel = new JLabel("Name");
		addpanel.add(namelabel);
		
		textField = new JTextField();
		addpanel.add(textField);
		textField.setColumns(10);
		
		JLabel agelabel = new JLabel("Age");
		addpanel.add(agelabel);
		
		textField_1 = new JTextField();
		addpanel.add(textField_1);
		textField_1.setColumns(10);
		
		JPanel panelAllanimals = new JPanel();
		tabbedPane.addTab("All Animals", null, panelAllanimals, null);
		panelAllanimals.setLayout(new BorderLayout(0, 0));
		
		JPanel panelallanimlas = new JPanel();
		panelAllanimals.add(panelallanimlas, BorderLayout.NORTH);
		panelallanimlas.setLayout(new BorderLayout(0, 0));
		
		JScrollPane jscrollPaneallanimals = new JScrollPane();
		panelAllanimals.add(jscrollPaneallanimals, BorderLayout.CENTER);
		
		tableallanimals = new JTable();
		tableallanimals.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID", "Name", "Type", "Age"
			}
		));
		jscrollPaneallanimals.setViewportView(tableallanimals);
		
	}
	public void populateAllAnimalsTable() {
	    DefaultTableModel model = (DefaultTableModel) tableallanimals.getModel();
	    model.setRowCount(0); 
	    
	    
	    try {
			for (Animal animal : shelter.getAnimallist()) {
			    Object[] rowData = {
			        animal.getId(),
			        animal.getName(),
			        animal.getAnimaltype(),
			        animal.getAge()
			    };
			    model.addRow(rowData); 
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	

}
