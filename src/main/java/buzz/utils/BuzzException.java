
package buzz.utils;

/**
 * Represents a custom exception for the Buzz application.
 * This exception is used to indicate errors specific to Buzz's operations.
 */
public class BuzzException extends Exception {
    public BuzzException(String message) {
        super("Buzz: ZZZ... " + message);
    }
}
