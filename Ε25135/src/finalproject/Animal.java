package finalproject;
import java.io.Serializable;



public class Animal implements Serializable {

	private static final long serialVersionUID = 1L;
	private int id;
	private String name;
	private  AnimalType animaltype;
	private int age;
    private MedicalRecord medicalrecord;
	Animal(int id,String name,AnimalType animaltype,int age) {
		this.setId(id);
		this.setName(name);
		this.setAnimaltype(animaltype);
		this.setAge(age);
		this.medicalrecord = new MedicalRecord();
		
	}
	public int getId() {
		return this.id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public AnimalType getAnimaltype() {
		return animaltype;
	}
	public void  setAnimaltype(AnimalType animaltype) {
		this.animaltype = animaltype;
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
	
 
}	
	