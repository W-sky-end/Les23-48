
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;


public class SaveContact {
    private static final String FILE_NAME = "contacts.dat";

    public static void save(List<Contacts> contact) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(contact);
            System.out.println("Contact saved to " + FILE_NAME);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
