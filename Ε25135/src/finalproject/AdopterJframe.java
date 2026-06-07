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
import java.awt.FlowLayout;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTabbedPane;


public class AdopterJframe extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private Shelter shelter;
    private Adopter currentUser;
    private JTable animalsTable;
    private JTable tablePets;
    private JComboBox<String> ComboBox;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    
                    AdopterJframe frame = new AdopterJframe(null, null);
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
    public AdopterJframe(Shelter shelter, Adopter currentUser) {
        this.shelter = shelter;
        this.currentUser = currentUser;

        setTitle("Adopter Window");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 500, 400); 
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0)); 

        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        contentPane.add(tabbedPane, BorderLayout.CENTER);

        // --- TAB 1: AVAILABLE ANIMALS ---
        JPanel tabAvailableAnimals = new JPanel();
        tabAvailableAnimals.setLayout(new BorderLayout()); 

        JPanel jPanelNorth = new JPanel();
        jPanelNorth.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

        JLabel lblNewLabel = new JLabel("Filter By Type");
        jPanelNorth.add(lblNewLabel);

        ComboBox = new JComboBox<>();
        ComboBox.setModel(new DefaultComboBoxModel<>(new String[] {"ALL", "DOG", "CAT", "RABBIT", "BIRD"})); 
        jPanelNorth.add(ComboBox);

        JButton btnSelect = new JButton("Select");
        jPanelNorth.add(btnSelect);
        
        btnSelect.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                populateTable(); 
            }
        });

        JScrollPane jscrollPaneCenter = new JScrollPane();
        animalsTable = new JTable();
        animalsTable.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {"ID", "NAME", "ANIMAL TYPE", "AGE"}
        ));
        jscrollPaneCenter.setViewportView(animalsTable);

        tabAvailableAnimals.add(jPanelNorth, BorderLayout.NORTH);
        tabAvailableAnimals.add(jscrollPaneCenter, BorderLayout.CENTER);
        tabbedPane.addTab("Available Animals", tabAvailableAnimals);

        // --- TAB 2: MY APPLICATION ---
        JPanel tabMyApplication = new JPanel();
        tabMyApplication.setLayout(null); 
        
        JLabel lblTitle = new JLabel("My Application");
        lblTitle.setBounds(20, 20, 250, 25);
        lblTitle.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 14));
        tabMyApplication.add(lblTitle);

        JLabel lblAnimalName = new JLabel("Name: Loading...");
        lblAnimalName.setBounds(20, 70, 400, 20);
        tabMyApplication.add(lblAnimalName);

        JLabel lblAppStatus = new JLabel("Application Status: Loading...");
        lblAppStatus.setBounds(20, 100, 400, 20);
        tabMyApplication.add(lblAppStatus);

        tabbedPane.addTab("My Application", tabMyApplication);

        // --- TAB 3: MY PETS ---
        JPanel tabMyPets = new JPanel();
        tabMyPets.setLayout(new BorderLayout(0, 0));
        
        JScrollPane scrollPanePets = new JScrollPane();
        tabMyPets.add(scrollPanePets, BorderLayout.CENTER);
        
        tablePets = new JTable();
        tablePets.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {"ID", "Name", "Type", "Age"}
        ));
        scrollPanePets.setViewportView(tablePets);
        tabbedPane.addTab("My Pets", tabMyPets);

        // Γέμισμα των πινάκων κατά το άνοιγμα
        populateTable();
        populateMyPetsTable();
        updateApplicationTab(lblAnimalName, lblAppStatus);
    }

    public void populateTable() {
        if (shelter == null) return;

        DefaultTableModel model = (DefaultTableModel) animalsTable.getModel();
        model.setRowCount(0);
        String selectedType = (String) ComboBox.getSelectedItem();

        for (Animal a : shelter.getAnimalList()) {
            if (selectedType.equals("ALL") || a.getAnimalType().toString().equals(selectedType)) {
                Object[] rowData = {
                    a.getId(),
                    a.getName(),
                    a.getAnimalType(),
                    a.getAge()
                };
                model.addRow(rowData);
            }
        }
    }

    public void populateMyPetsTable() {
        if (shelter == null || currentUser == null) return;

        DefaultTableModel model = (DefaultTableModel) tablePets.getModel();
        model.setRowCount(0); 

        for (AdoptionApplication app : shelter.getApplicationList()) {
            if (app.getAdopter().getUsername().equals(currentUser.getUsername()) && 
                app.getStatus() == ApplicationStatus.APPROVED) {
                
                Object[] rowData = {
                    app.getAnimal().getId(),
                    app.getAnimal().getName(),
                    app.getAnimal().getAnimalType(),
                    app.getAnimal().getAge()
                };
                model.addRow(rowData);
            }
        }
    }

    private void updateApplicationTab(JLabel lblAnimalName, JLabel lblAppStatus) {
        if (shelter == null || currentUser == null) return;

        for (AdoptionApplication app : shelter.getApplicationList()) {
            if (app.getAdopter().getUsername().equals(currentUser.getUsername())) {
                lblAnimalName.setText("Animal Name: " + app.getAnimal().getName());
                lblAppStatus.setText("Application Status: " + app.getStatus());
                return;
            }
        }
        lblAnimalName.setText("No active applications found.");
        lblAppStatus.setText("Status: N/A");
    }
}




