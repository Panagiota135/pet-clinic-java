package finalproject;
import java.util.ArrayList;
import java.io.Serializable;

<<<<<<< HEAD
public class MedicalRecord implements Serializable {

=======
public class MedicalRecord implements Serializable {
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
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
<<<<<<< HEAD

	
    
=======
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
}
<<<<<<< HEAD


=======

>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
