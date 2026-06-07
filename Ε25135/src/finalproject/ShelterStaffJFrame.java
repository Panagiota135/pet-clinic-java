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
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.FlowLayout;
import java.util.Random;

public class ShelterStaffJFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textFieldName;
    private JTextField textFieldAge;
    private JTable tableApplications;
    private JTable tableAllAnimals;
    
    // Πεδία για τη διατήρηση των αντικειμένων δεδομένων
    private Shelter shelter;
    private ShelterStaff currentUser;
    private JComboBox<AnimalType> comboBoxType;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    // Default κλήση για το WindowBuilder
                    ShelterStaffJFrame frame = new ShelterStaffJFrame(null, null);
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
    // ΔΙΟΡΘΩΘΗΚΕ: Ο constructor δέχεται πλέον τις απαραίτητες παραμέτρους
    public ShelterStaffJFrame(Shelter shelter, ShelterStaff currentUser) {
        this.shelter = shelter;
        this.currentUser = currentUser;

        setTitle("Shelter Staff Window");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 550, 400); // Αυξήθηκαν οι διαστάσεις για να χωράνε τα κουμπιά
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));
        
        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        contentPane.add(tabbedPane, BorderLayout.CENTER);
        
        // --- TAB 1: MANAGE APPLICATIONS ---
        JPanel managePanel = new JPanel();
        managePanel.setLayout(new BorderLayout(0, 0));
        tabbedPane.addTab("Manage Applications", null, managePanel, null);
        
        JScrollPane scrollPaneApps = new JScrollPane();
        managePanel.add(scrollPaneApps, BorderLayout.CENTER);
        
        tableApplications = new JTable();
        tableApplications.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {"Index", "Adopter Username", "Animal Name", "Status"}
        ));
        scrollPaneApps.setViewportView(tableApplications);
        
        // Πάνελ για τα κουμπιά έγκρισης/απόρριψης αιτήσεων
        JPanel panelAppButtons = new JPanel();
        panelAppButtons.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        managePanel.add(panelAppButtons, BorderLayout.SOUTH);
        
        JButton btnApprove = new JButton("Approve");
        panelAppButtons.add(btnApprove);
        
        JButton btnReject = new JButton("Reject");
        panelAppButtons.add(btnReject);

        // --- TAB 2: ADD NEW ANIMAL ---
        JPanel addPanel = new JPanel();
        addPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
        tabbedPane.addTab("Add New Animal", null, addPanel, null);
        
        JLabel namelabel = new JLabel("Name:");
        addPanel.add(namelabel);
        
        textFieldName = new JTextField();
        addPanel.add(textFieldName);
        textFieldName.setColumns(10);
        
        JLabel agelabel = new JLabel("Age:");
        addPanel.add(agelabel);
        
        textFieldAge = new JTextField();
        addPanel.add(textFieldAge);
        textFieldAge.setColumns(5);
        
        JLabel typelabel = new JLabel("Type:");
        addPanel.add(typelabel);
        
        comboBoxType = new JComboBox<>();
        comboBoxType.setModel(new DefaultComboBoxModel<>(AnimalType.values()));
        addPanel.add(comboBoxType);
        
        JButton btnAddAnimal = new JButton("Add Animal");
        addPanel.add(btnAddAnimal);
        
        // --- TAB 3: ALL ANIMALS ---
        JPanel panelAllAnimalsContainer = new JPanel();
        tabbedPane.addTab("All Animals", null, panelAllAnimalsContainer, null);
        panelAllAnimalsContainer.setLayout(new BorderLayout(0, 0));
        
        JScrollPane jscrollPaneAllAnimals = new JScrollPane();
        panelAllAnimalsContainer.add(jscrollPaneAllAnimals, BorderLayout.CENTER);
        
        tableAllAnimals = new JTable();
        tableAllAnimals.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {"ID", "Name", "Type", "Age"}
        ));
        jscrollPaneAllAnimals.setViewportView(tableAllAnimals);
        
        // ==========================================
        //             LISTENERS & ACTIONS
        // ==========================================
        
        // Listener για την Προσθήκη Ζώου
        btnAddAnimal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = textFieldName.getText().trim();
                    String ageText = textFieldAge.getText().trim();
                    AnimalType type = (AnimalType) comboBoxType.getSelectedItem();
                    
                    if (name.isEmpty() || ageText.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please fill in all fields.");
                        return;
                    }
                    
                    int age = Integer.parseInt(ageText);
                    
                    // Δημιουργία τυχαίου 6ψήφιου ID (>= 100000 για να περάσει το validation)
                    int randomId = 100000 + new Random().nextInt(900000);
                    
                    Animal newAnimal = new Animal(randomId, name, type, age, "Healthy shelter animal looking for a home.");
                    shelter.addAnimal(newAnimal);
                    shelter.saveData(); // Αυτόματη αποθήκευση στο αρχείο
                    
                    // Ανανέωση του πίνακα και καθαρισμός πεδίων
                    populateAllAnimalsTable();
                    textFieldName.setText("");
                    textFieldAge.setText("");
                    JOptionPane.showMessageDialog(null, "Animal added successfully!");
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Age must be a valid number.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });
        
        // Listener για Έγκριση Αίτησης
        btnApprove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = tableApplications.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select an application first.");
                    return;
                }
                int index = (int) tableApplications.getValueAt(selectedRow, 0);
                AdoptionApplication app = shelter.getApplicationList().get(index);
                
                shelter.approveApplication(app);
                shelter.saveData();
                
                populateApplicationsTable();
                populateAllAnimalsTable();
                JOptionPane.showMessageDialog(null, "Application APPROVED!");
            }
        });
        
        // Listener για Απόρριψη Αίτησης
        btnReject.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = tableApplications.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select an application first.");
                    return;
                }
                int index = (int) tableApplications.getValueAt(selectedRow, 0);
                AdoptionApplication app = shelter.getApplicationList().get(index);
                
                app.setStatus(ApplicationStatus.REJECTED);
                shelter.saveData();
                
                populateApplicationsTable();
                JOptionPane.showMessageDialog(null, "Application REJECTED.");
            }
        });

        // Αρχικό γέμισμα των πινάκων κατά την εκκίνηση του παραθύρου
        populateAllAnimalsTable();
        populateApplicationsTable();
    }

    // Μέθοδος για το γέμισμα του πίνακα όλων των ζώων
    public void populateAllAnimalsTable() {
        if (shelter == null) return;
        
        DefaultTableModel model = (DefaultTableModel) tableAllAnimals.getModel();
        model.setRowCount(0); 
        
        for (Animal animal : shelter.getAnimalList()) { // Διορθώθηκε σε camelCase
            Object[] rowData = {
                animal.getId(),
                animal.getName(),
                animal.getAnimalType(), // Διορθώθηκε σε camelCase
                animal.getAge()
            };
            model.addRow(rowData); 
        }
    }
    
    // Μέθοδος για το γέμισμα του πίνακα των αιτήσεων
    public void populateApplicationsTable() {
        if (shelter == null) return;
        
        DefaultTableModel model = (DefaultTableModel) tableApplications.getModel();
        model.setRowCount(0);
        
        int index = 0;
        for (AdoptionApplication app : shelter.getApplicationList()) {
            Object[] rowData = {
                index,
                app.getAdopter().getUsername(),
                app.getAnimal().getName(),
                app.getStatus()
            };
            model.addRow(rowData);
            index++;
        }
    }
}

