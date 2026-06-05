package finalproject;
import java.io.Serializable;

public class Animal implements Serializable {
	private static final long serialVersionUID = 1L;
	private int id;
	private String name;
	private String animaltype;
	private int age;
	private String description;
	MedicalRecord m = new MedicalRecord();
	
	Animal(int id,String name, String animaltype, int age, String description){
		this.setId(id);
		this.setName(name);
		this.setAnimalType(animaltype);
		this.setAge(age);
		this.setDescription(description);
	}
	//Setters και Getters της κλασης 
	public void setId(int id) {
		if (id<1000) {// ελεγχος εγκυρότητας για id
				throw new IllegalArgumentException("το id θα πρεπει να εχει τουλαχιστον 4 ψηφια");
			}
		this.id=id;
	}
	public int getId() {
		return this.id;
	}
	
	public void setName(String name) {
		if (name==null || name.trim().isEmpty()) {//ελεγχος εγκυρότητας για ονομα ζωου
			throw new IllegalArgumentException("το ονομα δεν πρεπει να ειναι κενο");
		}
		this.name=name;
	}
	public String getName() {
		return this.name;
	}
	
	public void setAnimalType(String animaltype) {// ελεγχος εγκυρότητας για τυπο ζωου
		if(!animaltype.equals("DOG") && !animaltype.equals("CAT") && !animaltype.equals("BIRD") && !animaltype.equals("RABBIT")){
			throw new IllegalArgumentException("το ζωο μπορει να ειναι μονο:DOG,CAT,BIRD,RABBIT");		
		}
		this.animaltype=animaltype;
	}
	public String getAnimalType() {
		return this.animaltype;
	}
	
	public void setAge(int age) {
		if(age<0 || age>25) {// ελεγχος εγκυρότητας για ηλικια ζωου
			throw new IllegalArgumentException("μη εγκυρη ηλικια ζωου");
		}
		this.age=age;
	}
	public int getAge() {
		return this.age;
	}
	
	public void setDescription(String description) {// ελεγχος εγκυρότητας για περιγραφη ζωου
		if (description==null || description.trim().isEmpty()) {
			throw new IllegalArgumentException("παρακαλω συμπλιρώστε την περιγραφη");
		}
		this.description=description;
	}
	public String getDiscription() {
		return this.description;
	}

}
