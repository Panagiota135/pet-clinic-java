package finalproject;



import javax.swing.JFrame;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main {
	
public static Shelter myShelter;

	public static void main(String[] args) {
		String filename = "pet_adoption_data.ser";
		System.out.println("Start");
		//1.Φόρτωση δεδομένων απο την μνήμη
		myShelter = Shelter.load(filename);
		//Φτιαχνω νεο σε περίπτωση που δεν υπάρχει αρχείο
		if (myShelter==null) {
			System.out.println("New Shelter");
			myShelter = new Shelter("FRODIDA",21043300,"PIREAUS 50");
			//Καλω την μεθοδο που γεμιζει τις λιστες με 10 ζωα και 5 χρηστες
			myShelter.Hardcodeddata();
		}
		
        //2.Ανοιγμα Login σελίδας 
		MainJFrame loginScreen = new MainJFrame();
		loginScreen.setVisible(true);
		loginScreen.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
		//3.Αποθηκευση δεδομένων μετα το κλεισιμο τησ σελίδας
		loginScreen.addWindowListener(new WindowAdapter()  {
			@Override
		   public void windowClosing(WindowEvent e) {
				System.out.println("Closing...");
				myShelter.save(filename);
				System.exit(0);
			}
		});
	}
}
