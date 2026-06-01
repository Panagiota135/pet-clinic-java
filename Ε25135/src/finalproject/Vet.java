package finalproject;
import java.io.Serializable;

public class Vet extends User implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	Vet(String username,int password,String name,String lastname,int phonenumber,String email) {
		super(username,password,name,lastname,phonenumber,email);
	}
	
}
