package finalproject;

import java.io.Serializable;

public class Animal implements Serializable {

    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private AnimalType animalType; 
    private int age;
    private String description;
    private MedicalRecord medicalRecord; 

 
    public Animal(int id, String name, AnimalType animalType, int age, String description) {
        this.setId(id);
        this.setName(name);
        this.setAnimalType(animalType); 
        this.setAge(age);
        this.setDescription(description);
        this.medicalRecord = new MedicalRecord(); 
    }

    // ==========================================
    //           SETTERS & GETTERS
    // ==========================================

    public void setId(int id) {
        if (id < 100000) { // Έλεγχος εγκυρότητας για id (τουλάχιστον 6 ψηφία)
            throw new IllegalArgumentException("Το id θα πρέπει να έχει τουλάχιστον 6 ψηφία");
        }
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) { // Έλεγχος εγκυρότητας για όνομα ζώου
            throw new IllegalArgumentException("Το όνομα δεν πρέπει να είναι κενό");
        }
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setAnimalType(AnimalType animalType) {
        if (animalType == null) { // Ο έλεγχος γίνεται μόνο για null επειδή είναι Enum
            throw new IllegalArgumentException("Ο τύπος του ζώου δεν μπορεί να είναι null");        
        }
        this.animalType = animalType;
    }

    public AnimalType getAnimalType() {
        return this.animalType;
    }

    public void setAge(int age) {
        if (age < 0 || age > 25) { // Έλεγχος εγκυρότητας για ηλικία ζώου
            throw new IllegalArgumentException("Μη έγκυρη ηλικία ζώου");
        }
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setDescription(String description) { // Έλεγχος εγκυρότητας για περιγραφή ζώου
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Παρακαλώ συμπληρώστε την περιγραφή");
        }
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }

    public MedicalRecord getMedicalRecord() {
        return this.medicalRecord;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalRecord = medicalRecord;
    }
}