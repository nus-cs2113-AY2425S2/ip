package ash.ui;
import java.io.*;
import java.util.ArrayList;
import ash.ui.Parser;
import ash.ui.Storage;
import ash.ui.TaskList;

import java.util.Scanner;

public class Ash {
    private static TaskList taskList;
    private static Ui ui;
    private static Storage storage;
    private static Parser parser;
    public static final String FILE_PATH = "tasks.txt";

    public static void main(String[] args) {
        taskList = new TaskList();
        ui = new Ui();
        storage = new Storage(FILE_PATH);
        storage.loadTasksFromFile(taskList);
        parser = new Parser();
        storage.loadTasksFromFile(taskList);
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

    public static void handleMark(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        task.markCompleted();
        System.out.println(ui.getBorder() + ui.getIndent() + "Nice! I've marked this task as done:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getBorder());
    }

    public static void handleUnmark(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        task.unmarkCompleted();
        System.out.println(ui.getBorder() + ui.getIndent() + "OK, I've unmarked this task:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getBorder());
    }

    public static void createToDo(String input) {
        ToDo newTodo = new ToDo(parser.parseToDo(input));
        taskList.addTask(newTodo);
        printTaskAdded(newTodo);
    }

    public static void createDeadline(String input) {
        String[] temp = parser.parseDeadline(input);
        Deadline newDeadline = new Deadline(temp[0], temp[1]);
        taskList.addTask(newDeadline);
        printTaskAdded(newDeadline);
    }

    public static void createEvent(String input) {
        String[] temp = parser.parseEvent(input);
        Event newEvent = new Event(temp[0], temp[1], temp[2]);
        taskList.addTask(newEvent);
        printTaskAdded(newEvent);
    }

    public static void handleDelete(String input) {
        int taskIndex = Integer.parseInt(input.split(" ")[1]) - 1;
        Task task = taskList.getTask(taskIndex);
        taskList.deleteTask(task);
        System.out.println(ui.getBorder() + ui.getIndent() + "Noted. I've removed this task:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getBorder());
    }

    private static void printTaskAdded(Task task) {
        System.out.println(ui.getBorder() + ui.getIndent() + "Got it, I have added this task:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getIndent() + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(ui.getBorder());
    }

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

