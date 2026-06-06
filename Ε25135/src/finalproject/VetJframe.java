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
	    private JTextField txtType;       // π.χ. "Vaccination" ή "Surgery"
	    private JTextField txtDescription;// π.χ. "Prevention" ή "Routine checkup"
	    private JTextField txtName;        // π.χ. "Rabies vaccine" ή "Sterilization"
	    private JLabel lblSelectedAnimal;
	    private Animal selectedAnimal = null;

	    public VetJframe() {
	        setTitle("Medical file");
	        setSize(850, 500);
	        setLocationRelativeTo(null); // Κεντράρισμα στην οθόνη
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        getContentPane().setLayout(new BorderLayout(10, 10));

	        // --- 1. ΠΑΝΩ ΜΕΡΟΣ: Τίτλος και Κουμπί Επιστροφής ---
	        JPanel topPanel = new JPanel(new BorderLayout());
	        topPanel.setBackground(new Color(70, 130, 180));
	        JLabel lblTitle = new JLabel("Medical File Management", JLabel.LEFT);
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
	        // 5 γραμμές, 1 στήλη, και 10 pixels κενό ανάμεσα στα στοιχεία
	        JPanel rightPanel = new JPanel(new GridLayout(5, 1, 0, 10)); 
	        rightPanel.setBorder(BorderFactory.createTitledBorder("Add medical entry"));
	        rightPanel.setPreferredSize(new Dimension(350, 400));

	        // 1η Γραμμή: Ένδειξη επιλεγμένου ζώου
	        lblSelectedAnimal = new JLabel("Select an animal");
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
	        JButton btnAddEntry = new JButton("Registered to medical history");
	        btnAddEntry.setBackground(new Color(46, 139, 87));
	        btnAddEntry.setForeground(Color.WHITE);
	        rightPanel.add(btnAddEntry);

	        getContentPane().add(rightPanel, BorderLayout.EAST);
	        
	        // ==========================================
	        //               LISTENERS (ΕΝΕΡΓΕΙΕΣ)
	        // ==========================================

	        // Listener 1: Όταν ο κτηνίατρος κάνει κλικ πάνω σε μια γραμμή του πίνακα
	        tableAnimals.getSelectionModel().addListSelectionListener(e -> {
	            int selectedRow = tableAnimals.getSelectedRow();
	            if (selectedRow != -1) {
	                // Παίρνουμε το ID του ζώου από την πρώτη στήλη (στήλη 0)
	                int animalId = (int) tableAnimals.getValueAt(selectedRow, 0);
	                
	                // Ψάχνουμε το ζώο στη λίστα του καταφυγίου με βάση το ID
	                for (Animal a : Main.myShelter.getAnimallist()) {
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

	                
	                Vet currentVet = null;
	                for (User u : Main.myShelter.getUserlist()) {
	                    if (u instanceof Vet) {
	                        currentVet = (Vet) u;
	                        break;
	                    }
	                }

	                // Πολυμορφική δημιουργία αντικειμένου ανάλογα με το τι έγραψε ο κτηνίατρος
	                if (type.equalsIgnoreCase("Vaccination")) {
	                    Vaccination newVac = new Vaccination(new Date(), desc, currentVet, name);
	                    selectedAnimal.getMedicalrecord().addEntry(newVac);
	                    JOptionPane.showMessageDialog(VetJframe.this, "Vaccination successfully registered " + selectedAnimal.getName() + "!");
	                } else if (type.equalsIgnoreCase("Surgery")) {
	                    Surgery newSurg = new Surgery(new Date(), desc, currentVet, name);
	                    selectedAnimal.getMedicalrecord().addEntry(newSurg);
	                    JOptionPane.showMessageDialog(VetJframe.this, "Surgery successfully registered " + selectedAnimal.getName() + "!");
	                } else {
	                    JOptionPane.showMessageDialog(VetJframe.this, "Please enter Vaccinaion or Surgery", "Wrong entry type", JOptionPane.ERROR_MESSAGE);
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
	                // Ανοίγει ξανά την αρχική οθόνη επιλογής ρόλων
	                MainJFrame mainScreen = new MainJFrame();
	                mainScreen.setVisible(true);
	                // Κλείνει το τρέχον παράθυρο του κτηνιάτρου
	                dispose();
	            }
	        });
	    }

	    // Μέθοδος που γεμίζει ή ανανεώνει τον πίνακα με τα τρέχοντα ζώα
	    private void refreshTable() {
	        tableModel.setRowCount(0); // Καθαρίζουμε τον πίνακα
	        ArrayList<Animal> animals = Main.myShelter.getAnimallist();
	        for (Animal a : animals) {
	            Object[] rowData = {a.getId(), a.getName(), a.getAnimaltype(), a.getAge()};
	            tableModel.addRow(rowData);
	            
	         // Μέσα στον Constructor, κάτω από τον προηγούμενο listener:
	            btnAddEntry.addActionListener(new ActionListener() {
	                @Override
	                public void actionPerformed(ActionEvent e) {
	                    // 1. Έλεγχος αν επιλέχθηκε ζώο
	                    if (selectedAnimal == null) {
	                        JOptionPane.showMessageDialog(VetJFrame.this, "Παρακαλώ επιλέξτε πρώτα ένα ζώο από τον πίνακα!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
	                        return;
	                    }

	                    // 2. Ανάγνωση των πεδίων
	                    String type = txtType.getText().trim();
	                    String name = txtName.getText().trim();
	                    String desc = txtDescription.getText().trim();

	                    if (type.isEmpty() || name.isEmpty() || desc.isEmpty()) {
	                        JOptionPane.showMessageDialog(VetJFrame.this, "Παρακαλώ συμπληρώστε όλα τα πεδία!", "Προειδοποίηση", JOptionPane.WARNING_MESSAGE);
	                        return;
	                    }

	                    // 3. Εύρεση του πρώτου Vet στη λίστα χρηστών για να τον δηλώσουμε ως υπεύθυνο
	                    Vet currentVet = null;
	                    for (User u : Main.myShelter.getUserlist()) {
	                        if (u instanceof Vet) {
	                            currentVet = (Vet) u;
	                            break;
	                        }
	                    }

	                   
	                    if (type.equalsIgnoreCase("Vaccination")) {
	                        Vaccination newVac = new Vaccination(new java.util.Date(), desc, currentVet, name);
	                        selectedAnimal.getMedicalrecord().addEntry(newVac);
	                        JOptionPane.showMessageDialog(VetJframe.this, "Vaccination " + name + " added for " + selectedAnimal.getName() + "!");
	                    } else if (type.equalsIgnoreCase("Surgery")) {
	                        Surgery newSurg = new Surgery(new java.util.Date(), desc, currentVet, name);
	                        selectedAnimal.getMedicalrecord().addEntry(newSurg);
	                        JOptionPane.showMessageDialog(VetJframe.this, "Surgery " + name + " added for " + selectedAnimal.getName() + "!");
	                    } else {
	                        JOptionPane.showMessageDialog(VetJframe.this, "For type please enter Vaccination or Surgery", "Wrong entry type!", JOptionPane.ERROR_MESSAGE);
	                        return;
	                    }

	                    // 5. Καθαρισμός των πεδίων κειμένου για την επόμενη χρήση
	                    txtType.setText("");
	                    txtName.setText("");
	                    txtDescription.setText("");
	                }
	            });
	        }
	    }
	}
	