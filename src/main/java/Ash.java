import java.util.ArrayList;
import java.util.Scanner;

public class Ash {
    public static TaskList taskList = new TaskList();
    public static String border = "     ____________________________________________________________\n";
    public static String indent = "     ";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String greeting = indent + "Hello! I'm Ash\n     What can I do for you\n";
        String exit = indent + "Bye, Hope to see you again soon!\n";
        System.out.println(border + greeting + border);
        String input = sc.nextLine();

        while (input != null) {
            switch (input) {
                case "Bye":
                    System.out.println(border + exit + border);
                    input = null;
                    break;
                case "list":
                    System.out.println(border);
                    taskList.printList();
                    System.out.println(border);
                    input = sc.nextLine();
                    break;
                default:
                    if (input.startsWith("mark")) {
                        try {
                            handleMark(input);
                        } catch (Exception e) {
                            System.out.print(border + indent);
                            System.out.println("Error handling mark. Please format your input as such: mark <task index>.\n" );
                            System.out.println(border);
                        }
                    } else if (input.startsWith("unmark")) {
                        try {
                            handleUnmark(input);
                        } catch (Exception e) {
                            System.out.print(border + indent);
                            System.out.println("Error handling unmark. Please format your input as such: unmark <task index>.\n");
                            System.out.println(border);
                        }
                    } else if (input.startsWith("todo")) {
                        try {
                            createToDo(input);
                        } catch (Exception e) {
                            System.out.print(border + indent);
                            System.out.println("Error creating ToDo. Please format you input as such: todo <ToDo title>.\n");
                            System.out.println(border);
                        }
                    } else if (input.startsWith("deadline")) {
                        try {
                            createDeadline(input);
                        } catch (Exception e) {
                            System.out.print(border + indent);
                            System.out.println("Error creating Deadline. Please format you input as such: deadline <Deadline title> / <Due date/time>.\n");
                            System.out.println(border);
                        }
                    } else if (input.startsWith("event")) {
                        try {
                            createEvent(input);
                        } catch (Exception e) {
                            System.out.print(border + indent);
                            System.out.println("Error creating Event. Please format you input as such: event <Event title> / <Start date/time> / <End date/time>.\n");
                            System.out.println(border);
                        }
                    } else if (input.startsWith("delete")) {
                        try{
                            handleDelete(input);
                        } catch(Exception e){
                            System.out.print(border + indent);
                            System.out.println("Error deleting task. Please format you input as such: delete <task index>.\n");
                            System.out.println(border);
                        }
                    } else {
                        System.out.print(border + indent);
                        System.out.println("Invalid command. Please input a valid command such as todo, deadline or event.");
                        System.out.println(border);
                    }

                    input = sc.nextLine();
            }
        }
    }

    public static void handleMark(String input) {
        String[] temp = input.split(" ");
        int taskIndex = Integer.parseInt(temp[1]) - 1;
        Task currentTask = taskList.getTask(taskIndex);
        currentTask.completed = true;
        currentTask.isCompleted = "[X]";
        System.out.println(border);
        System.out.println(indent + "Nice! I've marked this task as done:");
        System.out.print(indent);
        currentTask.printTask();
        System.out.println(border);
    }

    public static void handleUnmark(String input) {
        String[] temp = input.split(" ", 2);
        int taskIndex = Integer.parseInt(temp[1]) - 1;
        Task currentTask = taskList.getTask(taskIndex);
        currentTask.completed = false;
        currentTask.isCompleted = "[ ]";
        System.out.println(border);
        System.out.println(indent + "OK, I've marked this task as not done yet:");
        System.out.print(indent);
        currentTask.printTask();
        System.out.println(border);
    }

    public static void createToDo(String input){
        String[] temp = input.split(" ", 2);
        ToDo newTodo = new ToDo(temp[1]);
        taskList.addTask(newTodo);
        System.out.println(border);
        System.out.println(indent + "Got it, I have added this task:");
        System.out.print(indent);
        newTodo.printTask();
        System.out.println(indent + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(border);

    }

    public static void createDeadline(String input){
        String[] temp = input.split(" ", 2);
        temp = temp[1].split("/", 2);
        Deadline newDeadline = new Deadline(temp[0], temp[1]);
        taskList.addTask(newDeadline);
        System.out.println(indent + "Got it, I have added this task:");
        System.out.print(indent);
        newDeadline.printTask();
        System.out.println(indent + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(border);
    }

    public static void createEvent(String input){
        String[] temp = input.split(" ", 2);
        String[] temp1 = temp[1].split("/", 3);
        Event newEvent = new Event(temp1[0], temp1[1], temp1[2]);
        taskList.addTask(newEvent);
        System.out.println(indent + "Got it, I have added this task:");
        System.out.print(indent);
        newEvent.printTask();
        System.out.println(indent + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(border);
    }

    public static void handleDelete(String input){
        String[] temp = input.split(" ", 2);
        int taskIndex = Integer.parseInt(temp[1]) - 1;
        Task currentTask = taskList.getTask(taskIndex);
        taskList.deleteTask(currentTask);
        System.out.println(border);
        System.out.println(indent + "Noted. I've removed this task:");
        System.out.print(indent);
        currentTask.printTask();
        System.out.println(indent + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(border);
    }
}
class Task {
    boolean completed;
    String isCompleted;
    String title;
    String type;

    Task(){}

    Task(String title) {
        this.title = title;
        this.completed = false;
        this.isCompleted = "[ ]";
    }

    void createTask(String title) {
        this.title = title;
    }

    void printTask() {
        System.out.println(isCompleted + " " + title);
    }

    void markCompleted() {
        completed = true;
        isCompleted = "[X]";
    }
}

class TaskList {
    ArrayList<Task> taskList;

    TaskList(){
        taskList = new ArrayList<>();
    }

    Task getTask(int taskIndex) {
        return taskList.get(taskIndex);
    }

    void addTask(Task task){
        taskList.add(task);
    }

    void deleteTask(Task task){
        taskList.remove(task);
    }

    void printList() {
        int index = 0;
        for (Task task : taskList) {
            System.out.print("     " + (index + 1) + ".");
            task.printTask();
            index++;
        }
    }

    int size(){
        return taskList.size();
    }
}

class ToDo extends Task {
    ToDo(String title){
        super(title);
        this.type = "[T]";
    }

    @Override
    void printTask() {
        System.out.println(type + isCompleted + " " + title);
    }
}

class Deadline extends Task {
    String dueDate;

    Deadline(String title, String dueDate){
        super(title);
        this.type = "[D]";
        this.dueDate = "(by: " + dueDate + ")";
    }

    @Override
    void printTask() {
        System.out.println(type + isCompleted + " " + title + " " + dueDate);
    }
}

class Event extends Task {
    String startTime;
    String endTime;

    Event(String title, String startTime, String endTime){
        super(title);
        this.type = "[E]";
        this.startTime = "(from: " + startTime;
        this.endTime = "to: " + endTime + ")";
    }

    @Override
    void printTask() {
        System.out.println(type + isCompleted + " " + title + " " + startTime + " " + endTime);
    }
}