package finalproject;
import java.util.ArrayList;

public class MedicalRecord  {
  private ArrayList<MedicalEntry> melist = new ArrayList<>();
  Vet vet = new Vet("vetp",25135,"Panagiota", "Paschali", 695252, "vetp@gmail.com");
  Vet vet2= new Vet("vetz",25043,"Zoi","Daskalaki", 695353,"vetzgmail.com");
  melist.add(new Vaccination("Rabies vaccine", currentVet));
  melist.add(new Surgery("Routine sterilization", currentVet));
}
}
