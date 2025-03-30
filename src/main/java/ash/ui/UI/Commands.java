package ash.ui.UI;

import ash.ui.Storage.TaskList;
import ash.ui.Task.Deadline;
import ash.ui.Task.Event;
import ash.ui.Task.Task;
import ash.ui.Task.ToDo;

import static ash.ui.Ash.*;

/**
 * Handles user input commands and executes corresponding actions.
 */
public class Commands {

    /**
     * Processes user commands and executes the corresponding task.
     *
     * @param input    The user input command.
     * @param taskList The task list to modify.
     */
    public static void handleUserInput(String input, TaskList taskList) {
        try {
            if (input.startsWith("mark")) {
                handleMark(input, taskList);
            } else if (input.startsWith("unmark")) {
                handleUnmark(input, taskList);
            } else if (input.startsWith("todo")) {
                createToDo(input, taskList);
            } else if (input.startsWith("deadline")) {
                createDeadline(input, taskList);
            } else if (input.startsWith("event")) {
                createEvent(input, taskList);
            } else if (input.startsWith("delete")) {
                handleDelete(input, taskList);
            } else if (input.startsWith("find")) {
                handleFind(input, taskList);
            } else {
                printErrorMessage("Invalid command. Use todo, deadline, event, list, mark, unmark, delete.");
            }
        } catch (Exception e) {
            printErrorMessage("Error processing command: " + input);
        }
        storage.saveTasksToFile(taskList);
    }

    private static void printErrorMessage(String message) {
        System.out.println(ui.getBorder() + ui.getIndent() + message);
        System.out.println(ui.getBorder());
    }

    private static int getTaskIndex(String input) {
        return Integer.parseInt(input.split(" ")[1]) - 1;
    }

    public static void handleMark(String input, TaskList taskList) {
        Task task = taskList.getTask(getTaskIndex(input));
        task.markCompleted();
        ui.printTaskMarked(task);
    }

    public static void handleUnmark(String input, TaskList taskList) {
        Task task = taskList.getTask(getTaskIndex(input));
        task.unmarkCompleted();
        ui.printTaskUnmarked(task);
    }

    public static void createToDo(String input, TaskList taskList) {
        ToDo newTodo = new ToDo(parser.parseToDo(input));
        taskList.addTask(newTodo);
        ui.printTaskAdded(newTodo, taskList);
    }

    public static void createDeadline(String input, TaskList taskList) {
        String[] temp = parser.parseDeadline(input);
        Deadline newDeadline = new Deadline(temp[0], temp[1]);
        taskList.addTask(newDeadline);
        ui.printTaskAdded(newDeadline, taskList);
    }

    public static void createEvent(String input, TaskList taskList) {
        String[] temp = parser.parseEvent(input);
        Event newEvent = new Event(temp[0], temp[1], temp[2]);
        taskList.addTask(newEvent);
        ui.printTaskAdded(newEvent, taskList);
    }

    public static void handleDelete(String input, TaskList taskList) {
        Task task = taskList.getTask(getTaskIndex(input));
        taskList.deleteTask(task);
        ui.printTaskDeleted(task, taskList);
    }




    public static void handleFind(String input, TaskList taskList) {
        taskList.find(parser.parseKeyword(input));
        System.out.println(ui.getBorder());
    }
}
