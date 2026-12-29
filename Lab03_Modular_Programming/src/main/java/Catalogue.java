import java.util.ArrayList;
import java.util.List;

/** Version B of the cohesion / coupling example: no hidden static state. */
public class Catalogue {

    public static List<String> addItem(List<String> catalogue, String title) {
        catalogue.add(title);
        return catalogue;
    }

    public static int itemCount(List<String> catalogue) {
        return catalogue.size();
    }

    public static void main(String[] args) {
        List<String> books = new ArrayList<>();
        addItem(books, "Clean Code");
        addItem(books, "The Pragmatic Programmer");
        System.out.println("Items in catalogue: " + itemCount(books));
    }
}
