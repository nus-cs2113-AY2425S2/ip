package buzz;

import buzz.features.Task;
import java.util.Scanner;
import java.io.IOException;
import buzz.utils.Storage;
import buzz.features.TaskList;
import buzz.utils.Ui;
import buzz.utils.Parser;

public class Buzz {
    private static final Ui ui = new Ui();
    private static final TaskList taskList = new TaskList();
    private static final Scanner scanner = new Scanner(System.in);
    private static final Parser parser = new Parser();

    public static void main(String[] args) {
        ui.greet();
        loadTasksFromStorage();

        while (true) {
            ui.promptUser();
            String input = scanner.nextLine();

            try {
                parser.processInput(input, taskList, ui);
            } catch (Exception e) {
                ui.showError(e.getMessage());
            }
        }
    }

    public static void loadTasksFromStorage() {
        try {
            Storage.createStorage();
            Task[] loadedTasks = Storage.loadTasks(taskList.getMaxSize());
            taskList.loadTasks(loadedTasks, loadedTasks.length);
            ui.showMessage("Buzz: Loaded " + taskList.getSize() + " tasks from storage.");
        } catch (IOException e) {
            ui.showMessage("Buzz: Could not load tasks: " + e.getMessage());
        }
    }
}


//package buzz;
//
//import buzz.features.Task;
//import java.util.Scanner;
//import java.io.IOException;
//import buzz.utils.Storage;
//import buzz.utils.TaskList;
//import buzz.utils.Ui;
//import buzz.utils.Parser;
//
//public class Buzz {
//    private static final Ui ui = new Ui();
//    private static final TaskList taskList = new TaskList();
//    private static final Scanner scanner = new Scanner(System.in);
//    private static final Parser parser = new Parser();
//
//    public static void main(String[] args) {
//        ui.greet();
//        loadTasksFromStorage();
//
//        while (true) {
//            ui.promptUser();
//            String input = scanner.nextLine();
//
//            try {
//                parser.processInput(input, taskList, ui);
//            } catch (Exception e) {
//                ui.showError(e.getMessage());
//            }
//        }
//    }
//
//    public static void loadTasksFromStorage() {
//        try {
//            Storage.createStorage();
//            taskList.loadTasks(Storage.loadTasks());
//            ui.showMessage("Buzz: Loaded " + taskList.getSize() + " tasks from storage.");
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Could not load tasks: " + e.getMessage());
//        }
//    }
//}


//package buzz;
//
//import buzz.features.Deadline;
//import buzz.features.Event;
//import buzz.features.Task;
//import buzz.features.Todo;
//import buzz.utils.BuzzException;
//import buzz.utils.Storage;
//
//import java.util.Scanner;
//import java.util.ArrayList;
//
//import java.io.IOException;
//
//
//public class Buzz {
//    //Declare Scanner as a class-level variable
//    private static final Scanner scanner = new Scanner(System.in);
//    public static final String NEW_LINE = System.lineSeparator();
//    public static final String SPACE = "      ";
//    public static final int INDEX_OFFSET = 1;
//
//
//    //Class-level variables
//    private static final ArrayList<Task> tasks = new ArrayList<>();
//    private static Task lastDeletedTask = null;
//
//    public static void main(String[] args) {
//        greet();
//        loadTasksFromStorage(); //  Load tasks from file at start
//
//        while (true) {
//            System.out.print("You: ");
//            String input = scanner.nextLine();
//
//            try {
//                ProcessInput(input);
//            } catch (Exception e) {
//                printLine();
//                System.out.println(e.getMessage());
//                printLine();
//            }
//        }
//    }
//
//
//    // Helper Methods
//    public static void loadTasksFromStorage() {
//        try {
//            Storage.createStorage(); //  Ensure the file exists first
//            tasks.addAll(Storage.loadTasks()); //  Now load tasks safely
//            System.out.println("Buzz: Loaded " + tasks.size() + " tasks from storage.");
//        } catch (IOException e) {
//            System.out.println("Buzz: Could not load tasks: " + e.getMessage());
//        }
//    }
//
//
//
//
//    public static void ProcessInput(String input) throws BuzzException {
//        // Split the input into command and argument
//        String[] parts = input.split(" ", 2);  // Split into 2 parts: command and the rest
//        String command = parts[0].toLowerCase();  // Extract the command
//
//        String argument;
//        if (parts.length > 1) {
//            argument = parts[1].trim();
//        } else {
//            argument = "";
//        }
//
//        // Handle the command
//        switch (command) {
//        case "todo":
//            if (argument.isEmpty()) {
//                throw new BuzzException("The description of a todo cannot be empty. Try: todo [task]");
//            }
//            printLine();
//            addTask(new Todo(argument));
//            printLine();
//            break;
//        case "event":
//            printLine(); // Prints a separator line
//            handleEvent(argument);
//            printLine();
//            break;
//        case "deadline":
//            printLine();
//            handleDeadline(argument);
//            printLine();
//            break;
//        case "list":
//            printLine();
//            listTasks();
//            printLine();
//            break;
//        case "mark":
//            printLine();
//            markTaskAsDone(argument);
//            printLine();
//            break;
//        case "unmark":
//            printLine();
//            markTaskAsNotDone(argument);
//            printLine();
//            break;
//        case "bye":
//            printLine();
//            bye();
//            printLine();
//            System.exit(0);  // Exit the method (and program)
//        case "delete":
//            printLine();
//            deleteTask(argument);
//            printLine();
//            break;
//        case "reset":
//            printLine();
//            resetTasks();
//            printLine();
//            break;
//        default:
//            throw new BuzzException("I don't recognize that command! Try 'list', 'todo [task]', 'event [task] from [start] to [end]', 'deadline [task] by [date]', or 'delete [task number]'.");
//        }
//    }
//
//    public static void echo(String input) {
//        System.out.println("Buzz: " + input);
//    }
//
//    public static void greet() {
//        System.out.println("Buzz: Hey there! I'm Buzz... not Buzz Lightyear, okay? I'm the REAL Buzz from Brawl Stars! \uD83D\uDC1D");
//        System.out.println("Buzz: I'm here to chat, drop some knowledge, and maybe flex my brawler skills.");
//        System.out.println();
//    }
//
//    public static void printLine() {
//        System.out.println("-------------------------------------");
//    }
//
//    public static void bye() {
//        System.out.println("Buzz: Alright back to Brawl Stars :] byebye!");
//    }
//
//    //Using Polymorphism to add different types of tasks
//    public static void addTask(Task task) throws BuzzException {
//        if (task == null) {
//            throw new BuzzException("Invalid task! Something went wrong while adding it.");
//        }
//
//        tasks.add(task); //  Add to in-memory list
//
//        try {
//            Storage.appendTaskToStorage(task); //  Save to file
//            System.out.println("Buzz: Added: " + task + NEW_LINE + SPACE + "Now you have " + tasks.size() + " tasks in the list.");
//            System.out.println(SPACE + "✅ Task saved successfully to storage!");
//        } catch (IOException e) {
//            System.out.println("Buzz: Couldn't save task! " + e.getMessage());
//        }
//    }
//
//    /*Reworked listTasks method to use the toString method in the Task class
//    Just call tasks[i-1] instead of tasks[i-1].getDescription()
//    System.out.println() will implicitly invoke the toString method
//    If task and its subclasses have a toString method, it will be called, and the correctly formatted output will be printed*/
//    public static void listTasks() {
//        if (tasks.isEmpty()) {
//            System.out.println("Buzz: You have no tasks in your list.");
//        } else {
//            System.out.println("Buzz: Here are the tasks in your list:");
//            for (int i = 1; i <= tasks.size(); i += 1) {
//                System.out.println((i) + ". " + tasks.get(i - INDEX_OFFSET));
//            }
//        }
//    }
//
//    //Added Features
//    public static void markTaskAsDone(String taskNumberStr) throws BuzzException {
//        try {
//            int taskNumber = Integer.parseInt(taskNumberStr) - 1; // Convert to 0-based index
//            if (taskNumber >= 0 && taskNumber < tasks.size()) {
//                tasks.get(taskNumber).markAsDone();
//
//                Storage.saveTasks(tasks); //  Directly call Storage to save all tasks
//
//                System.out.println("Buzz: I've marked this task as done, 1 less task to playing Brawl Stars!");
//                System.out.println(tasks.get(taskNumber)); //Reworked to use the toString method in the Task class, as well as overriding "toString()" of subclasses
//            } else {
//                throw new BuzzException("Invalid task number! Enter a number between 1 and " + tasks.size());
//
//            }
//        } catch (NumberFormatException e) {
//            throw new BuzzException("Please provide a valid task number.");
//
//        } catch (IOException e) {
//            System.out.println("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    public static void markTaskAsNotDone(String taskNumberStr) throws BuzzException {
//        try {
//            int taskNumber = Integer.parseInt(taskNumberStr) - 1; // Convert to 0-based index
//            if (taskNumber >= 0 && taskNumber < tasks.size()) {
//                tasks.get(taskNumber).markAsUndone();
//
//                Storage.saveTasks(tasks); //  Directly call Storage to save all tasks
//
//                System.out.println("Buzz: OK, I've unmarked this task, ugh I guess u better do it now.");
//                System.out.println(tasks.get(taskNumber)); //Reworked to use the toString method in the Task class, as well as overriding "toString()" of subclasses
//            } else {
//                throw new BuzzException("Invalid task number! Enter a number between 1 and " + tasks.size());
//            }
//        } catch (NumberFormatException e) {
//            //Catch block to handle NumberFormatException
//            throw new BuzzException("Please provide a valid task number.");
//        } catch (IOException e) {
//            System.out.println("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    public static void handleEvent(String argument) throws BuzzException {
//        // Splitting the argument to extract the event description and time details
//        String[] eventDetails = argument.split(" from ", 2);
//        if (eventDetails.length < 2) {
//            throw new BuzzException("Invalid event format! Use: event [description] from [start time] to [end time]" + NEW_LINE);
//        }
//
//        String[] eventTimeRange = eventDetails[1].split(" to ", 2);
//        if (eventTimeRange.length < 2) {
//            throw new BuzzException("Invalid event format! Missing 'to [end time]'. Example: event Meeting from 2PM to 4PM" + NEW_LINE);
//        }
//        String eventDescription = eventDetails[0];
//        String startTime = eventTimeRange[0];
//        String endTime = eventTimeRange[1];
//
//        addTask(new Event(eventDescription, startTime, endTime));
//    }
//
//    public static void handleDeadline(String argument) throws BuzzException {
//        // Splitting the argument to extract the task description and due date
//        String[] deadlineDetails = argument.split(" by ", 2);
//        if (deadlineDetails.length < 2) {
//            throw new BuzzException("Invalid deadline format! Use: deadline [description] by [due date]. Example: deadline Homework by Friday" + NEW_LINE);
//        }
//
//        String taskDescription = deadlineDetails[0];
//        String dueDate = deadlineDetails[1];
//
//        addTask(new Deadline(taskDescription, dueDate));
//    }
//    public static void deleteTask(String taskNumberStr) throws BuzzException {
//        try {
//            int taskNumber = Integer.parseInt(taskNumberStr) - 1; // Convert to 0-based index
//            if (taskNumber >= 0 && taskNumber < tasks.size()) {
//                Task removedTask = tasks.remove(taskNumber);
//
//                Storage.saveTasks(tasks); //  Directly call Storage to save all tasks
//
//                System.out.println("Buzz: Noted. I've removed this task:");
//                System.out.println("      " + removedTask);
//                System.out.println("      Now you have " + tasks.size() + " tasks in the list.");
//            } else {
//                throw new BuzzException("Invalid task number! Enter a number between 1 and " + tasks.size());
//            }
//        } catch (NumberFormatException e) {
//            throw new BuzzException("Please provide a valid task number.");
//
//        } catch (IOException e) {
//            System.out.println("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    public static void resetTasks() {
//        System.out.println("⚠️ WARNING: This will delete ALL your tasks permanently!");
//        System.out.print("Type 'BUZZ' to proceed, or anything else to cancel: ");
//
//        String confirmation = scanner.nextLine().trim(); // Read user input
//
//        if (!confirmation.equalsIgnoreCase("BUZZ")) {
//            System.out.println("Buzz: Reset cancelled. Your tasks are safe. ✅");
//            return; // Exit method without resetting
//        }
//
//        try {
//            tasks.clear(); //  Clear in-memory list
//            Storage.clearStorage(); //  Directly call Storage to clear the file
//            System.out.println("Buzz: All tasks have been reset. 🚀");
//        } catch (IOException e) {
//            System.out.println("Buzz: Couldn't reset tasks! " + e.getMessage());
//
//        }
//    }
//}