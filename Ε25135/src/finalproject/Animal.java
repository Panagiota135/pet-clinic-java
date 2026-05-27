package finalproject;

public class Animal {
	private int id;
	private String name;
	private String animaltype;
	private int age;
	MedicalRecord m = new MedicalRecord();
	Animal(int id,String name,String animalType,int age) {
		setId(id);
		setName(name);
		setAnimaltype(animalType);
		setAge(age);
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
	public String getAnimaltype() {
		return animaltype;
	}
	public void setAnimaltype(String animaltype) {
		this.animaltype = animaltype;
	}
	public int getAge() {
		return this.age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
 
}
