package finalproject;
import java.io.Serializable;



public abstract class User implements Serializable{
	private static final long serialVersionUID = 1L;
	private String username;
	private int password;
	private String name;
	private String lastname;
	private int phonenumber;
	private String email;
	User(String username,int password,String name,String lastname,int phonenumber,String email) {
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
	public int getPassword() {
		return this.password;
	}
	public void setPassword(int password) {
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
	public int getPhonenumber() {
		return this.phonenumber;
	}
	public void setPhonenumber(int phonenumber) {
		this.phonenumber = phonenumber;
	}
	public String getEmail() {
		return this.email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	

}
}
