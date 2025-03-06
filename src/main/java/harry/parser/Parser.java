package harry.parser;

import harry.command.*;
import harry.exception.HarryException;
import harry.task.Todo;
import harry.task.Event;
import harry.task.Deadline;

/**
 * Parses user input and returns the corresponding command.
 */
public class Parser {

    /**
     * Parses user input and returns a Command object.
     *
     * @param userInput The user input string.
     * @return The corresponding Command object.
     * @throws HarryException If the command is invalid.
     */
    public static Command parse(String userInput) throws HarryException {
        String[] parts = userInput.split(" ", 2);
        String commandType = parts[0];

        switch (commandType) {
            case "bye":
                return new ExitCommand();
            case "list":
                return new ListCommand();
            case "mark":
                return new MarkCommand(Integer.parseInt(parts[1]) - 1);
            case "unmark":
                return new UnmarkCommand(Integer.parseInt(parts[1]) - 1);
            case "delete":
                return new DeleteCommand(Integer.parseInt(parts[1]) - 1);
            case "todo":
                if (parts.length < 2 || parts[1].trim().isEmpty()) {
                    throw new HarryException("OOPS!!! Invalid command. Use: todo [description]");
                }
                return new AddCommand(new Todo(parts[1]));
            case "deadline":
                if (parts.length < 2 || !parts[1].contains(" /by ")) {
                    throw new HarryException("OOPS!!! Invalid command. Use: deadline [description] /by [time]");
                }
                String[] details = parts[1].split(" /by ", 2);
                return new AddCommand(new Deadline(details[0], details[1]));
            case "event":
                if (parts.length < 2 || !parts[1].contains(" /from ") || !parts[1].contains(" /to ")) {
                    throw new HarryException("OOPS!!! Invalid command. Use: event [description] /from [start time] /to [end time]");
                }
                String[] eventDetails = parts[1].split(" /from | /to ", 3);
                return new AddCommand(new Event(eventDetails[0], eventDetails[1], eventDetails[2]));
            default:
                throw new HarryException("OOPS!!! Unknown command. Please try again.");
        }
    }
}

