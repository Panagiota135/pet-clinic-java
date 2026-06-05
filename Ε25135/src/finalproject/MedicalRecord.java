package finalproject;
import java.util.ArrayList;
import java.io.Serializable;

public class MedicalRecord implements Serializable {
	private static final long serialVersionUID = 1L;
    private ArrayList<MedicalEntry> melist = new ArrayList<>();
    Vet vet = new Vet("vetp","25135","Panagiota", "Paschali", "6952520987", "vetp@gmail.com");
    Vet vet2= new Vet("vetz","25043","Zoi","Daskalaki", "6953530231","vetzgmail.com");
    melist.add(new Vaccination("Rabies vaccine", currentVet));
    melist.add(new Surgery("Routine sterilization", currentVet));
}
}
