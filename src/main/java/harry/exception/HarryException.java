package harry.exception;

/**
 * Represents an exception specific to the application.
 */
public class HarryException extends Exception {

    /**
     * Constructs a HarryException with a specified message.
     *
     * @param message The error message.
     */
    public HarryException(String message) {
        super(message);
    }
}
