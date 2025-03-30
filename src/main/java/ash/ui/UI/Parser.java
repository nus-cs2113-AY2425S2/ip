package ash.ui.UI;

/**
 * Parses user input to extract relevant information for different task types.
 */
public class Parser {

    /**
     * Parses a ToDo task input and extracts the task description.
     *
     * Expected format: "todo TASK_DESCRIPTION"
     *
     * @param input the user input string
     * @return the extracted task description
     * @throws IllegalArgumentException if input is invalid
     */
    public String parseToDo(String input) {
        validateInput(input, 5);
        return input.substring(5).trim();
    }

    /**
     * Parses a Deadline task input and extracts the task description and deadline.
     *
     * Expected format: "deadline TASK_DESCRIPTION /DEADLINE"
     *
     * @param input the user input string
     * @return an array containing task description and deadline
     * @throws IllegalArgumentException if input is invalid
     */
    public String[] parseDeadline(String input) {
        validateInput(input, 9);
        return input.substring(9).trim().split("/", 2);
    }

    /**
     * Parses an Event task input and extracts the task description, start time, and end time.
     *
     * Expected format: "event TASK_DESCRIPTION /START /END"
     *
     * @param input the user input string
     * @return an array containing task description, start time, and end time
     * @throws IllegalArgumentException if input is invalid
     */
    public String[] parseEvent(String input) {
        validateInput(input, 6);
        return input.substring(6).trim().split("/", 3);
    }

    /**
     * Parses the user input to extract a search keyword.
     *
     * Expected format: "find KEYWORD"
     *
     * @param input the user input string
     * @return the extracted keyword
     * @throws IllegalArgumentException if input is invalid
     */
    public String parseKeyword(String input) {
        validateInput(input, 5);
        return input.substring(5).trim();
    }

    /**
     * Validates that the input is long enough to avoid StringIndexOutOfBoundsException.
     *
     * @param input the user input string
     * @param minLength the minimum required length of the input
     * @throws IllegalArgumentException if the input is too short
     */
    private void validateInput(String input, int minLength) {
        if (input == null || input.length() < minLength) {
            throw new IllegalArgumentException("Invalid input: " + input);
        }
    }
}
