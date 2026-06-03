package finalproject;
import java.io.Serializable;

public class Vet extends User implements Serializable{
<<<<<<< HEAD
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

=======
	private static final long serialVersionUID = 1L;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
	Vet(String username,int password,String name,String lastname,int phonenumber,String email) {
		super(username,password,name,lastname,phonenumber,email);
	}
	
	
}
