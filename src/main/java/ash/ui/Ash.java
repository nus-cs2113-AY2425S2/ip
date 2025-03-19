package ash.ui;

import java.util.Scanner;
/**
 * The main class for the Ash task management application.
 */
public class Ash {
    private static TaskList taskList;
    private static Ui ui;
    private static Storage storage;
    private static Parser parser;
    public static final String FILE_PATH = "tasks.txt";

    /**
     * Main entry point for the application.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        taskList = new TaskList();
        ui = new Ui();
        storage = new Storage(FILE_PATH);
        storage.loadTasksFromFile(taskList);
        parser = new Parser();
        Scanner sc = new Scanner(System.in);

        String greeting = ui.getIndent() + "Hello! I'm Ash\n     What can I do for you\n";
        String exit = ui.getIndent() + "Bye, Hope to see you again soon!\n";
        System.out.println(ui.getBorder() + greeting + ui.getBorder());

        String input = sc.nextLine();

        while (input != null) {
            switch (input) {
                case "Bye":
                    System.out.println(ui.getBorder() + exit + ui.getBorder());
                    storage.saveTasksToFile(taskList);
                    return;
                case "list":
                    System.out.println(ui.getBorder());
                    taskList.printList();
                    System.out.println(ui.getBorder());
                    break;
                default:
                    handleUserInput(input);
            }
            input = sc.nextLine();
        }
    }

    /**
     * Handles user input and executes corresponding actions.
     * @param input The user input command.
     */
    private static void handleUserInput(String input) {
        try {
            if (input.startsWith("mark")) {
                handleMark(input);
            } else if (input.startsWith("unmark")) {
                handleUnmark(input);
            } else if (input.startsWith("todo")) {
                createToDo(input);
            } else if (input.startsWith("deadline")) {
                createDeadline(input);
            } else if (input.startsWith("event")) {
                createEvent(input);
            } else if (input.startsWith("delete")) {
                handleDelete(input);
            } else if(input.startsWith("find")) {
                handleFind(input);
            } else {
                System.out.print(ui.getBorder() + ui.getIndent());
                System.out.println("Invalid command. Use todo, deadline, event, list, mark, unmark, delete.");
                System.out.println(ui.getBorder());
            }
        } catch (Exception e) {
            System.out.print(ui.getBorder() + ui.getIndent());
            System.out.println("Error processing command: " + input);
            System.out.println(ui.getBorder());
        }
        storage.saveTasksToFile(taskList);
    }

    /**
     * Marks a task as completed.
     * @param input The user command containing the task index.
     */
    public static void handleMark(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        task.markCompleted();
        System.out.println(ui.getBorder() + ui.getIndent() + "Nice! I've marked this task as done:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getBorder());
    }

    /**
     * Unmarks a completed task.
     * @param input The user command containing the task index.
     */
    public static void handleUnmark(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        task.unmarkCompleted();
        System.out.println(ui.getBorder() + ui.getIndent() + "OK, I've unmarked this task:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getBorder());
    }

    /**
     * Creates and adds a new ToDo task.
     * @param input The user command.
     */
    public static void createToDo(String input) {
        ToDo newTodo = new ToDo(parser.parseToDo(input));
        taskList.addTask(newTodo);
        printTaskAdded(newTodo);
    }

    /**
     * Creates and adds a new Deadline task.
     * @param input The user command.
     */
    public static void createDeadline(String input) {
        String[] temp = parser.parseDeadline(input);
        Deadline newDeadline = new Deadline(temp[0], temp[1]);
        taskList.addTask(newDeadline);
        printTaskAdded(newDeadline);
    }

    /**
     * Creates and adds a new Event task.
     * @param input The user command.
     */
    public static void createEvent(String input) {
        String[] temp = parser.parseEvent(input);
        Event newEvent = new Event(temp[0], temp[1], temp[2]);
        taskList.addTask(newEvent);
        printTaskAdded(newEvent);
    }

    /**
     * Deletes a task from the task list.
     * @param input The user command containing the task index.
     */
    public static void handleDelete(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        taskList.deleteTask(task);
        System.out.println(ui.getBorder() + ui.getIndent() + "Noted. I've removed this task:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getBorder());
    }

    /**
     * Prints a confirmation message after adding a task.
     * @param task The newly added task.
     */
    private static void printTaskAdded(Task task) {
        System.out.println(ui.getBorder() + ui.getIndent() + "Got it, I have added this task:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getIndent() + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(ui.getBorder());
    }

    /**
     * Finds and lists tasks containing a keyword.
     * @param input The user command containing the keyword.
     */
    public static void handleFind(String input) {
        String keyword = parser.parseFindKeyword(input);
        try{
            taskList.find(keyword);
            System.out.println(ui.getBorder());
        } catch (Exception e){
            System.out.print(ui.getBorder() + ui.getIndent() + "Keyword not found." + ui.getBorder());
        }

    }
}

class Task {
    private boolean completed;
    private String isCompleted;
    private final String title;
    private String type;

    public Task(String title) {
        this.title = title;
        this.completed = false;
        this.isCompleted = "[ ]";
    }

    //getters

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public boolean isCompleted() {
        return completed;
    }

    //setters

    public void setType(String type) {
        this.type = type;
    }

    public void printTask() {
        System.out.println(type + isCompleted + " " + title);
    }

    public void markCompleted() {
        completed = true;
        isCompleted = "[X]";
    }

    public void unmarkCompleted() {
        completed = false;
        isCompleted = "[ ]";
    }

    public String toFileString() {
        return type.replace("[", "").replace("]", "") + "|" + (completed ? "1" : "0") + "|" + title;
    }
}

class ToDo extends Task {
    public ToDo(String title) {
        super(title);
        setType("[T]");
    }

    @Override
    public String toFileString() {
        return super.toFileString();
    }
}

class Deadline extends Task {
    String dueDate;

    public Deadline(String title, String dueDate) {
        super(title);
        setType("[D]");
        this.dueDate = dueDate;
    }

    @Override
    public void printTask() {
        System.out.println(getType() + isCompleted() + " " + getTitle() + " (by: " + dueDate + ")");
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + dueDate;
    }
}

class Event extends Task {
    private final String startTime;
    private final String endTime;

    public Event(String title, String startTime, String endTime) {
        super(title);
        setType("[E]");
        this.startTime = startTime;
        this.endTime = endTime;
    }

    @Override
    public void printTask() {
        System.out.println(getType() + isCompleted() + " " + getTitle() + " (from: " + startTime + " to: " + endTime + ")");
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + startTime + "|" + endTime;
    }
}

