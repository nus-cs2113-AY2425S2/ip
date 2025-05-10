package harry.parser;

import harry.command.AddCommand;
import harry.command.Command;
import harry.command.DeleteCommand;
import harry.command.ExitCommand;
import harry.command.FindByDateCommand;
import harry.command.FindCommand;
import harry.command.ListCommand;
import harry.command.MarkCommand;
import harry.command.UnmarkCommand;
import harry.exception.HarryException;
import harry.task.Todo;
import harry.task.Event;
import harry.task.Deadline;
import java.time.LocalDate;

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
                    throw new HarryException("OOPS!!! Invalid command. Use: deadline [description] " +
                            "/by [date] [time]");
                }
                String[] details = parts[1].split(" /by ", 2);
                return new AddCommand(new Deadline(details[0], details[1]));
            case "event":
                if (parts.length < 2 || !parts[1].contains(" /from ") || !parts[1].contains(" /to ")) {
                    throw new HarryException("OOPS!!! Invalid command. Use: event [description] " +
                            "/from [date] [start time] /to [date] [end time]");
                }
                String[] eventDetails = parts[1].split(" /from | /to ", 3);
                return new AddCommand(new Event(eventDetails[0], eventDetails[1], eventDetails[2]));
            case "find":
                if (parts.length < 2) {
                    throw new HarryException("Please specify a keyword to search. Use: find [keyword]");
                }
                return new FindCommand(parts[1]);
            case "findByDate":
                if (parts.length < 2 || parts[1].trim().isEmpty()) {
                    throw new HarryException("Oops! Please specify a date. Use: findByDate [yyyy-MM-dd]");
                }
                try {
                    LocalDate date = LocalDate.parse(parts[1]);
                    return new FindByDateCommand(date);
                } catch (Exception e) {
                    throw new HarryException("Oops! Invalid date format. Please use 'yyyy-MM-dd'.");
                }
            default:
                throw new HarryException("OOPS!!! Unknown command. Please try again.");
        }
    }
}

