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
	 public User(String username,String password,String name,String lastname,String phonenumber,String email) {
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
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return this.password;
	}
	public void setPassword(String  password) {
		this.password = password;
	}
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLastname() {
		return this.lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getPhonenumber() {
		return this.phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}
	public String getEmail() {
		return this.email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	

}

