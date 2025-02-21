import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Ash {
    public static TaskList taskList = new TaskList();
    public static String border = "     ____________________________________________________________\n";
    public static String indent = "     ";
    public static final String FILE_PATH = "tasks.txt";

    public static void main(String[] args) {
        loadTasksFromFile();
        Scanner sc = new Scanner(System.in);

        String greeting = indent + "Hello! I'm Ash\n     What can I do for you\n";
        String exit = indent + "Bye, Hope to see you again soon!\n";
        System.out.println(border + greeting + border);

        String input = sc.nextLine();

        while (input != null) {
            switch (input) {
                case "Bye":
                    System.out.println(border + exit + border);
                    saveTasksToFile();
                    return;
                case "list":
                    System.out.println(border);
                    taskList.printList();
                    System.out.println(border);
                    break;
                default:
                    handleUserInput(input);
            }
            input = sc.nextLine();
        }
    }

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
            } else {
                System.out.print(border + indent);
                System.out.println("Invalid command. Use todo, deadline, event, list, mark, unmark, delete.");
                System.out.println(border);
            }
        } catch (Exception e) {
            System.out.print(border + indent);
            System.out.println("Error processing command: " + input);
            System.out.println(border);
        }
        saveTasksToFile();  // Save after every change
    }

    public static void handleMark(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        task.markCompleted();
        System.out.println(border + indent + "Nice! I've marked this task as done:");
        System.out.print(indent);
        task.printTask();
        System.out.println(border);
    }

    public static void handleUnmark(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        task.unmarkCompleted();
        System.out.println(border + indent + "OK, I've unmarked this task:");
        System.out.print(indent);
        task.printTask();
        System.out.println(border);
    }

    public static void createToDo(String input) {
        ToDo newTodo = new ToDo(input.substring(5));
        taskList.addTask(newTodo);
        printTaskAdded(newTodo);
    }

    public static void createDeadline(String input) {
        String[] temp = input.substring(9).split("/", 2);
        Deadline newDeadline = new Deadline(temp[0], temp[1]);
        taskList.addTask(newDeadline);
        printTaskAdded(newDeadline);
    }

    public static void createEvent(String input) {
        String[] temp = input.substring(6).split("/", 3);
        Event newEvent = new Event(temp[0], temp[1], temp[2]);
        taskList.addTask(newEvent);
        printTaskAdded(newEvent);
    }

    public static void handleDelete(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        taskList.deleteTask(task);
        System.out.println(border + indent + "Noted. I've removed this task:");
        System.out.print(indent);
        task.printTask();
        System.out.println(border);
    }

    private static void printTaskAdded(Task task) {
        System.out.println(border + indent + "Got it, I have added this task:");
        System.out.print(indent);
        task.printTask();
        System.out.println(indent + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(border);
    }

    public static void saveTasksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Task task : taskList.taskList) {
                writer.write(task.toFileString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks to file.");
        }
    }

    public static void loadTasksFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] data = scanner.nextLine().split("\\|");
                Task task = null;
                switch (data[0]) {
                    case "T":
                        task = new ToDo(data[2]);
                        break;
                    case "D":
                        task = new Deadline(data[2], data[3]);
                        break;
                    case "E":
                        task = new Event(data[2], data[3], data[4]);
                        break;
                }
                if (task != null) {
                    if (data[1].equals("1")) task.markCompleted();
                    taskList.addTask(task);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks from file.");
        }
    }
}

class Task {
    boolean completed;
    String isCompleted;
    String title;
    String type;

    Task(String title) {
        this.title = title;
        this.completed = false;
        this.isCompleted = "[ ]";
    }

    void printTask() {
        System.out.println(type + isCompleted + " " + title);
    }

    void markCompleted() {
        completed = true;
        isCompleted = "[X]";
    }

    void unmarkCompleted() {
        completed = false;
        isCompleted = "[ ]";
    }

    String toFileString() {
        return type.replace("[", "").replace("]", "") + "|" + (completed ? "1" : "0") + "|" + title;
    }
}

class TaskList {
    ArrayList<Task> taskList = new ArrayList<>();

    Task getTask(int index) {
        return taskList.get(index);
    }

    void addTask(Task task) {
        taskList.add(task);
    }

    void deleteTask(Task task) {
        taskList.remove(task);
    }

    void printList() {
        int index = 1;
        for (Task task : taskList) {
            System.out.print("     " + index + ".");
            task.printTask();
            index++;
        }
    }

    int size() {
        return taskList.size();
    }
}

class ToDo extends Task {
    ToDo(String title) {
        super(title);
        this.type = "[T]";
    }

    @Override
    String toFileString() {
        return super.toFileString();
    }
}

class Deadline extends Task {
    String dueDate;

    Deadline(String title, String dueDate) {
        super(title);
        this.type = "[D]";
        this.dueDate = dueDate;
    }

    @Override
    void printTask() {
        System.out.println(type + isCompleted + " " + title + " (by: " + dueDate + ")");
    }

    @Override
    String toFileString() {
        return super.toFileString() + "|" + dueDate;
    }
}

class Event extends Task {
    String startTime;
    String endTime;

    Event(String title, String startTime, String endTime) {
        super(title);
        this.type = "[E]";
        this.startTime = startTime;
        this.endTime = endTime;
    }

    @Override
    void printTask() {
        System.out.println(type + isCompleted + " " + title + " (from: " + startTime + " to: " + endTime + ")");
    }

    @Override
    String toFileString() {
        return super.toFileString() + "|" + startTime + "|" + endTime;
    }
}
