/** Thrown when a book cannot be issued because no copies of it are available. */
public class BookUnavailableException extends Exception {
    public BookUnavailableException(String message) {
        super(message);
    }
}
