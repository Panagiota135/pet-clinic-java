package finalproject;

import java.util.ArrayList;
import java.io.Serializable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Shelter implements Serializable {
<<<<<<< HEAD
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
=======
    
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int phonenumber;
    private String address;
    
    // Λίστες για την αποθήκευση των δεδομένων (private με getters/setters) [cite: 77, 78]
    private ArrayList<User> userlist = new ArrayList<>();
    private ArrayList<Animal> animallist = new ArrayList<>();
    private ArrayList<AdoptionApplication> applicationlist = new ArrayList<>();
    
    // Constructor [cite: 43]
    public Shelter(String name, int phonenumber, String address) {
        this.setName(name);
        this.setPhonenumber(phonenumber);
        this.setAddress(address);
    }
    
    // Getters και Setters για τα πεδία [cite: 77]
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
    
    // Getters και Setters για τις λίστες [cite: 77]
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
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
    public void addUser(User newUser) {
        for (User u : userlist) {
            if (u.getUsername().equals(newUser.getUsername())) {
                System.out.println("Username already exists");
                return; 
            }
        }
        userlist.add(newUser);
        System.out.println("User added successfully.");
    }

<<<<<<< HEAD
    // Μέθοδος για την αναζήτηση χρήστη κατά το Login
    public User loginCheck(String username, String password) {
=======
    // Μέθοδος για την αναζήτηση χρήστη κατά το Login [cite: 14]
    // Σημείωση: Αν το password στην κλάση User είναι String, άλλαξέ το και εδώ σε String
    public User loginCheck(String username, int password) {
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
        for (User u : userlist) {
<<<<<<< HEAD
            // Αν βρούμε χρήστη με αυτό το username και password
            if (u.getUsername().equals(username) && password.equals(u.getPassword())) {
                return u; // Επιστρέφει το αντικείμενο του χρήστη
=======
            if (u.getUsername().equals(username) && u.getPassword() == password) {
                return u; 
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
            }
        }
        return null; 
    }
    
    // Μέθοδος για την προσθήκη νέου ζώου στο καταφύγιο 
    public void addAnimal(Animal newAnimal) {
        animallist.add(newAnimal);
        System.out.println("Animal added to the list.");
    }

    // Μέθοδος για τη διαγραφή ενός ζώου 
    public void removeAnimal(Animal animal) {
        animallist.remove(animal);
        System.out.println("Animal off list.");
    }
    
    // Μέθοδος υποβολής αίτησης υιοθεσίας [cite: 69, 70, 71]
    public void submitApplication(AdoptionApplication newApp) {
        for (AdoptionApplication app : applicationlist) {
<<<<<<< HEAD
            // Αν το username του αιτούντος ταιριάζει με το username της νέας αίτησης
            if (app.getAdopter().getUsername().equals(newApp.getAdopter().getUsername()) && app.getStatus()==ApplicationStatus.PENDING) {
                System.out.println("Error : You already have applicated!");
                return; // Ακυρώνεται η υποβολή
=======
            if (app.getAdopter().getUsername().equals(newApp.getAdopter().getUsername()) 
                    && app.getStatus() == ApplicationStatus.PENDING) {
                System.out.println("Error: You already have an active pending application!");
                return; 
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
            }
        }
<<<<<<< HEAD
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
=======
        applicationlist.add(newApp);
        System.out.println("Successfully applied");
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
    }
    
    // Μέθοδος έγκρισης αίτησης και αυτόματης απόρριψης των υπολοίπων για το ίδιο ζώο 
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
    
    // Μέθοδος Deserialization (Φόρτωση) [cite: 44, 53]
    public static Shelter load(String filename) {
        try (FileInputStream fileIn = new FileInputStream(filename);
             ObjectInputStream objectIn = new ObjectInputStream(fileIn)) {
            
            Shelter loadedShelter = (Shelter) objectIn.readObject();
            System.out.println("Successful load");
            return loadedShelter;
            
        } catch (IOException e) {
            System.out.println("File (" + filename + ") wasn't found. Initializing new storage...");
            return null; 
            
        } catch (ClassNotFoundException e) {
            System.out.println("Class structure mismatch: " + e.getMessage());
            return null;
        }
    }
    
    // Μέθοδος Serialization (Αποθήκευση) [cite: 44, 53]
    public void save(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this); 
            System.out.println("Data successfully saved in " + filename);
        } catch (IOException e) {
            System.out.println("Data can't be saved: " + e.getMessage());
        }
    }
    
        public void hardcodeddata() {
        // 1. Vets 
        Vet vet1 = new Vet("vetp", "25135", "Panagiota", "Paschali"," 695252", "vetp@gmail.com");
        Vet vet2 = new Vet("vetz", "25043", "Zoi", "Daskalaki", "695353", "vetz@gmail.com");
        this.addUser(vet1);
        this.addUser(vet2);
        
        // 2. Shelter Staff 
        ShelterStaff admin = new ShelterStaff("admin", "25001", "Rafailia", "Chatzi", "695151", "adminr@gmail.com");
        this.addUser(admin);
        
        // 3. Adopters 
        Adopter user1 = new Adopter("user1","5555", "Aggelos", "Moutso", "697111", "aggelos@gmail.com", "Sofokleous 256", 22, "Student");
        Adopter user2 = new Adopter("user2", "6666", "Dimitra", "Kalogirou", "697222, "dimitra@gmail.com", "Perikleous 23", 39, "Lawyer");
 
        this.addUser(user1);
        this.addUser(user2);    
        
        // 4. Animals (Τουλάχιστον 10) 
        Animal animal1 = new Animal(1, "Rex", AnimalType.DOG, 3);
        this.addAnimal(animal1);
        // Παράδειγμα προσθήκης ιατρικών πράξεων μέσω του 1-προς-1 MedicalRecord 
        animal1.getMedicalrecord().addEntry(new Vaccination(new java.util.Date(), "Annual booster", vet1, "Rabies"));
        animal1.getMedicalrecord().addEntry(new Surgery(new java.util.Date(), "Routine checkup procedure", vet2, "Sterilization"));
        
        Animal animal2 = new Animal(2, "Luna", AnimalType.CAT, 1);
        this.addAnimal(animal2);
        animal2.getMedicalrecord().addEntry(new Vaccination(new java.util.Date(), "Prevention", vet2, "Feline Flu Vaccine"));

        this.addAnimal(new Animal(3, "Max", AnimalType.RABBIT, 5));
        this.addAnimal(new Animal(4, "Bella", AnimalType.CAT, 2));
        this.addAnimal(new Animal(5, "Charlie", AnimalType.DOG, 4));
        this.addAnimal(new Animal(6, "Molly", AnimalType.BIRD, 1));
        this.addAnimal(new Animal(7, "Heathcliff", AnimalType.CAT, 6));
        this.addAnimal(new Animal(8, "Coco", AnimalType.BIRD, 2));
        this.addAnimal(new Animal(9, "Ruby", AnimalType.RABBIT, 3));
        this.addAnimal(new Animal(10, "Bonnie", AnimalType.DOG, 7));
        
        System.out.println("Hardcoded data loaded successfully.");
    }
}	