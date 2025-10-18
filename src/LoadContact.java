import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;

public class LoadContact {
    private static final String FILE_NAME = "contacts.dat";
@SuppressWarnings("Uncheked")
    public static List<Contacts> load(){
    try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))){
        return (List<Contacts>) ois.readObject();
    } catch (IOException | ClassNotFoundException e) {
        System.out.println(FILE_NAME + " not found");
        return new ArrayList<>();
    }

    }
}
