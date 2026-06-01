package finalproject;
import java.util.Date;
import java.io.Serializable;

public class Surgery implements MedicalEntry,Serializable{
	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	 private Date date;
	    private String description;
	    private Vet vet;
	    private String surgeryType;
	    Surgery(Date date,String description,Vet vet,String surgeryType) {
	    	this.date = new Date();
	    	this.description = description;
	    	this.vet=vet;
	    	this.surgeryType=surgeryType;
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
		public String getSurgeryType() {
			return this.surgeryType;
		}
		public void setSurgeryType(String surgeryType) {
			this.surgeryType = surgeryType;
		}
		@Override
		public String toString() {
	    	return "Surgery: " + surgeryType + "in" + date + "by" + vet;
	    }
		
	    
		
	    
}
