
package buzz.utils;

public class BuzzException extends Exception {
    public BuzzException(String message) {
        super("Buzz: ZZZ... " + message);
    }
}
