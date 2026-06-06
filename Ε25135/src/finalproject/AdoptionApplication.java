package finalproject;
import java.util.Date;
import java.io.Serializable;

public class AdoptionApplication implements Serializable{
<<<<<<< HEAD
=======
	/**
	 * 
	 */
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
	private static final long serialVersionUID = 1L;
	private Adopter adopter;            
    private Animal animal;              
    private Date submissiondate;        
    private ApplicationStatus status;
    AdoptionApplication(Adopter adopter,Animal animal) {
    	this.setAdopter(adopter);
    	this.setAnimal(animal);
    	this.submissiondate= new Date();// Παίρνει αυτόματα την τρέχουσα ημερομηνία
        this.status = ApplicationStatus.PENDING; // Κάθε νέα αίτηση ξεκινάει ως "Εκκρεμής"
    }
    
    //Setters και Getters των πεδιων
	public Adopter getAdopter() {
		return adopter;
	}
	public void setAdopter(Adopter adopter) {
		if(adopter==null) {// null check για adopter
			throw new IllegalArgumentException("ο adopter δεν μπορει να ειναι null");
		}
		this.adopter = adopter;
		
	}
	public Animal getAnimal() {
		return animal;
	}
	public void setAnimal(Animal animal) {
		if(animal==null) {// null check για animal
			throw new IllegalArgumentException("Το animal δεν μπορει να ειναι null");
		}
		this.animal = animal;
	}
	public Date getSubmissiondate() {
		return submissiondate;
	}
	public void setSubmissiondate(Date submissiondate) {
		this.submissiondate = submissiondate;
	}
	public ApplicationStatus getStatus() {
		return status;
	}
	public void setStatus(ApplicationStatus status) {
		this.status = status;
	}
    
}
