package finalproject;
import java.util.ArrayList;
import java.io.Serializable;

public class MedicalRecord implements Serializable {

    private static final long serialVersionUID = 1L;
    private ArrayList<MedicalEntry> melist = new ArrayList<>();// η λιστα με τις ιατρικες πραξεις
    
    //προσθηκη ιατρικης πραξης στον φακελο
    public void addEntry(MedicalEntry  entry) {
    	if (entry == null) {// null check για entry
            throw new IllegalArgumentException("η πράξη δεν μπορεί να είναι null");
        }
    	melist.add(entry);
    }
    //επιστρεφει ενα αντιγραφο της λιστας  
    public ArrayList<MedicalEntry> getMelist(){
    	return new ArrayList<>(melist);
    }

}

	
    







