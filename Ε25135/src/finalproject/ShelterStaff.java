package finalproject;
<<<<<<< HEAD
=======

import java.io.Serializable;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git

<<<<<<< HEAD
public class ShelterStaff extends User{
	private static final long serialVersionUID = 1L;
	
	ShelterStaff(String username,String password,String name,String lastname,String phonenumber,String email){
		super(username,password,name,lastname,phonenumber,email);
	}
=======
public class ShelterStaff extends User implements Serializable {
    
    private static final long serialVersionUID = 1L;
>>>>>>> branch 'master' of https://github.com/Panagiota135/FinalProject.git

    // Public constructor που δέχεται String για password και τηλέφωνο
    public ShelterStaff(String username, String password, String name, String lastname, String phonenumber, String email) {
        super(username, password, name, lastname, phonenumber, email);
    }
}
