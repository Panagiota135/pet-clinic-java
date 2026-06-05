package finalproject;
import java.util.ArrayList;
import java.io.Serializable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Shelter implements Serializable {
	private static final long serialVersionUID = 1L;
	private String name;
	private String phonenumber;
	private String address;
	Shelter(String name, String phonenumber,String address) {
		this.setName(name);
		this.setPhonenumber(phonenumber);
		this.setAddress(address);
	}
	//Getters και Setters για τα πεδια
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhonenumber() {
		return this.phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}
	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	//Λιστες για την  προσωρινη αποθηκευση δεδομενων
	private ArrayList<User> userlist = new ArrayList<>();
	private ArrayList<Animal> animallist = new ArrayList<>();
	private ArrayList<AdoptionApplication> applicationlist = new ArrayList<>();
	//Getters και Setters για τις λιστες
	public ArrayList<User> getUserlist() {
		return userlist;
	}
	public void setUserlist(ArrayList<User> userlist) {
		this.userlist = userlist;
	}
	public ArrayList<Animal> getAnimallist() {
		return animallist;
	}
	public void setAnimallist(ArrayList<Animal> animallist) {
		this.animallist = animallist;
	}
	public ArrayList<AdoptionApplication> getApplicationlist() {
		return applicationlist;
	}
	public void setApplicationlist(ArrayList<AdoptionApplication> applicationlist) {
		this.applicationlist = applicationlist;
	}
	// Μέθοδος για την προσθήκη νέου χρήστη στη λίστα
    public void addUser(User newUser) {
        // Ελέγχουμε αν υπάρχει ήδη χρήστης με το ίδιο username
        for (User u : userlist) {
            if (u.getUsername().equals(newUser.getUsername())) {
                System.out.println("Username already exists");
                return; // Σταματάει τη μέθοδο αν βρεθεί διπλότυπο
            }
        }
        // Αν δεν υπάρχει, τον προσθέτουμε κανονικά
        userlist.add(newUser);
        System.out.println("User added successfully.");
    }

    // Μέθοδος για την αναζήτηση χρήστη κατά το Login
    public User loginCheck(String username, String password) {
        for (User u : userlist) {
            // Αν βρούμε χρήστη με αυτό το username και password
            if (u.getUsername().equals(username) && u.getPassword()== password) {
                return u; // Επιστρέφει το αντικείμενο του χρήστη
            }
        }
        return null; // Αν δεν βρεθεί κανείς, επιστρέφει null (λάθος στοιχεία)
    }
 // Μέθοδος για την προσθήκη νέου ζώου στο καταφύγιο
    public void addAnimal(Animal newAnimal) {
        animallist.add(newAnimal);
        System.out.println("Animal added to the list.");
    }

    // Μέθοδος για τη διαγραφή ενός ζώου (π.χ. αν υιοθετήθηκε ή έφυγε)
    public void removeAnimal(Animal animal) {
        animallist.remove(animal);
        System.out.println("Animal off list.");
    }
 // Μέθοδος υποβολής αίτησης υιοθεσίας
    public void submitApplication(AdoptionApplication newApp) {
        // Ελέγχουμε αν ο συγκεκριμένος Adopter έχει ήδη άλλη αίτηση στη λίστα
        for (AdoptionApplication app : applicationlist) {
            // Αν το username του αιτούντος ταιριάζει με το username της νέας αίτησης
            if (app.getAdopter().getUsername().equals(newApp.getAdopter().getUsername())) {
                System.out.println("Error : You already have applicated!");
                return; // Ακυρώνεται η υποβολή
            }
        }
        // Αν δεν έχει άλλη αίτηση, προστίθεται κανονικά
        applicationlist.add(newApp);
        System.out.println("Successfully applicated");
    }
    public void saveData() {
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("shelter_data.dat"))) {
            
            oos.writeObject(this); 
            System.out.println("Data saved");
            
        } catch (IOException e) {
            System.out.println("Error saving file " + e.getMessage());
            e.printStackTrace();
        }
    }
    public static Shelter loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("shelter_data.dat"))) {
            
            Shelter loadedShelter = (Shelter) ois.readObject();
            System.out.println("Successfully wrote to the file");
            return loadedShelter;
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading file");
            return null; 
        }
    }
    
    public void processApplication(AdoptionApplication targetApp, ApplicationStatus newStatus) {
        // Ενημερώνουμε την κατάσταση της συγκεκριμένης αίτησης
        targetApp.setStatus(newStatus);
        
        // Αν η αίτηση εγκριθεί (APPROVED)
        if (newStatus == ApplicationStatus.APPROVED) {
            // Ψάχνουμε όλες τις αιτήσεις στη λίστα
            for (AdoptionApplication app : applicationlist) {
                // Αν η αίτηση αφορά ΤΟ ΙΔΙΟ ζώο και ΔΕΝ είναι η αίτηση που μόλις εγκρίναμε
                if (app.getAnimal().getId() == targetApp.getAnimal().getId() && app != targetApp) {
                    // Τότε απορρίπτεται αυτόματα
                    app.setStatus(ApplicationStatus.REJECTED);
                }
            }
            System.out.println("APPROVED");
            System.out.println("REJECTED.");
        }
    }
	

}
