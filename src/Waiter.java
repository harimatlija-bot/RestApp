import java.util.Date;

public class Waiter {
    private int id;
    private String emer;
    private String birthdate;
    private String turni;

    public Waiter (int id, String emer, String birthdate, String turni) {
        this.id = id;
        this.emer = emer;
        this.birthdate = birthdate;
        this.turni = turni;
    }
    public int getId() {
        return id;
    }
    public String getEmer() {
        return emer;
    }
    public String getBirthdate() {
        return birthdate;
    }
    public String getTurni() {
        return turni;
    }
}
