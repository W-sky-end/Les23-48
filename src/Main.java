import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final String FILE_NAME = "contacts.dat";

    public static void main(String[] args) {
        List<Contacts> contact = new ArrayList<>();
        contact.add(new Contacts("Vadim", "Kiri", 806325));
        contact.add(new Contacts("Mia", "Kiri", 806324));
        contact.add(new Contacts("Emergency", " ", 911));

        SaveContact.save(contact);

        List<Contacts> loaded = LoadContact.load();
        loaded.forEach(System.out::println);


            List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
            nums.stream().filter(x -> x % 2 == 0).forEach(System.out::println);

            List<String> names = List.of("Vadim", "Kiri", "Mia", "Emergency");
            names.stream().filter(n -> n.length() >= 5).forEach(System.out::println);


    }
}
