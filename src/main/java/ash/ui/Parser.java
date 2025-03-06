package ash.ui;

/**
 * Parses user input to extract relevant information for different task types.
 */
public class Parser {
    /**
     * Parses a ToDo task input.
     *
     * @param input the user input string
     * @return the extracted task description
     */

    public String parseToDo(String input) {

        return input.substring(5);
    }

    /**
     * Parses a Deadline task input.
     *
     * @param input the user input string
     * @return an array containing task description and deadline
     */

    public String[] parseDeadline(String input) {
        return input.substring(9).split("/", 2);
    }

    /**
     * Parses an Event task input.
     *
     * @param input the user input string
     * @return an array containing task description, start, and end time
     */
    public String[] parseEvent(String input) {
        return input.substring(6).split("/", 3);
    }

    public String parseFindKeyword(String input) {
        String keyword = input.substring(6);
        return keyword;
    }
}
