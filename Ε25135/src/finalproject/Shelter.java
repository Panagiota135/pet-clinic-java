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
    
    // Λίστες για την αποθήκευση των δεδομένων (Διορθώθηκαν σε camelCase)
    private ArrayList<User> userList = new ArrayList<>();
    private ArrayList<Animal> animalList = new ArrayList<>();
    private ArrayList<AdoptionApplication> applicationList = new ArrayList<>();
    
    private String name;
    private String phonenumber;
    private String address;

    public Shelter(String name, String phonenumber, String address) {
        this.setName(name);
        this.setPhonenumber(phonenumber);
        this.setAddress(address);
    }

    // ==========================================
    //           SETTERS & GETTERS
    // ==========================================

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) { // Έλεγχος εγκυρότητας ονόματος
            throw new IllegalArgumentException("Το name δεν πρέπει να είναι κενό");
        }
        this.name = name;
    }

    public String getPhonenumber() {
        return this.phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        if (phonenumber == null || phonenumber.trim().isEmpty()) { // Έλεγχος εγκυρότητας για τηλέφωνο
            throw new IllegalArgumentException("Ο αριθμός τηλεφώνου δεν πρέπει να είναι κενός");
        }
        if (!phonenumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Ο αριθμός θα πρέπει να έχει ακριβώς 10 ψηφία");
        }
        this.phonenumber = phonenumber;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) { // Έλεγχος εγκυρότητας για διεύθυνση
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Η διεύθυνση δεν πρέπει να είναι κενή");
        }
        this.address = address;
    }
    
    // Getters και Setters για τις λίστες (Επιστρέφουν αντίγραφο για ασφάλεια δεδομένων)
    public ArrayList<User> getUserList() {
        return new ArrayList<>(userList);
    }

    public void setUserList(ArrayList<User> userList) {
        if (userList == null) {
            throw new IllegalArgumentException("Η λίστα χρηστών δεν μπορεί να είναι κενή");
        }
        this.userList = new ArrayList<>(userList);
    }

    public ArrayList<Animal> getAnimalList() {
        return new ArrayList<>(animalList);
    }

    public void setAnimalList(ArrayList<Animal> animalList) {
        if (animalList == null) {
            throw new IllegalArgumentException("Η λίστα ζώων δεν μπορεί να είναι κενή");
        }
        this.animalList = new ArrayList<>(animalList);
    }

    public ArrayList<AdoptionApplication> getApplicationList() {
        return new ArrayList<>(applicationList);
    }

    public void setApplicationList(ArrayList<AdoptionApplication> applicationList) {
        if (applicationList == null) {
            throw new IllegalArgumentException("Η λίστα αιτήσεων δεν μπορεί να είναι κενή");
        }
        this.applicationList = new ArrayList<>(applicationList);
    }

    // ==========================================
    //          ΕΠΙΧΕΙΡΗΜΑΤΙΚΗ ΛΟΓΙΚΗ
    // ==========================================

    // Μέθοδος για την προσθήκη νέου χρήστη στη λίστα
    public void addUser(User newUser) {
        for (User u : userList) {
            if (u.getUsername().equals(newUser.getUsername())) {
                System.out.println("Username already exists");
                return; 
            }
        }
        userList.add(newUser);
        System.out.println("User added successfully.");
    }

    // Μέθοδος για την αναζήτηση χρήστη κατά το Login
    public User loginCheck(String username, String password) {
        for (User u : userList) {
            if (u.getUsername().equals(username) && password.equals(u.getPassword())) {
                return u; 
            }
        }
        return null; 
    }
    
    // Μέθοδος για την προσθήκη νέου ζώου στο καταφύγιο 
    public void addAnimal(Animal newAnimal) {
        animalList.add(newAnimal);
        System.out.println("Animal added to the list.");
    }

    // Μέθοδος για τη διαγραφή ενός ζώου 
    public void removeAnimal(Animal animal) {
        animalList.remove(animal);
        System.out.println("Animal off list.");
    }
    
    // Μέθοδος υποβολής αίτησης υιοθεσίας 
    public void submitApplication(AdoptionApplication newApp) {
        for (AdoptionApplication app : applicationList) {
            if (app.getAdopter().getUsername().equals(newApp.getAdopter().getUsername()) && app.getStatus() == ApplicationStatus.PENDING) {
                System.out.println("Error: You already have a pending application!");
                return; // Ακυρώνεται η υποβολή
            }
        }
        applicationList.add(newApp);
        System.out.println("Successfully applicated");
    }
    
    // Μέθοδος έγκρισης αίτησης και αυτόματης απόρριψης των υπολοίπων για το ίδιο ζώο 
    public void approveApplication(AdoptionApplication approvedApp) {
        approvedApp.setStatus(ApplicationStatus.APPROVED); 
        for (AdoptionApplication app : applicationList) {
            if (app != approvedApp && app.getAnimal().equals(approvedApp.getAnimal())) {
                if (app.getStatus() == ApplicationStatus.PENDING) {
                    app.setStatus(ApplicationStatus.REJECTED);
                }
            }
        }
        System.out.println("Application approved. Other applications for this animal were rejected.");
    } 

    // ==========================================
    //         SERIALIZATION & DEFAULTS
    // ==========================================
    
 // Μέθοδος για δημιουργία shelter με default τιμές
    private static Shelter createDefaultShelter() {
        // Δημιουργία του τοπικού αντικειμένου s
        Shelter s = new Shelter("Frodida", "2109934560", "Pireaus 50");
        
        // Προσθήκη 10 διαφορετικών κατοικιδίων (Χρήση μόνο DOG, CAT, BIRD με βάση το Enum)
        s.addAnimal(new Animal(289043, "John", AnimalType.DOG, 9, "κοινωνικός και φιλικός σκύλος"));
        s.addAnimal(new Animal(111333, "Heathcliff", AnimalType.CAT, 3, "μια ναζιάρικη γατούλα"));
        s.addAnimal(new Animal(927508, "Foxy", AnimalType.CAT, 1, "θα αγαπήσεις εμένα και το πορτοκαλί τρίχωμά μου"));
        s.addAnimal(new Animal(333111, "Odile", AnimalType.CAT, 1, "ένα γατάκι έτοιμο για χάδια"));
        s.addAnimal(new Animal(543789, "George", AnimalType.BIRD, 2, "άμα σου αρέσουν τα τραγούδια είμαι η τέλεια συντροφιά"));
        s.addAnimal(new Animal(123456, "Lulu", AnimalType.CAT, 1, "ένα χαριτωμένο γατάκι που ψάχνει το παντοτινό του σπίτι"));
        s.addAnimal(new Animal(123908, "Ricky", AnimalType.BIRD, 2, "είμαι ο Ricky το όμορφο παπαγαλάκι"));
        s.addAnimal(new Animal(234567, "Roberto", AnimalType.DOG, 7, "ο ιδανικός προστάτης"));
        s.addAnimal(new Animal(908678, "Handes", AnimalType.DOG, 4, "τρυφερός και φιλικός προς τα παιδιά"));
        s.addAnimal(new Animal(654789, "Fivos", AnimalType.DOG, 3, "ένας σκύλος που θέλει πολλές αγκαλιές"));
        
        // Προσθήκη Κτηνιάτρων (Vet) - Χρήση του αντικειμένου s αντί για this
        s.addUser(new Vet("vetp", "1234567890", "Panagiota", "Paschali", "6952520987", "vetp@gmail.com"));
        s.addUser(new Vet("vetz", "1234567890", "Zoi", "Daskalaki", "6953530231", "vetz@gmail.com"));

        // Προσθήκη Προσωπικού (ShelterStaff)
        s.addUser(new ShelterStaff("staffm", "1234567890", "Maria", "Androulaki", "6931011239", "shelterstaffm@gmail.com"));

        
        s.addUser(new Adopter("adopterk", "1234567890", "Kaliopi", "Kotsira", "6988821211", "adopterk@gmail.com","Sofokleous 20",24,"Student"));
        s.addUser(new Adopter("adopterm", "1234567890", "Michalis", "Daskalakis", "6941234567", "adopterm@gmail.com","Prachitelous 25",26,"Lawyer"));
        
        System.out.println("Default users and animals created successfully!");
        
        return s;
    }
 // Αποθήκευση δεδομένων σε αρχείο .ser 
    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("pet_adoption_data.ser"))) {
            oos.writeObject(this); 
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Φόρτωση δεδομένων από το αρχείο .ser
    public static Shelter loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("pet_adoption_data.ser"))) {
            Shelter loadedShelter = (Shelter) ois.readObject();
            System.out.println("Data loaded successfully!");
            return loadedShelter;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No saved data found. Creating a new shelter with default values...");
            return createDefaultShelter(); // Επιστρέφει έτοιμο το καταφύγιο με τα 10 ζώα και 5 χρήστες
        }
    }
}
    