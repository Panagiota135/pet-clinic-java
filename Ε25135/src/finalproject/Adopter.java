package finalproject;
import java.io.Serializable;


public class Adopter extends User  implements Serializable{
	private static final long serialVersionUID = 1L;
   
	private String address;
	private int age;
	private String profile;
    public Adopter(String username,String password,String name,String lastname,String phonenumber,String email,String address,int age,String profile) {
		super(username,password,name,lastname,phonenumber,email);
		this.setAddress(address);
		this.setAge(age);
		this.setProfile(profile);
	}
	
	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getAge() {
		return this.age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getProfile() {
		return this.profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	

}
