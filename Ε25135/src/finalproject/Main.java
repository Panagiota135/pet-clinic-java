package finalproject;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main {
    
    private static Shelter myShelter;

    public static Shelter getShelter() {
        return getMyShelter();
    }

    public static void main(String[] args) {
        System.out.println("Start Application...");
        
        // 1. Φόρτωση δεδομένων από το αρχείο.
        setMyShelter(Shelter.loadData());
        
        // 2. Άνοιγμα του GUI 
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
                        System.out.println("Saving data and exiting...");
                        getMyShelter().saveData(); // Κλήση χωρίς παραμέτρους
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