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
		if (name==null || name.trim().isEmpty()) {// ελεγχος εγκυρότητας ονοματος
			throw new IllegalArgumentException("το name δεν πρεπει να ειναι κενο");
			}
		this.name = name;
	}
	public String getPhonenumber() {
		return this.phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		if (phonenumber==null || phonenumber.trim().isEmpty()) {// ελεγχος εγκυρότητας για τηλεφώνο
			throw new IllegalArgumentException("ο αριθμος τηλεφωνου δεν πρεπει να ειναι κενος");
		}
		if (!phonenumber.matches("\\d[10]")) {
			throw new IllegalArgumentException("ο αριθμος θα πρεπει να εχει 10 ακριβως στοιχεια");
		}
		this.phonenumber = phonenumber;
	}
	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {// ελεγχος εγκυρότητας για διευθυνση
		if (address==null || address.trim().isEmpty()) {
			throw new IllegalArgumentException("η διευθυνση δεν πρεπει να ειναι κενη");
		}
		this.address = address;
	}
	//Λιστες για την  προσωρινη αποθηκευση δεδομενων
	private ArrayList<User> userlist = new ArrayList<>();
	private ArrayList<Animal> animallist = new ArrayList<>();
	private ArrayList<AdoptionApplication> applicationlist = new ArrayList<>();
	
	//Getters και Setters για τις λιστες
	public ArrayList<User> getUserlist() {
		return new ArrayList<>(userlist);
	}
	public void setUserlist(ArrayList<User> userlist) {
		if(userlist==null) {// null check για την λιστα χρηστών
			throw new IllegalArgumentException("η λιστα χρηστων δεν μπορει να ειναι κενη");
		}
		this.userlist = new ArrayList<>(userlist);//στελνουμε πισω ενα αντιγραφο  της λιστας
	}
	public ArrayList<Animal> getAnimallist() {
		return new ArrayList<>(animallist);
	}
	public void setAnimallist(ArrayList<Animal> animallist) {
		if(animallist==null) {// null check για την λιστα ζωων
			throw new IllegalArgumentException("η λιστα ζωων δεν μπορει να ειναι κενη");
		}
		this.animallist = new ArrayList<>(animallist);//στελνουμε πισω ενα αντιγραφο  της λιστας
	}
	public ArrayList<AdoptionApplication> getApplicationlist() {
		return new ArrayList<>(applicationlist);
	}
	public void setApplicationlist(ArrayList<AdoptionApplication> applicationlist) {
		if(applicationlist==null) {// null check για την λιστα αιτησεων 
			throw new IllegalArgumentException("η λιστα αιτησεων δεν μπορει να ειναι κενη");
		}
		this.applicationlist = new ArrayList<>(applicationlist);//στελνουμε πισω ενα αντιγραφο  της λιστας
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
            if (u.getUsername().equals(username) && password.equals(u.getPassword())) {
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
            if (app.getAdopter().getUsername().equals(newApp.getAdopter().getUsername()) && app.getStatus()==ApplicationStatus.PENDING) {
                System.out.println("Error : You already have applicated!");
                return; // Ακυρώνεται η υποβολή
            }
        }
        // Αν δεν έχει άλλη αίτηση, προστίθεται κανονικά
        	applicationlist.add(newApp);
        System.out.println("Successfully applicated");
    }
    
    //μεθοδος για δημιουργια shelter με default τιμες
    private static Shelter createDefaultShelter() {
    	Shelter s = new Shelter("Happy Paws","2109934560","Pracsitelous 120");
    	
    	//προσθηκη 10 διαφορετικων κατοικιδιων
    	s.addAnimal(new Animal(289043,"John",AnimalType.DOG,9,"κοινωνικος και φιλικος σκυλος"));
    	s.addAnimal(new Animal(111333,"Heathcliff",AnimalType.CAT,3,"μια ναζιαρικη γατουλα"));
    	s.addAnimal(new Animal(927508,"Foxy",AnimalType.CAT,1,"θα αγαπησεις εμενα και το πορτοκαλι τριχωμα μου"));
    	s.addAnimal(new Animal(333111,"Odile",AnimalType.CAT,1,"ενα γατακι ετοιμο για χαδια"));
    	s.addAnimal(new Animal(543789,"George",AnimalType.BIRD,2,"αμα σου αρεσουν τα τραγουδια ειμαι η τελεια συντροφια"));
    	s.addAnimal(new Animal(123456,"Lulu",AnimalType.RABBIT,1,"ενα χαριτομενο κουνελακι που ψαχνει το παντοτινο της σπιτι"));
    	s.addAnimal(new Animal(123908,"Ricky",AnimalType.BIRD,2,"ειμαι ο Ricky το ομορφο παπαγαλακι"));
    	s.addAnimal(new Animal(234567,"Roberto",AnimalType.DOG,7,"ο ιδανικος προστατης"));
    	s.addAnimal(new Animal(908678,"Handes",AnimalType.DOG,4,"τρυφερος και φιλικος προς τα παιδια"));
    	s.addAnimal(new Animal(654789,"Fivos",AnimalType.RABBIT,3,"το ευαισθητο κουνελι που θελει αγκαλιες"));
    	
    	//Default χρηστες
    	s.addUser(new Vet("vetp","25135","Panagiota", "Paschali", "6952520987", "vetp@gmail.com"));
    	s.addUser(new Vet("vetz","25043","Zoi","Daskalaki", "6953530231","vetzgmail.com"));
    	s.addUser(new Adopter("adopterk","90909","Kaliopi","Kotsira","6988821211","adopterk@gmail.com","Gerakioy 20",19,"αγαπαει τισ γατες"));
    	s.addUser(new Adopter("adopterm","123456","Michalis","Daskalakis","6941234567","adopterm@gmail.com","Kimothois 21",22,"ενδιαφερεται για τους παπαγαλους"));
    	s.addUser(new ShelterStaff("staffm","767689","Maria","Androulaki","6931011239","shelterstaffm@gmail.com"));
    	
    	return s;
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
            System.out.println("Data loaded succesfully!");
            return loadedShelter;
            
        } catch (IOException | ClassNotFoundException e) {
            return createDefaultShelter();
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
