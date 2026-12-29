import java.util.HashMap;
import java.util.Map;

/**
 * Provides the core catalogue operations: add, issue and return books.
 */
public class LibraryService {

    private final Map<String, Integer> catalogue = new HashMap<>(); // title -> copies available

    /** Creates an empty library catalogue. */
    public LibraryService() {
        // nothing to initialise: the catalogue starts empty
    }

    /**
     * Adds copies of a book to the catalogue.
     *
     * @param title  the title of the book to add
     * @param copies the number of copies being added
     * @return the total number of copies of title now in the catalogue
     */
    public int addBook(String title, int copies) {
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Issues one copy of the given title and returns the copies remaining.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining after the issue
     * @throws BookUnavailableException if no copies are available
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            // checked exception: the caller must handle the "no copies left" case
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Returns one copy of the given title to the catalogue.
     *
     * @param title the title of the book being returned
     * @return the number of copies available after the return
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}
