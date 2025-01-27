import java.util.Scanner;

public class Buzz {
    //Declare Scanner as a class-level variable
    private static final Scanner scanner = new Scanner(System.in);

    //Class-level variables
    private static final String[] tasks = new String[100];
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
            case "bye":
                printLine();
                bye();
                printLine();
                return;  // Exit the method (and program)
            default:
                printLine();
                echo(input);
                System.out.println("Buzz: Try 'add [task]' or 'list'!");
                printLine();
            }
        }
    }

    // Helper methods
    public static void echo(String input) {
        System.out.println("Buzz: " + input);
    }

    public static void echoTask(String input) {
        System.out.println("Added: " + input);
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
            tasks[taskCount] = task;
            taskCount += 1;
            System.out.println("Buzz: Added: " + task);
        } else {
            System.out.println("Buzz: Sorry, I can't add more tasks. My task list is full!");
        }
    }

    public static void listTasks() {
        if (taskCount == 0) {
            System.out.println("Buzz: You have no tasks in your list. Add some using 'add [task]'.");
        } else {
            System.out.println("Buzz: Here are the tasks in your list:");
            for (int i = 0; i < taskCount; i++) {
                System.out.println(i + 1 + ". " + tasks[i]);
            }
        }
    }
}



