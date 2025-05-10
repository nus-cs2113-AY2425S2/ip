package buzz.utils;

import buzz.features.Deadline;
import buzz.features.Event;
import buzz.features.Task;
import buzz.features.TaskList;
import buzz.features.Todo;

import java.io.IOException;
import java.util.Scanner;

/**
 * The Parser class is responsible for processing user input and delegating
 * commands to the appropriate methods to manage tasks.
 */

public class Parser {
    /**
     * Processes the user input command and executes the corresponding task operation.
     *
     * @param input the raw input string entered by the user
     * @param tasks the current TaskList containing all tasks
     * @param ui    the user interface object for interacting with the user
     * @throws BuzzException if the input command is invalid or task processing fails
     */
    public void processInput(String input, TaskList tasks, Ui ui) throws BuzzException {
        String[] parts = input.split(" ", 2);
        String command = parts[0].toLowerCase();
        String argument = parts.length > 1 ? parts[1].trim() : "";

        switch (command) {
        case "todo":
            if (argument.isEmpty()) {
                throw new BuzzException("The description of a todo cannot be empty. Try: todo [task]");
            }
            addTask(new Todo(argument), tasks, ui);
            break;
        case "event":
            handleEvent(argument, tasks, ui);
            break;
        case "deadline":
            handleDeadline(argument, tasks, ui);
            break;
        case "list":
            ui.listTasks(tasks.getTasks(), tasks.getSize());
            break;
        case "mark":
            markTaskAsDone(argument, tasks, ui);
            break;
        case "unmark":
            markTaskAsNotDone(argument, tasks, ui);
            break;
        case "delete":
            deleteTask(argument, tasks, ui);
            break;
        case "reset":
            resetTasks(tasks, ui);
            break;
        case "find":
            findTasks(argument, tasks, ui);
            break;
        case "bye":
            ui.goodbye();
            System.exit(0);
            break;
        default:
            throw new BuzzException("Buzz: I don't recognize that command! Try 'list', 'todo [task]', 'event [task] from [start] to [end]', 'deadline [task] by [date]', or 'delete [task number]'.");
        }
    }

    /**
     * Adds a new task to the task list, saves it to storage, and updates the UI.
     *
     * @param task  the task to be added
     * @param tasks the current TaskList
     * @param ui    the user interface for feedback
     * @throws BuzzException if adding the task fails
     */
    private void addTask(Task task, TaskList tasks, Ui ui) throws BuzzException {
        tasks.add(task);
        try {
            Storage.appendTaskToStorage(task);
            ui.taskAdded(task, tasks.getSize());
        } catch (IOException e) {
            ui.showMessage("Buzz: Couldn't save task! " + e.getMessage());
        }
    }

    private void markTaskAsDone(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
        int taskNumber = Integer.parseInt(taskNumberStr) - 1;
        tasks.markTaskAsDone(taskNumber, ui);
    }

    private void markTaskAsNotDone(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
        int taskNumber = Integer.parseInt(taskNumberStr) - 1;
        tasks.markTaskAsNotDone(taskNumber, ui);
    }

    private void deleteTask(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
        int taskNumber = Integer.parseInt(taskNumberStr) - 1;
        tasks.deleteTask(taskNumber, ui);
    }

    /**
     * Resets the current task list after confirming the reset action with the user.
     *
     * <p>The user is prompted for confirmation. The reset is only executed if the user inputs "BUZZ".
     * Otherwise, the reset is cancelled.</p>
     *
     * @param tasks the current TaskList to be reset
     * @param ui    the user interface for interaction and feedback
     */
    private void resetTasks(TaskList tasks, Ui ui) {
        ui.confirmReset();
        Scanner scanner = new Scanner(System.in);
        String confirmation = scanner.nextLine().trim();

        if (!confirmation.equalsIgnoreCase("BUZZ")) {
            ui.showMessage("Buzz: Reset cancelled. Your tasks are safe. ✅");
            return;
        }

        tasks.resetTasks(ui);
    }

    /**
     * Processes the input for an event command, validates its format, and adds the event task.
     *
     * <p>The expected format is: event [description] from [start] to [end].</p>
     *
     * @param argument the argument string containing event details
     * @param tasks    the current TaskList
     * @param ui       the user interface for feedback
     * @throws BuzzException if the event command format is invalid
     */
    private void handleEvent(String argument, TaskList tasks, Ui ui) throws BuzzException {
        String[] details = argument.split(" from ", 2);
        if (details.length < 2) {
            throw new BuzzException("Invalid event format! Use: event [desc] from [start] to [end]");
        }
        String[] times = details[1].split(" to ", 2);
        if (times.length < 2) {
            throw new BuzzException("Invalid event format! Missing 'to [end]'.");
        }
        addTask(new Event(details[0], times[0], times[1]), tasks, ui);
    }

    /**
     * Processes the input for a deadline command, validates its format, and adds the deadline task.
     *
     * <p>The expected format is: deadline [description] by [due date].</p>
     *
     * @param argument the argument string containing deadline details
     * @param tasks    the current TaskList
     * @param ui       the user interface for feedback
     * @throws BuzzException if the deadline command format is invalid
     */
    private void handleDeadline(String argument, TaskList tasks, Ui ui) throws BuzzException {
        String[] details = argument.split(" by ", 2);
        if (details.length < 2) {
            throw new BuzzException("Invalid deadline format! Use: deadline [description] by [due date]");
        }
        addTask(new Deadline(details[0], details[1]), tasks, ui);
    }


    /**
     * Finds and displays tasks that contain the given keyword in their description.
     *
     * @param keyword the search term to filter tasks
     * @param tasks   the current TaskList
     * @param ui      the user interface for displaying search results
     * @throws BuzzException if the keyword is empty
     */
    private void findTasks(String keyword, TaskList tasks, Ui ui) throws BuzzException {
        if (keyword.isEmpty()) {
            throw new BuzzException("Please provide a keyword to search for. Usage: find [keyword]");
        }

        boolean found = false;
        int matchNumber = 1;

        Task[] allTasks = tasks.getTasks();
        for (int i = 0; i < tasks.getSize(); i++) {
            Task task = allTasks[i];
            if (task.getDescription().toLowerCase().contains(keyword.toLowerCase())) {
                // Print header only once when the first match is found
                if (!found) {
                    ui.showMessage("Here are the matching tasks in your list:");
                    found = true;
                }
                System.out.println(matchNumber + ". " + task.toString());
                ui.printLine();
                matchNumber++;
            }
        }

        if (!found) {
            ui.showMessage("No matching tasks found.");
        }
        ui.printLine();
    }

}


