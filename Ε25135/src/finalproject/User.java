package finalproject;
import java.io.Serializable;

public abstract class User implements Serializable{
	private static final long serialVersionUID = 1L;
	private String username;
	private String password;
	private String name;
	private String lastname;
	private String phonenumber;
	private String email;
	User(String username,String password,String name,String lastname,String phonenumber,String email) {
		this.setUsername(username);
		this.setPassword(password);
		this.setName(name);
		this.setLastname(lastname);
		this.setPhonenumber(phonenumber);
		this.setEmail(email);
	}
	//Setters και Getters των πεδίων
	public String getUsername() {
		return this.username;
	}
	public void setUsername(String username) {//ελεγχος εγκυρότητας usermane
		if (username==null || username.trim().isEmpty()) {
			throw new IllegalArgumentException("το username δεν πρεπει να ειναι κενο");
		}
		this.username = username;
	}
	public String getPassword() {
		return this.password;
	}
<<<<<<< HEAD
	public void setPassword(String password) {//ελεγχος εγκυρότητας password
		if(password==null || password.trim().isEmpty()) {
			throw new IllegalArgumentException("το password δεν μπορει να ειναι κενο");
		}
		if(!password.matches("\\d{4,}")) {
			throw new IllegalArgumentException("το password πρεπει να εχει τουλαχιστον 4 ψηφια");
		}
=======
	public void setPassword(String  password) {
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
		this.password = password;
	}
	public String getName() {
		return this.name;
	}
	public void setName(String name) {//ελεγχος εγκυρότητας ονομστος
		if (name==null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("το name δεν πρεπει να ειναι κενο");
		}
		this.name = name;
	}
	public String getLastname() {
		return this.lastname;
	}
	public void setLastname(String lastname) {// ελεγχος εγκυρότητας επίθετου
		if (lastname==null || lastname.trim().isEmpty()) {
			throw new IllegalArgumentException("το lastname δεν πρεπει να ειναι κενο");
		}
		this.lastname = lastname;
	}
	public String getPhonenumber() {
		return this.phonenumber;
	}
<<<<<<< HEAD
	public void setPhonenumber(String phonenumber) {// ελεγχος εγκυρότητας τηλεφωνου
		if (phonenumber==null || phonenumber.trim().isEmpty()) {
			throw new IllegalArgumentException("ο αριθμος τηλεφωνου δεν πρεπει να ειναι κενος");
		}
		if (!phonenumber.matches("\\d[10]")) {
			throw new IllegalArgumentException("ο αριθμος θα πρεπει να εχει 10 ακριβως στοιχεια");
		}
=======
	public void setPhonenumber(String phonenumber) {
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
		this.phonenumber = phonenumber;
	}
	public String getEmail() {
		return this.email;
	}
	public void setEmail(String email) {// ελεχγος εγκυρότητας email
		if (email==null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("το email δεν πρεπει να ειναι κενο");
		}
		if (!email.contains("@") || !email.contains(".")) {
			throw new IllegalArgumentException("το email πρεπει να περιεχει @ και τελία");
		}
		this.email = email;
	}
	
	
	

}
}
