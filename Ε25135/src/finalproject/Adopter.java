package finalproject;
import java.io.Serializable;


public class Adopter extends User  implements Serializable{
	private static final long serialVersionUID = 1L;
   
	private String address;
	private int age;
	private String profile;
<<<<<<< HEAD
    public Adopter(String username,String password,String name,String lastname,String phonenumber,String email,String address,int age,String profile) {
=======
	public Adopter(String username,String password,String name,String lastname,String phonenumber,String email,String address,int age,String profile) {
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
		super(username,password,name,lastname,phonenumber,email);
		this.setAddress(address);
		this.setAge(age);
		this.setProfile(profile);
	}
	//setters και getters της κλασης 
	public String getAddress() {
		return this.address;
		}
	public void setAddress(String address) {// ελεγχος εγκυροτητας για διευθυνση
		if (address==null || address.trim().isEmpty()) {
			throw new IllegalArgumentException("η διευθυνση δεν πρεπει να ειναι κενη");
		}
		this.address = address;
	}
	public int getAge() {
		return this.age;
	}
	public void setAge(int age) {// ελεγχος εγκυρότητας για ηλικια
		if(age<18 || age>100) {
			throw new IllegalArgumentException("μη εγκυρη ηλικια");
		}
		this.age = age;
	}
	public String getProfile() {
		return this.profile;
	}
	public void setProfile(String profile) {// ελεγχος εγκυρότητας για προφιλ
		if (profile==null || profile.trim().isEmpty()) {
			throw new IllegalArgumentException("πρεπει να γραψετε κατι στο ποφιλ");
		}
		this.profile = profile;
	}

}
