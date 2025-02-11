import java.util.ArrayList;
import java.util.Scanner;

public class Harry {
    private static final String LINE_SEPARATOR = "____________________________________________________________";
    private static final ArrayList<Task> tasks = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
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

            switch (command) {
                case "bye":
                    printExitMessage();
                    return;
                case "list":
                    displayTaskList();
                    break;
                case "mark":
                    if (inputParts.length > 1) {
                        markTaskAsDone(inputParts[1]);
                    } else {
                        printInvalidCommand("mark [task number]");
                    }
                    break;
                case "unmark":
                    if (inputParts.length > 1) {
                        unmarkTask(inputParts[1]);
                    } else {
                        printInvalidCommand("unmark [task number]");
                    }
                    break;
                case "todo":
                    if (inputParts.length > 1) {
                        addTask(new Todo(inputParts[1]));
                    } else {
                        printInvalidCommand("todo [description]");
                    }
                    break;
                case "deadline":
                    if (inputParts.length > 1 && inputParts[1].contains("/by ")) {
                        String[] details = inputParts[1].split(" /by ", 2);
                        addTask(new Deadline(details[0], details[1]));
                    } else {
                        printInvalidCommand("deadline [description] /by [time]");
                    }
                    break;
                case "event":
                    if (inputParts.length > 1 && inputParts[1].contains("/from ") && inputParts[1].contains("/to ")) {
                        String[] details = inputParts[1].split(" /from | /to ");
                        addTask(new Event(details[0], details[1], details[2]));
                    } else {
                        printInvalidCommand("event [description] /from [start time] /to [end time]");
                    }
                    break;
                default:
                    System.out.println("Unknown command. Please try again.");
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

    private static void markTaskAsDone(String taskIndexStr) {
        try {
            int taskIndex = Integer.parseInt(taskIndexStr) - 1;
            if (isValidTaskIndex(taskIndex)) {
                tasks.get(taskIndex).markAsDone();
                System.out.println(LINE_SEPARATOR);
                System.out.println(" Nice! I've marked this task as done:");
                System.out.println(" " + tasks.get(taskIndex));
                System.out.println(LINE_SEPARATOR);
            } else {
                System.out.println(" Invalid task number.");
            }
        } catch (NumberFormatException e) {
            printInvalidCommand("mark [task number]");
        }
    }

    private static void unmarkTask(String taskIndexStr) {
        try {
            int taskIndex = Integer.parseInt(taskIndexStr) - 1;
            if (isValidTaskIndex(taskIndex)) {
                tasks.get(taskIndex).markAsNotDone();
                System.out.println(LINE_SEPARATOR);
                System.out.println(" OK, I've marked this task as not done yet:");
                System.out.println(" " + tasks.get(taskIndex));
                System.out.println(LINE_SEPARATOR);
            } else {
                System.out.println(" Invalid task number.");
            }
        } catch (NumberFormatException e) {
            printInvalidCommand("unmark [task number]");
        }
    }

    private static boolean isValidTaskIndex(int index) {
        return index >= 0 && index < tasks.size();
    }

    private static void addTask(Task task) {
        tasks.add(task);
        System.out.println(LINE_SEPARATOR);
        System.out.println(" Got it. I've added this task:");
        System.out.println("   " + task);
        System.out.println(" Now you have " + tasks.size() + " tasks in the list.");
        System.out.println(LINE_SEPARATOR);
    }

    private static void printInvalidCommand(String correctFormat) {
        System.out.println(" Invalid command. Use: " + correctFormat);
    }
}





