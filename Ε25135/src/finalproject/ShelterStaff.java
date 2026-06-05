package finalproject;
import java.io.Serializable;

public class ShelterStaff extends User implements Serializable{
	private static final long serialVersionUID = 1L;
	ShelterStaff(String username,String password,String name,String lastname,String phonenumber,String email){
		super(username,password,name,lastname,phonenumber,email);
	}

}
