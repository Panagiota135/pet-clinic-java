package finalproject;

import java.io.Serializable;

public class Vet extends User implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Public constructor με String για password και τηλέφωνο
    public Vet(String username, String password, String name, String lastname, String phonenumber, String email) {
        super(username, password, name, lastname, phonenumber, email);
    }
}
