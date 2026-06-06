package finalproject;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main {
    
    
    private static Shelter myShelter;
    private static final String FILENAME = "pet_adoption_data.ser";

    public static Shelter getShelter() {
        return getMyShelter();
    }

    public static void main(String[] args) {
        System.out.println("Start");
        
        // 1. Φόρτωση δεδομένων από το αρχείο
        setMyShelter(Shelter.load(FILENAME));
        
        // Αν δεν υπάρχει αρχείο (π.χ. πρώτη εκτέλεση), δημιουργία νέου
        if (getMyShelter() == null) {
            System.out.println("File not Found.");
            setMyShelter(new Shelter("Frodida", "21043300", "Piraues 50"));
            
            // Αρχικοποίηση με τουλάχιστον 10 ζώα και 5 χρήστες 
            getMyShelter().hardcodeddata(); 
        }
        
        // 2. Ανοιγμα του GUI 
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MainJFrame loginScreen = new MainJFrame();
                loginScreen.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
                loginScreen.setLocationRelativeTo(null); 
                loginScreen.setVisible(true);
                
                // 3. Αποθήκευση δεδομένων κατά το κλείσιμο του παραθύρου
                loginScreen.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent e) {
                        System.out.println("Εxit");
                        getMyShelter().save(FILENAME);
                        System.exit(0);
                    }
                });
            }
        });
    }

	public static Shelter getMyShelter() {
		return myShelter;
	}

	public static void setMyShelter(Shelter myShelter) {
		Main.myShelter = myShelter;
	}
}
