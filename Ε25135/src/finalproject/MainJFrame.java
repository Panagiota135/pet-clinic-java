package finalproject;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class MainJFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel JPanelCenter;
    private Shelter shelter;

    /**
     * Launch the application.
     */
    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                  
                    if (Main.getMyShelter() == null) {
                        Main.setMyShelter(Shelter.loadData());
                    }
                    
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
        // Παίρνουμε το τρέχον καταφύγιο από τη Main κλάση
        this.shelter = Main.getShelter();
        
        setTitle("Pet Adoption Platform - Selection Screen");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setBounds(100, 100, 500, 350);
        setLocationRelativeTo(null); // Κεντράρισμα στην οθόνη
        
        JPanelCenter = new JPanel();
        JPanelCenter.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(JPanelCenter);
        JPanelCenter.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 40));
        
        // Προσθήκη ενός φιλόξενου τίτλου στην οθόνη
        JLabel lblWelcome = new JLabel("Welcome to Frodida Shelter! Please select your role:", JLabel.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 14));
        JPanelCenter.add(lblWelcome);
        
        // Δημιουργία Κουμπιών
        JButton btnShelterStaff = new JButton("Shelter Staf");
        btnShelterStaff.setFont(new Font("Arial", Font.PLAIN, 13));
        JPanelCenter.add(btnShelterStaff);
        
        JButton btnVet = new JButton("Vet");
        btnVet.setFont(new Font("Arial", Font.PLAIN, 13));
        JPanelCenter.add(btnVet);
        
        JButton btnAdopter = new JButton("Adopter");
        btnAdopter.setFont(new Font("Arial", Font.PLAIN, 13));
        JPanelCenter.add(btnAdopter);
        
        // ==========================================
        //             LISTENERS & ACTIONS
        // ==========================================
        
        // 1. ACTION LISTENER ΓΙΑ ΤΟ ΠΡΟΣΩΠΙΚΟ (Shelter Staff)
        btnShelterStaff.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Loading Shelter Staff Window...");
                
                // Αναζήτηση για έναν έγκυρο ShelterStaff χρήστη μέσα στη λίστα 
                ShelterStaff staffUser = null;
                for (User u : shelter.getUserList()) {
                    if (u instanceof ShelterStaff) {
                        staffUser = (ShelterStaff) u;
                        break;
                    }
                }
                
                if (staffUser != null) {
                    ShelterStaffJFrame staffWindow = new ShelterStaffJFrame(shelter, staffUser);
                    staffWindow.setLocationRelativeTo(null);
                    staffWindow.setVisible(true);
                    dispose(); // Κλείνει το αρχικό μενού
                } else {
                    JOptionPane.showMessageDialog(null, "Error: No registered Shelter Staff found in database.");
                }
            }
        }); 
        
        // 2. ACTION LISTENER ΓΙΑ ΤΟΝ ΚΤΗΝΙΑΤΡΟ (Vet)
        btnVet.addActionListener(new ActionListener() {    
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Loading Vet Window...");
                
                // Αναζήτηση για έναν έγκυρο Vet χρήστη μέσα στη λίστα 
                Vet vetUser = null;
                for (User u : shelter.getUserList()) {
                    if (u instanceof Vet) {
                        vetUser = (Vet) u;
                        break;
                    }
                }
                
                if (vetUser != null) {
                    
                    VetJframe vetWindow = new VetJframe(shelter, vetUser);
                    vetWindow.setLocationRelativeTo(null);
                    vetWindow.setVisible(true);
                    dispose(); // Κλείνει το αρχικό μενού
                } else {
                    JOptionPane.showMessageDialog(null, "Error: No registered Veterinarian found in database.");
                }
            } 
        }); 
        
        // 3. ACTION LISTENER ΓΙΑ ΤΟΝ ΥΠΟΨΗΦΙΟ ΙΔΙΟΚΤΗΤΗ (Adopter)
        btnAdopter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Loading Adopter Window...");
                
                // Αναζήτηση για έναν έγκυρο Adopter χρήστη μέσα στη λίστα (Mock Login)
                Adopter adopterUser = null;
                for (User u : shelter.getUserList()) {
                    if (u instanceof Adopter) {
                        adopterUser = (Adopter) u;
                        break;
                    }
                }
                
                if (adopterUser != null) {
                  
                    JOptionPane.showMessageDialog(null, "Redirecting to Adopter Panel for: " + adopterUser.getUsername());
                    
                    
                } else {
                    JOptionPane.showMessageDialog(null, "Error: No registered Adopter found in database.");
                }
            }
        });
    }
}
