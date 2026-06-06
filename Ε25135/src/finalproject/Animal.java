package finalproject;
import java.io.Serializable;



public class Animal implements Serializable {

	private static final long serialVersionUID = 1L;
	private int id;
	private String name;
<<<<<<< HEAD
	private AnimalType animaltype;
=======
	private  AnimalType animaltype;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
	private int age;
<<<<<<< HEAD
	private String description;
	private MedicalRecord medicalrecord;
	
	Animal(int id,String name, AnimalType animaltype, int age, String description){
=======

	MedicalRecord medicalrecord = new MedicalRecord();
	Animal(int id,String name,AnimalType animaltype,int age) {
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
		this.setId(id);
		this.setName(name);
		this.setAnimaltype(animaltype);
		this.setAge(age);
<<<<<<< HEAD
		this.setDescription(description);
		this.medicalrecord= new MedicalRecord();//καθε ζωο εχει το δικο του medicalrecord
	}
	//Setters και Getters της κλασης 
	public void setId(int id) {
		if (id<100000) {// ελεγχος εγκυρότητας για id
				throw new IllegalArgumentException("το id θα πρεπει να εχει τουλαχιστον 6 ψηφια");
			}
		this.id=id;
=======
		
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
	}
	public int getId() {
		return this.id;
	}
<<<<<<< HEAD
	
	public void setName(String name) {
		if (name==null || name.trim().isEmpty()) {//ελεγχος εγκυρότητας για ονομα ζωου
			throw new IllegalArgumentException("το ονομα δεν πρεπει να ειναι κενο");
		}
		this.name=name;
=======
	public void setId(int id) {
		this.id = id;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
	}
	public String getName() {
		return this.name;
	}
<<<<<<< HEAD
	
	public void setAnimalType(AnimalType animaltype) {
		if(animaltype==null) {//ο ελεγχος γινεται μονο για null επειδη η animaltype ειναι τυπου enum  
			throw new IllegalArgumentException("το ζωο μπορει δεν μπορει να ειναι null");		
		}
		this.animaltype=animaltype;
=======
	public void setName(String name) {
		this.name = name;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
	}
<<<<<<< HEAD
	public AnimalType getAnimalType() {
		return this.animaltype;
=======
	public AnimalType getAnimaltype() {
		return animaltype;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
	}
<<<<<<< HEAD
	
	public void setAge(int age) {
		if(age<0 || age>25) {// ελεγχος εγκυρότητας για ηλικια ζωου
			throw new IllegalArgumentException("μη εγκυρη ηλικια ζωου");
		}
		this.age=age;
=======
	public void  setAnimaltype(AnimalType animaltype) {
		this.animaltype = animaltype;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
	}
	public int getAge() {
		return this.age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public MedicalRecord getMedicalrecord() {
		return medicalrecord;
	}
	public void setMedicalrecord(MedicalRecord medicalrecord) {
		this.medicalrecord = medicalrecord;
	}
	
<<<<<<< HEAD
	public void setDescription(String description) {// ελεγχος εγκυρότητας για περιγραφη ζωου
		if (description==null || description.trim().isEmpty()) {
			throw new IllegalArgumentException("παρακαλω συμπλιρώστε την περιγραφη");
		}
		this.description=description;
	}
	public String getDescription() {
		return this.description;
	}
	
	public MedicalRecord getMedicalRecord() {
		return this.medicalrecord;
	}

}
=======
 
}	
	
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
