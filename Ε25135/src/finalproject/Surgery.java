package finalproject;
import java.util.Date;
import java.io.Serializable;

<<<<<<< HEAD
public class Surgery implements MedicalEntry{
=======
public class Surgery implements MedicalEntry,Serializable{
	 /**
	 * 
	 */
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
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
