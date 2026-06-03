package finalproject;
import java.util.ArrayList;
import java.io.Serializable;

public class MedicalRecord implements Serializable {
<<<<<<< HEAD
    private static final long serialVersionUID = 1L;

    private ArrayList<MedicalEntry> melist = new ArrayList<>();

    public void addEntry(MedicalEntry entry) {
        this.melist.add(entry);
    }

    public ArrayList<MedicalEntry> getMelist() {
        return melist;
    }
=======
	private static final long serialVersionUID = 1L;
    private ArrayList<MedicalEntry> melist = new ArrayList<>();
    Vet vet = new Vet("vetp",25135,"Panagiota", "Paschali", 695252, "vetp@gmail.com");
    Vet vet2= new Vet("vetz",25043,"Zoi","Daskalaki", 695353,"vetzgmail.com");
    melist.add(new Vaccination("Rabies vaccine", currentVet));
    melist.add(new Surgery("Routine sterilization", currentVet));
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
}

