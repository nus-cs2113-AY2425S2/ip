package harry;

import harry.task.Task;
import harry.task.Todo;
import harry.task.Deadline;
import harry.task.Event;
import harry.task.Storage;

import java.util.ArrayList;
import java.util.Scanner;

public class Harry {
    private static final String LINE_SEPARATOR = "____________________________________________________________";
    private static final Scanner scanner = new Scanner(System.in);
    private static final Storage storage = new Storage();
    private static ArrayList<Task> tasks;

    public static void main(String[] args) {
        tasks = storage.loadTasks(); // Load tasks from storage
        printWelcomeMessage();
        processUserCommands();
    }

    private static void printWelcomeMessage() {
        System.out.println(LINE_SEPARATOR);
        System.out.println(" Hello! I'm Harry");
        System.out.println(" What can I do for you?");
        System.out.println(LINE_SEPARATOR);
    }

    private static void processUserCommands() {
        while (true) {
            String input = scanner.nextLine().trim();
            String[] inputParts = input.split(" ", 2);
            String command = inputParts[0];

            try {
                switch (command) {
                    case "bye":
                        printExitMessage();
                        return;
                    case "list":
                        displayTaskList();
                        break;
                    case "mark":
                        validateCommandArgs(inputParts, "mark [task number]");
                        markTaskAsDone(inputParts[1]);
                        break;
                    case "unmark":
                        validateCommandArgs(inputParts, "unmark [task number]");
                        unmarkTask(inputParts[1]);
                        break;
                    case "todo":
                        validateCommandArgs(inputParts, "todo [description]");
                        addTask(new Todo(inputParts[1]));
                        break;
                    case "deadline":
                        validateCommandArgs(inputParts, "deadline [description] /by [time]");
                        addDeadline(inputParts[1]);
                        break;
                    case "event":
                        validateCommandArgs(inputParts, "event [description] /from [start time] /to [end time]");
                        addEvent(inputParts[1]);
                        break;
                    case "delete":
                        validateCommandArgs(inputParts, "delete [task number]");
                        deleteTask(inputParts[1]);
                        break;
                    default:
                        throw new HarryException("Unknown command. Please try again.");
                }
            } catch (HarryException e) {
                printErrorMessage(e.getMessage());
            }
        }
    }

    private static void printExitMessage() {
        System.out.println(LINE_SEPARATOR);
        System.out.println(" Bye. Hope to see you again soon!");
        System.out.println(LINE_SEPARATOR);
    }

    private static void displayTaskList() {
        System.out.println(LINE_SEPARATOR);
        System.out.println(" Here are the tasks in your list:");
        if (tasks.isEmpty()) {
            System.out.println(" No tasks added yet.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
        System.out.println(LINE_SEPARATOR);
    }

    private static void markTaskAsDone(String taskIndexStr) throws HarryException {
        int taskIndex = parseTaskIndex(taskIndexStr);
        tasks.get(taskIndex).markAsDone();
        storage.saveTasks(tasks); // Save updated tasks
        System.out.println(LINE_SEPARATOR);
        System.out.println(" Nice! I've marked this task as done:");
        System.out.println(" " + tasks.get(taskIndex));
        System.out.println(LINE_SEPARATOR);
    }

    private static void unmarkTask(String taskIndexStr) throws HarryException {
        int taskIndex = parseTaskIndex(taskIndexStr);
        tasks.get(taskIndex).markAsNotDone();
        storage.saveTasks(tasks); // Save updated tasks
        System.out.println(LINE_SEPARATOR);
        System.out.println(" OK, I've marked this task as not done yet:");
        System.out.println(" " + tasks.get(taskIndex));
        System.out.println(LINE_SEPARATOR);
    }

    private static void addTask(Task task) {
        tasks.add(task);
        storage.saveTasks(tasks); // Save updated tasks
        System.out.println(LINE_SEPARATOR);
        System.out.println(" Got it. I've added this task:");
        System.out.println("   " + task);
        System.out.println(" Now you have " + tasks.size() + " tasks in the list.");
        System.out.println(LINE_SEPARATOR);
    }

    private static void addDeadline(String input) throws HarryException {
        if (!input.contains(" /by ")) {
            throw new HarryException("Invalid Deadline format. Use: deadline [description] /by [time]");
        }
        String[] details = input.split(" /by ", 2);
        addTask(new Deadline(details[0], details[1]));
    }

    private static void addEvent(String input) throws HarryException {
        if (!input.contains(" /from ") || !input.contains(" /to ")) {
            throw new HarryException("Invalid Event format. Use: event [description] /from [start time] /to [end time]");
        }
        String[] details = input.split(" /from | /to ");
        if (details.length < 3) {
            throw new HarryException("Invalid Event format. Use: event [description] /from [start time] /to [end time]");
        }
        addTask(new Event(details[0], details[1], details[2]));
    }

    private static void deleteTask(String taskIndexStr) throws HarryException {
        int taskIndex = parseTaskIndex(taskIndexStr);
        Task removedTask = tasks.remove(taskIndex);
        storage.saveTasks(tasks); // Save updated tasks
        System.out.println(LINE_SEPARATOR);
        System.out.println(" Noted. I've removed this task:");
        System.out.println("   " + removedTask);
        System.out.println(" Now you have " + tasks.size() + " tasks in the list.");
        System.out.println(LINE_SEPARATOR);
    }

    private static int parseTaskIndex(String taskIndexStr) throws HarryException {
        try {
            int taskIndex = Integer.parseInt(taskIndexStr) - 1;
            if (!isValidTaskIndex(taskIndex)) {
                throw new HarryException("Invalid task number. Please enter a valid task number.");
            }
            return taskIndex;
        } catch (NumberFormatException e) {
            throw new HarryException("Invalid task number. Please enter a number.");
        }
    }

    private static boolean isValidTaskIndex(int index) {
        return index >= 0 && index < tasks.size();
    }

    private static void validateCommandArgs(String[] inputParts, String correctFormat) throws HarryException {
        if (inputParts.length < 2 || inputParts[1].trim().isEmpty()) {
            throw new HarryException("Invalid command. Use: " + correctFormat);
        }
    }

    private static void printErrorMessage(String message) {
        System.out.println(LINE_SEPARATOR);
        System.out.println(" OOPS!!! " + message);
        System.out.println(LINE_SEPARATOR);
    }
}







