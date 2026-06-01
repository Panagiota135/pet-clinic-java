package finalproject;
import java.util.Date;
import java.io.Serializable;

public class Vaccination implements MedicalEntry,Serializable{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Date date;
    private String description;
    private Vet vet;
    private String vaccineType;
    Vaccination(Date date,String description,Vet vet,String vaccineType) {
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
    	return this.description;
    }
    @Override
    public Vet getVet() {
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
