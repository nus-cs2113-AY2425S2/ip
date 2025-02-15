package buzz;

import buzz.features.Deadline;
import buzz.features.Event;
import buzz.features.Task;
import buzz.features.Todo;

import java.util.Scanner;
import java.util.ArrayList;

public class Buzz {
    //Declare Scanner as a class-level variable
    private static final Scanner scanner = new Scanner(System.in);
    public static final String NEW_LINE = System.lineSeparator();
    public static final String SPACE = "      ";
    public static final int INDEX_OFFSET = 1;


    //Class-level variables
    private static final ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        greet();

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            try {
                ProcessInput(input);
            } catch (Exception e) {
                printLine();
                System.out.println(e.getMessage());
                printLine();
            }
        }
    }


    // Helper Methods
    public static void ProcessInput(String input) throws BuzzException {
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
        case "todo":
            if (argument.isEmpty()) {
                throw new BuzzException("The description of a todo cannot be empty. Try: todo [task]");
            }
            printLine();
            addTask(new Todo(argument));
            printLine();
            break;

        case "event":
            printLine(); // Prints a separator line
            handleEvent(argument);
            printLine();
            break;

        case "deadline":
            printLine();
            handleDeadline(argument);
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
        case "delete":
            printLine();
            deleteTask(argument);
            printLine();
            break;
        default:
            throw new BuzzException("I don't recognize that command! Try 'list', 'todo [task]', 'event [task] from [start] to [end]', 'deadline [task] by [date]', or 'delete [task number]'.");
        }
    }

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

    //Using Polymorphism to add different types of tasks
    public static void addTask(Task task) throws BuzzException {
        if (task == null) {
            throw new BuzzException("Invalid task! Something went wrong while adding it.");
        }

        tasks.add(task);
        System.out.println("Buzz: Added: " + task + NEW_LINE + SPACE + "Now you have " + tasks.size() + " tasks in the list.");
    }

    /*Reworked listTasks method to use the toString method in the Task class
    Just call tasks[i-1] instead of tasks[i-1].getDescription()
    System.out.println() will implicitly invoke the toString method
    If task and its subclasses have a toString method, it will be called, and the correctly formatted output will be printed*/
    public static void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Buzz: You have no tasks in your list.");
        } else {
            System.out.println("Buzz: Here are the tasks in your list:");
            for (int i = 1; i <= tasks.size(); i += 1) {
                System.out.println((i) + ". " + tasks.get(i - INDEX_OFFSET));
            }
        }
    }

    //Added Features
    public static void markTaskAsDone(String taskNumberStr) throws BuzzException {
        try {
            int taskNumber = Integer.parseInt(taskNumberStr) - 1; // Convert to 0-based index
            if (taskNumber >= 0 && taskNumber < tasks.size()) {
                tasks.get(taskNumber).markAsDone();
                System.out.println("Buzz: I've marked this task as done, 1 less task to playing Brawl Stars!");
                System.out.println(tasks.get(taskNumber)); //Reworked to use the toString method in the Task class, as well as overriding "toString()" of subclasses
            } else {
                throw new BuzzException("Invalid task number! Enter a number between 1 and " + tasks.size());

            }
        } catch (NumberFormatException e) {
            throw new BuzzException("Please provide a valid task number.");

        }
    }

    public static void markTaskAsNotDone(String taskNumberStr) throws BuzzException {
        try {
            int taskNumber = Integer.parseInt(taskNumberStr) - 1; // Convert to 0-based index
            if (taskNumber >= 0 && taskNumber < tasks.size()) {
                tasks.get(taskNumber).markAsUndone();
                System.out.println("Buzz: OK, I've unmarked this task, ugh I guess u better do it now.");
                System.out.println(tasks.get(taskNumber)); //Reworked to use the toString method in the Task class, as well as overriding "toString()" of subclasses
            } else {
                throw new BuzzException("Invalid task number! Enter a number between 1 and " + tasks.size());
            }
        } catch (NumberFormatException e) {
            //Catch block to handle NumberFormatException
            throw new BuzzException("Please provide a valid task number.");
        }
    }

    public static void handleEvent(String argument) throws BuzzException {
        // Splitting the argument to extract the event description and time details
        String[] eventDetails = argument.split(" from ", 2);
        if (eventDetails.length < 2) {
            throw new BuzzException("Invalid event format! Use: event [description] from [start time] to [end time]" + NEW_LINE);
        }

        String[] eventTimeRange = eventDetails[1].split(" to ", 2);
        if (eventTimeRange.length < 2) {
            throw new BuzzException("Invalid event format! Missing 'to [end time]'. Example: event Meeting from 2PM to 4PM" + NEW_LINE);
        }
        String eventDescription = eventDetails[0];
        String startTime = eventTimeRange[0];
        String endTime = eventTimeRange[1];

        addTask(new Event(eventDescription, startTime, endTime));
    }

    public static void handleDeadline(String argument) throws BuzzException {
        // Splitting the argument to extract the task description and due date
        String[] deadlineDetails = argument.split(" by ", 2);
        if (deadlineDetails.length < 2) {
            throw new BuzzException("Invalid deadline format! Use: deadline [description] by [due date]. Example: deadline Homework by Friday" + NEW_LINE);
        }

        String taskDescription = deadlineDetails[0];
        String dueDate = deadlineDetails[1];

        addTask(new Deadline(taskDescription, dueDate));
    }
    public static void deleteTask(String taskNumberStr) throws BuzzException {
        try {
            int taskNumber = Integer.parseInt(taskNumberStr) - 1; // Convert to 0-based index
            if (taskNumber >= 0 && taskNumber < tasks.size()) {
                Task removedTask = tasks.remove(taskNumber);
                System.out.println("Buzz: Noted. I've removed this task:");
                System.out.println("      " + removedTask);
                System.out.println("      Now you have " + tasks.size() + " tasks in the list.");
            } else {
                throw new BuzzException("Invalid task number! Enter a number between 1 and " + tasks.size());
            }
        } catch (NumberFormatException e) {
            throw new BuzzException("Please provide a valid task number.");
        }
    }

}




