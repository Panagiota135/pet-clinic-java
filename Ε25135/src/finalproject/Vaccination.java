package finalproject;
import java.util.Date;

public class Vaccination implements MedicalEntry {
	private static final long serialVersionUID = 1L;
	private Date date;
    private String description;
    private Vet vet;
    private String vaccineType;
    public Vaccination(Date date,String description,Vet vet,String vaccineType) {
    	this.date = new Date();
    	this.description = description;
    	this.vet=vet;
    	this.vaccineType=vaccineType;
    }
    //Υλοποιηση των μεθοδων του Interface
    @Override
    public Date getDate() {
    	return this.date;
    }
    @Override
    public String getDescription() {
    	if (description==null) {// null check για description
   		 throw new IllegalArgumentException("η περιγραφή δεν μπορεί να είναι κενή");
    	}
    	return this.description;
    }
    @Override
    public Vet getVet() {
    	if(vet==null) {// null check για vet
    		throw new IllegalArgumentException("ο κτηνίατρος δεν μπορεί να είναι null");
    	}
    	return this.vet;
    }
	public String getVaccineType() {
		return this.vaccineType;
	}
	public void setVaccineType(String vaccineType) {
		this.vaccineType = vaccineType;
	}
    @Override
    public String toString() {
    	return "Vaccination: " + vaccineType + "in" + date + "by" + vet;
    }
    
    
}
