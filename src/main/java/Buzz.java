import java.util.Scanner;

public class Buzz {
    //Declare Scanner as a class-level variable
    private static final Scanner scanner = new Scanner(System.in);

    //Class-level variables
    private static final Task[] tasks = new Task[100];
    private static int taskCount = 0;

    public static void main(String[] args) {
        greet();

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            // Split the input into command and argument
            String[] parts = input.split(" ", 2);  // Split into 2 parts: command and the rest
            String command = parts[0].toLowerCase();  // Extract the command

            String argument;
            if (parts.length > 1) {
                argument = parts[1].trim();
            } else {
                argument = "";
            }

            // Handle the command
            switch (command) {
            case "add":
                printLine();
                addTask(argument);
                printLine();
                break;
            case "list":
                printLine();
                listTasks();
                printLine();
                break;
            case "mark":
                printLine();
                markTaskAsDone(argument);
                printLine();
                break;
            case "unmark":
                printLine();
                markTaskAsNotDone(argument);
                printLine();
                break;
            case "bye":
                printLine();
                bye();
                printLine();
                return;  // Exit the method (and program)
            default:
                printLine();
                echo(input);
                System.out.println("Buzz: Try 'add [task]', 'list', 'mark [number]', or 'unmark [number]!");
                printLine();
            }
        }
    }

    // Helper methods
    public static void echo(String input) {
        System.out.println("Buzz: " + input);
    }

    public static void greet() {
        System.out.println("Buzz: Hey there! I'm Buzz... not Buzz Lightyear, okay? I'm the REAL Buzz from Brawl Stars! \uD83D\uDC1D");
        System.out.println("Buzz: I'm here to chat, drop some knowledge, and maybe flex my brawler skills.");
        System.out.println();
    }

    public static void printLine() {
        System.out.println("-------------------------------------");
    }

    public static void bye() {
        System.out.println("Buzz: Alright back to Brawl Stars :] byebye!");
    }

    public static void addTask(String task) {
        if (taskCount < 100) {
            tasks[taskCount] = new Task(task);
            taskCount += 1;
            System.out.println("Buzz: Added: " + task);
        } else {
            System.out.println("Buzz: Sorry, I can't add more tasks. My task list is full! Go play Brawl Stars or something.");
        }
    }

    //Reworked listTasks method
    public static void listTasks() {
        if (taskCount == 0) {
            System.out.println("Buzz: You have no tasks in your list. Add some using 'add [task]'.");
        } else {
            System.out.println("Buzz: Here are the tasks in your list:");
            for (int i = 1; i <= taskCount; i++) {
                System.out.println(i + ".[" + tasks[i - 1].getStatusIcon() + "] " + tasks[i - 1].getDescription());
            }
        }
    }

    //Added Features
    public static void markTaskAsDone(String taskNumberStr) {
        try {
            int taskNumber = Integer.parseInt(taskNumberStr) - 1; // Convert to 0-based index
            if (taskNumber >= 0 && taskNumber < taskCount) {
                tasks[taskNumber].markAsDone();
                System.out.println("Buzz: I've marked this task as done, 1 less task to playing Brawl Stars!");
                System.out.println("[" + tasks[taskNumber].getStatusIcon() + "] " + tasks[taskNumber].getDescription());
            } else {
                System.out.println("Buzz: Invalid task number!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Buzz: Please provide a valid task number.");
        }
    }

    public static void markTaskAsNotDone(String taskNumberStr) {
        try {
            int taskNumber = Integer.parseInt(taskNumberStr) - 1; // Convert to 0-based index
            if (taskNumber >= 0 && taskNumber < taskCount) {
                tasks[taskNumber].markAsUndone();
                System.out.println("Buzz: OK, I've unmarked this task, ugh I guess u better do it now.");
                System.out.println("[" + tasks[taskNumber].getStatusIcon() + "] " + tasks[taskNumber].getDescription());
            } else {
                System.out.println("Buzz: Invalid task number!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Buzz: Please provide a valid task number.");
        }
    }
}




