package finalproject;
import java.util.ArrayList;
import java.io.Serializable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
public class Shelter implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
	private int phonenumber;
	private String address;
	private ApplicationStatus status;
	//Λιστες για την  προσωρινη αποθηκευση δεδομενων
		private ArrayList<User> userlist = new ArrayList<>();
		private ArrayList<Animal> animallist = new ArrayList<>();
		private ArrayList<AdoptionApplication> applicationlist = new ArrayList<>();
	Shelter(String name, int phonenumber,String address) {
		this.setName(name);
		this.setPhonenumber(phonenumber);
		this.setAddress(address);
		this.status=ApplicationStatus.PENDING; 
	}
	
	//Getters και Setters για το status
	public ApplicationStatus getStatus() {
		return this.status;
	}

	public void  setStatus(ApplicationStatus status) {
		this.status = status;
	}
    
	//Getters και Setters για τα πεδια
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPhonenumber() {
		return this.phonenumber;
	}
	public void setPhonenumber(int phonenumber) {
		this.phonenumber = phonenumber;
	}
	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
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
                return; // Σταματάει τη μέθοδο αν βρεθεί ιδιο username
            }
        }
        // Αν δεν υπάρχει, τον προσθέτουμε κανονικά
        userlist.add(newUser);
        System.out.println("User added successfully.");
    }

    // Μέθοδος για την αναζήτηση χρήστη κατά το Login
    public User loginCheck(String username, int password) {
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
            if (app.getAdopter().getUsername().equals(newApp.getAdopter().getUsername())&& app.getStatus()==ApplicationStatus.PENDING) {
                System.out.println("Error : You already have applicated!");
                return; // Ακυρώνεται η υποβολή
            }
        }
        // Αν δεν έχει άλλη αίτηση, προστίθεται κανονικά
        applicationlist.add(newApp);
        System.out.println("Successfully applicated");
    }
   //Μέθοδος που εγκρινει την αιτηση για ενα ζωο και απορριπτει τισ υπολοιπεσ που εχουν γίνει για το ιδιο
    public void approveApplication(AdoptionApplication approvedApp) {
        approvedApp.setStatus(ApplicationStatus.APPROVED); 
        for (AdoptionApplication app : applicationlist) {
            if (app != approvedApp && app.getAnimal().equals(approvedApp.getAnimal())) {
                if (app.getStatus() == ApplicationStatus.PENDING) {
                    app.setStatus(ApplicationStatus.REJECTED);
                }
            }
        }
        System.out.println("Application approved. Other applications for this animal were rejected.");
    } 
        //Μεθοδος Input
        public static Shelter load(String filename) {
            
            try (FileInputStream fileIn = new FileInputStream(filename);
                 ObjectInputStream objectIn = new ObjectInputStream(fileIn)) {
                
                // Διαβάζουμε το αντικείμενο από το αρχείο.
                // Επειδή η readObject() επιστρέφει έναν γενικό τύπο "Object", 
                // κάνουμε cast σε (Shelter) για να καταλάβει η Java τι κλάση είναι.
                Shelter loadedShelter = (Shelter) objectIn.readObject();
                
                System.out.println("Successful load");
                return loadedShelter; // Επιστρέφει το έτοιμο καταφύγιο με όλες τις λίστες του
                
            } catch (IOException e) {
                // Αυτό το catch θα εκτελεστεί αν το αρχείο δεν υπάρχει καθόλου 
                //πχ την πρωτη φορα που τρεχω την εφαρμογη
                System.out.println("File (" + filename + ")wasn't found.");
                return null; // Επιστρέφει null για να ξέρει η main ότι πρέπει να φτιάξει hardcoded δεδομένα
                
            } catch (ClassNotFoundException e) {
               
                System.out.println("No class found");
                return null;
            }
        }
        //Μεθοδος Output
        public void save(String filename) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
                oos.writeObject(this); 
                System.out.println("Data successfully loaded in " + filename);
            } catch (IOException e) {
                System.out.println("Data cant be loaded " + e.getMessage());
            }
        }
        public void Hardcodeddata() {
            // 1.Vets
            Vet vet1 = new Vet("vetp", 25135, "Panagiota", "Paschali", 695252, "vetp@gmail.com");
            Vet vet2 = new Vet("vetz", 25043, "Zoi", "Daskalaki", 695353, "vetz@gmail.com");
            this.addUser(vet1);
            this.addUser(vet2);
            //2.Shelter Staff
            ShelterStaff admin = new ShelterStaff("admin",25001,"Rafailia","Chatzi",695151,"adminr@gmail.com");
            this.addUser(admin);
            //3.Adopters
       
            Adopter user1 = new Adopter("user1", 5555, "Aggelos", "Moutso", 697111, "aggelos@gmail.com","Sofokleous 256",22,"Student");
            Adopter user2 = new Adopter("user2", 6666, "Dimitra", "Kalogirou", 697222, "eleni@mail.com","Perikleous 23",39,"Lawyer");
            this.addUser(user1);
            this.addUser(user2);    
           //Φτιάχνουμε το 1ο ζώο (τον Rex)
            Animal animal1 = new Animal(1, "Rex", "Dog", 3);
            this.addAnimal(animal1);
            animal1.getMedicalrecord().addEntry(new Vaccination(new java.util.Date(), "Annual booster", vet1, "Rabies"));
            animal1.getMedicalrecord().addEntry(new Surgery(new java.util.Date(), "Routine checkup procedure", vet2, "Sterilization"));
            // Φτιάχνουμε το 2ο ζώο (τη Luna)
            Animal animal2 = new Animal(2, "Luna", "Cat", 1);
            this.addAnimal(animal2);
            animal2.getMedicalrecord().addEntry(new Vaccination(new java.util.Date(),"Prevention", vet2,"Feline Flu Vaccine"));

            // Φτιάχνουμε και τα υπόλοιπα 8 ζώα (ξεκινούν με άδειο ιατρικό ιστορικό)
            this.addAnimal(new Animal(3, "Max", "Rabbit", 5));
            this.addAnimal(new Animal(4, "Bella", "Cat", 2));
            this.addAnimal(new Animal(5, "Charlie", "Dog", 4));
            this.addAnimal(new Animal(6, "Molly", "Bird", 1));
            this.addAnimal(new Animal(7, "Heathcliff", "Cat", 6));
            this.addAnimal(new Animal(8, "Coco", "Bird", 2));
            this.addAnimal(new Animal(9, "Ruby", "Rabbit", 3));
            this.addAnimal(new Animal(10, "Bonnie", "Dog", 7));
            
            System.out.println("Hardcoded data loaded successfuly");
        }
}
            

	