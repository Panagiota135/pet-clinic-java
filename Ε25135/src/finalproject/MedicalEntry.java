package finalproject;
import java.util.Date;
import java.io.Serializable;

public interface MedicalEntry extends Serializable{
	public Date getDate();
    public String getDescription();
    public Vet getVet();
    public String toString();
}
