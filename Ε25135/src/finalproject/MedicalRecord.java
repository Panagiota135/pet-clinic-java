package finalproject;
import java.util.ArrayList;

public class MedicalRecord  {
  private ArrayList<MedicalEntry> melist = new ArrayList<>();
  Vet vet = new Vet("vetp","e25135","Panagiota", "Paschali", "25135", "vetp@gmail.com"); 
  melist.add(new Vaccination("Rabies vaccine", currentVet));
  melist.add(new Surgery("Routine sterilization", currentVet));
}
