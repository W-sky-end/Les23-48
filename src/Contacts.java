import java.io.Serializable;

public class Contacts implements Serializable {
    private String firstName;
    private String lastName;
    private int phone;

    public Contacts(String firstName, String lastName, int phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Contacts : " +
                "firstName : " + firstName  +
                "lastName : " + lastName  +
                "phone : " + phone ;
    }
}
