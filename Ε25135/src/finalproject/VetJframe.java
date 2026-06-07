package finalproject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Date;

public class VetJframe extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTable tableAnimals;
    private DefaultTableModel tableModel;
    private JTextField txtType;        // π.χ. "Vaccination" ή "Surgery"
    private JTextField txtDescription; // π.χ. "Prevention" ή "Routine checkup"
    private JTextField txtName;        // π.χ. "Rabies vaccine" ή "Sterilization"
    private JLabel lblSelectedAnimal;
    private Animal selectedAnimal = null;
    
    // Πεδία για τη διατήρηση των αντικειμένων 
    private Shelter shelter;
    private Vet currentVet;

   
    public VetJframe(Shelter shelter, Vet currentVet) {
        this.shelter = shelter;
        this.currentVet = currentVet;

        setTitle("Medical File Management - Logged in as: " + currentVet.getName() + " " + currentVet.getLastname());
        setSize(850, 500);
        setLocationRelativeTo(null); // Κεντράρισμα στην οθόνη
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Διορθώθηκε για να μην κρασάρει η Main
        getContentPane().setLayout(new BorderLayout(10, 10));

        // --- 1. ΠΑΝΩ ΜΕΡΟΣ: Τίτλος και Κουμπί Επιστροφής ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(70, 130, 180));
        JLabel lblTitle = new JLabel(" Medical File Management", JLabel.LEFT);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(lblTitle, BorderLayout.WEST);

        JButton btnBack = new JButton("Back");
        topPanel.add(btnBack, BorderLayout.EAST);
        getContentPane().add(topPanel, BorderLayout.NORTH);

        // --- 2. ΑΡΙΣΤΕΡΟ ΜΕΡΟΣ: Ο Πίνακας με τα Ζώα ---
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("All Animals"));

        // Στήλες πίνακα
        String[] columnNames = {"ID", "Name", "Animal Type", "Age"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Κλειδώνουμε τα κελιά για να μην τροποποιούνται κατά λάθος
            }
        };
        
        tableAnimals = new JTable(tableModel);
        tableAnimals.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tableAnimals);
        leftPanel.add(scrollPane, BorderLayout.CENTER);
        getContentPane().add(leftPanel, BorderLayout.CENTER);

        // ΦΟΡΤΩΣΗ ΔΕΔΟΜΕΝΩΝ ΣΤΟΝ ΠΙΝΑΚΑ
        refreshTable();
        
        // --- 3. ΔΕΞΙ ΜΕΡΟΣ: Φόρμα Καταχώρησης με απλό GridLayout ---
        JPanel rightPanel = new JPanel(new GridLayout(5, 1, 0, 10)); 
        rightPanel.setBorder(BorderFactory.createTitledBorder("Add medical entry"));
        rightPanel.setPreferredSize(new Dimension(350, 400));

        // 1η Γραμμή: Ένδειξη επιλεγμένου ζώου
        lblSelectedAnimal = new JLabel("Select an animal from the table");
        lblSelectedAnimal.setFont(new Font("Arial", Font.ITALIC, 12));
        lblSelectedAnimal.setForeground(Color.RED);
        rightPanel.add(lblSelectedAnimal);

        // 2η Γραμμή: Τύπος Πράξης
        JPanel row2 = new JPanel(new BorderLayout(5, 0));
        row2.add(new JLabel("Medical Entry Type:"), BorderLayout.WEST);
        txtType = new JTextField();
        row2.add(txtType, BorderLayout.CENTER);
        rightPanel.add(row2);

        // 3η Γραμμή: Όνομα Πράξης
        JPanel row3 = new JPanel(new BorderLayout(5, 0));
        row3.add(new JLabel("Name:"), BorderLayout.WEST);
        txtName = new JTextField();
        row3.add(txtName, BorderLayout.CENTER);
        rightPanel.add(row3);

        // 4η Γραμμή: Περιγραφή
        JPanel row4 = new JPanel(new BorderLayout(5, 0));
        row4.add(new JLabel("Description:"), BorderLayout.WEST);
        txtDescription = new JTextField();
        row4.add(txtDescription, BorderLayout.CENTER);
        rightPanel.add(row4);

        // 5η Γραμμή: Κουμπί
        JButton btnAddEntry = new JButton("Register to medical history");
        btnAddEntry.setBackground(new Color(46, 139, 87));
        btnAddEntry.setForeground(Color.WHITE);
        rightPanel.add(btnAddEntry);

        getContentPane().add(rightPanel, BorderLayout.EAST);
        
        // ==========================================
        //             LISTENERS (ΕΝΕΡΓΕΙΕΣ)
        // ==========================================

        // Listener 1: Όταν ο κτηνίατρος κάνει κλικ πάνω σε μια γραμμή του πίνακα
        tableAnimals.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = tableAnimals.getSelectedRow();
            if (selectedRow != -1) {
                // Παίρνουμε το ID του ζώου από την πρώτη στήλη (στήλη 0)
                int animalId = (int) tableAnimals.getValueAt(selectedRow, 0);
                
                // Ψάχνουμε το ζώο στη λίστα του καταφυγίου με βάση το ID 
                for (Animal a : shelter.getAnimalList()) {
                    if (a.getId() == animalId) {
                        selectedAnimal = a;
                        lblSelectedAnimal.setText("Selected: " + a.getName() + " (ID: " + a.getId() + ")");
                        lblSelectedAnimal.setForeground(new Color(0, 100, 0)); // Πράσινο χρώμα
                        break;
                    }
                }
            }
        });

        // Listener 2: Κουμπί Καταχώρησης Ιατρικής Πράξης
        btnAddEntry.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedAnimal == null) {
                    JOptionPane.showMessageDialog(VetJframe.this, "Please select an animal!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String type = txtType.getText().trim();
                String name = txtName.getText().trim();
                String desc = txtDescription.getText().trim();

                if (type.isEmpty() || name.isEmpty() || desc.isEmpty()) {
                    JOptionPane.showMessageDialog(VetJframe.this, "Please fill all the details", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Πολυμορφική δημιουργία αντικειμένου 
                if (type.equalsIgnoreCase("Vaccination")) {
                    Vaccination newVac = new Vaccination(new Date(), desc, currentVet, name);
                    selectedAnimal.getMedicalRecord().addEntry(newVac);
                    shelter.saveData(); // Αυτόματη αποθήκευση των νέων δεδομένων στο αρχείο
                    JOptionPane.showMessageDialog(VetJframe.this, "Vaccination successfully registered for " + selectedAnimal.getName() + "!");
                } else if (type.equalsIgnoreCase("Surgery")) {
                    Surgery newSurg = new Surgery(new Date(), desc, currentVet, name);
                    selectedAnimal.getMedicalRecord().addEntry(newSurg);
                    shelter.saveData(); // Αυτόματη αποθήκευση
                    JOptionPane.showMessageDialog(VetJframe.this, "Surgery successfully registered for " + selectedAnimal.getName() + "!");
                } else {
                    JOptionPane.showMessageDialog(VetJframe.this, "Please enter 'Vaccination' or 'Surgery'", "Wrong entry type", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Καθαρισμός φορμών μετά την επιτυχή εισαγωγή
                txtType.setText("");
                txtName.setText("");
                txtDescription.setText("");
            }
        });

        // Listener 3: Κουμπί "Πίσω"
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainJFrame mainScreen = new MainJFrame();
                mainScreen.setVisible(true);
                dispose(); // Κλείνει το τρέχον παράθυρο
            }
        });
    }

    // Μέθοδος που γεμίζει ή ανανεώνει τον πίνακα με τα τρέχοντα ζώα (Διορθώθηκε σε camelCase)
    private void refreshTable() {
        if (shelter == null) return;
        
        tableModel.setRowCount(0); // Καθαρίζουμε τον πίνακα
        ArrayList<Animal> animals = shelter.getAnimalList(); 
        for (Animal a : animals) {
            Object[] rowData = {a.getId(), a.getName(), a.getAnimalType(), a.getAge()};
            tableModel.addRow(rowData);
        }
    }
}
