package finalproject;
import java.util.Date;

public class Vaccination implements MedicalEntry {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Date date;
    private String description;
    private Vet vet;
    Vaccination(Date date,String description,Vet vet) {
    	this.date = new Date();
    	this.description = description;
    	this.vet=vet;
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
}
