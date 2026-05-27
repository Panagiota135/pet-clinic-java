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
		this.id=id;
	}
	public int getId() {
		return this.id;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return this.name;
	}
	
	public void setAnimalType(String animaltype) {
		this.animaltype=animaltype;
	}
	public String getAnimalType() {
		return this.animaltype;
	}
	
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return this.age;
	}
	
	public void setDescription(String description) {
		this.description=description;
	}
	public String getDiscription() {
		return this.description;
	}

}
