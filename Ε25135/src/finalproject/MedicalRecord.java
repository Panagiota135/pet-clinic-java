package finalproject;
import java.util.ArrayList;
import java.io.Serializable;

public class MedicalRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<MedicalEntry> melist = new ArrayList<>();

    public void addEntry(MedicalEntry entry) {
        this.melist.add(entry);
    }

    public ArrayList<MedicalEntry> getMelist() {
        return melist;
    }

	
    
}


