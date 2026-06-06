package finalproject;
<<<<<<< HEAD
=======

import java.io.Serializable;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git

<<<<<<< HEAD
public class Vet extends User{
	private static final long serialVersionUID = 1L;
		Vet(String username,String password,String name,String lastname,String phonenumber,String email) {
		super(username,password,name,lastname,phonenumber,email);
	}
	
	
=======
public class Vet extends User implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Public constructor με String για password και τηλέφωνο
    public Vet(String username, String password, String name, String lastname, String phonenumber, String email) {
        super(username, password, name, lastname, phonenumber, email);
    }
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git
}
