package buzz.utils;

import buzz.features.*;

import java.io.IOException;
import java.util.Scanner;

public class Parser {

    public void processInput(String input, TaskList tasks, Ui ui) throws BuzzException {
        String[] parts = input.split(" ", 2);
        String command = parts[0].toLowerCase();
        String argument = parts.length > 1 ? parts[1].trim() : "";

        switch (command) {
        case "todo":
            if (argument.isEmpty()) {
                throw new BuzzException("The description of a todo cannot be empty. Try: todo [task]");
            }
            addTask(new Todo(argument), tasks, ui);
            break;
        case "event":
            handleEvent(argument, tasks, ui);
            break;
        case "deadline":
            handleDeadline(argument, tasks, ui);
            break;
        case "list":
            ui.listTasks(tasks.getTasks(), tasks.getSize());
            break;
        case "mark":
            markTaskAsDone(argument, tasks, ui);
            break;
        case "unmark":
            markTaskAsNotDone(argument, tasks, ui);
            break;
        case "delete":
            deleteTask(argument, tasks, ui);
            break;
        case "reset":
            resetTasks(tasks, ui);
            break;
        case "bye":
            ui.goodbye();
            System.exit(0);
            break;
        default:
            throw new BuzzException("Buzz: I don't recognize that command! Try 'list', 'todo [task]', 'event [task] from [start] to [end]', 'deadline [task] by [date]', or 'delete [task number]'.");
        }
    }

    private void addTask(Task task, TaskList tasks, Ui ui) throws BuzzException {
        tasks.add(task);
        try {
            Storage.appendTaskToStorage(task);
            ui.taskAdded(task, tasks.getSize());
        } catch (IOException e) {
            ui.showMessage("Buzz: Couldn't save task! " + e.getMessage());
        }
    }

    private void markTaskAsDone(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
        int taskNumber = Integer.parseInt(taskNumberStr) - 1;
        tasks.markTaskAsDone(taskNumber, ui);
    }

    private void markTaskAsNotDone(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
        int taskNumber = Integer.parseInt(taskNumberStr) - 1;
        tasks.markTaskAsNotDone(taskNumber, ui);
    }

    private void deleteTask(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
        int taskNumber = Integer.parseInt(taskNumberStr) - 1;
        tasks.deleteTask(taskNumber, ui);
    }

    private void resetTasks(TaskList tasks, Ui ui) {
        ui.confirmReset();
        Scanner scanner = new Scanner(System.in);
        String confirmation = scanner.nextLine().trim();

        if (!confirmation.equalsIgnoreCase("BUZZ")) {
            ui.showMessage("Buzz: Reset cancelled. Your tasks are safe. ✅");
            return;
        }

        tasks.resetTasks(ui);
    }

    private void handleEvent(String argument, TaskList tasks, Ui ui) throws BuzzException {
        String[] details = argument.split(" from ", 2);
        if (details.length < 2) {
            throw new BuzzException("Invalid event format! Use: event [desc] from [start] to [end]");
        }
        String[] times = details[1].split(" to ", 2);
        if (times.length < 2) {
            throw new BuzzException("Invalid event format! Missing 'to [end]'.");
        }
        addTask(new Event(details[0], times[0], times[1]), tasks, ui);
    }

    private void handleDeadline(String argument, TaskList tasks, Ui ui) throws BuzzException {
        String[] details = argument.split(" by ", 2);
        if (details.length < 2) {
            throw new BuzzException("Invalid deadline format! Use: deadline [desc] by [due date]");
        }
        addTask(new Deadline(details[0], details[1]), tasks, ui);
    }
}


//package buzz.utils;
//
//import buzz.features.Deadline;
//import buzz.features.Event;
//import buzz.features.Task;
//import buzz.features.Todo;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class Parser {
//
//    public void processInput(String input, TaskList tasks, Ui ui) throws BuzzException {
//        String[] parts = input.split(" ", 2);
//        String command = parts[0].toLowerCase();
//        String argument = parts.length > 1 ? parts[1].trim() : "";
//
//        switch (command) {
//        case "todo":
//            if (argument.isEmpty()) {
//                throw new BuzzException("The description of a todo cannot be empty. Try: todo [task]");
//            }
//            addTask(new Todo(argument), tasks, ui);
//            break;
//        case "event":
//            handleEvent(argument, tasks, ui);
//            break;
//        case "deadline":
//            handleDeadline(argument, tasks, ui);
//            break;
//        case "list":
//            ui.listTasks(tasks);
//            break;
//        case "mark":
//            markTaskAsDone(argument, tasks, ui);
//            break;
//        case "unmark":
//            markTaskAsNotDone(argument, tasks, ui);
//            break;
//        case "delete":
//            deleteTask(argument, tasks, ui);
//            break;
//        case "reset":
//            resetTasks(tasks, ui);
//            break;
//        case "bye":
//            ui.goodbye();
//            System.exit(0);
//            break;
//        default:
//            throw new BuzzException("Buzz: I don't recognize that command! Try 'list', 'todo [task]', 'event [task] from [start] to [end]', 'deadline [task] by [date]', or 'delete [task number]'.");
//        }
//    }
//
//    private void addTask(Task task, TaskList tasks, Ui ui) throws BuzzException {
//        tasks.add(task);
//        try {
//            Storage.appendTaskToStorage(task);
//            ui.taskAdded(task, tasks.size());
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't save task! " + e.getMessage());
//        }
//    }
//
//    private void markTaskAsDone(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
//        try {
//            int taskNumber = Integer.parseInt(taskNumberStr) - 1;
//            if (taskNumber >= 0 && taskNumber < tasks.size()) {
//                tasks.get(taskNumber).markAsDone();
//                Storage.saveTasks(tasks);
//                ui.taskMarkedDone(tasks.get(taskNumber));
//            } else {
//                throw new BuzzException("Invalid task number!");
//            }
//        } catch (NumberFormatException e) {
//            throw new BuzzException("Please provide a valid task number.");
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    private void markTaskAsNotDone(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
//        try {
//            int taskNumber = Integer.parseInt(taskNumberStr) - 1;
//            if (taskNumber >= 0 && taskNumber < tasks.size()) {
//                tasks.get(taskNumber).markAsUndone();
//                Storage.saveTasks(tasks);
//                ui.taskMarkedUndone(tasks.get(taskNumber));
//            } else {
//                throw new BuzzException("Invalid task number!");
//            }
//        } catch (NumberFormatException e) {
//            throw new BuzzException("Please provide a valid task number.");
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    private void deleteTask(String taskNumberStr, TaskList tasks, Ui ui) throws BuzzException {
//        try {
//            int taskNumber = Integer.parseInt(taskNumberStr) - 1;
//            if (taskNumber >= 0 && taskNumber < tasks.size()) {
//                Task removedTask = tasks.remove(taskNumber);
//                Storage.saveTasks(tasks);
//                ui.taskDeleted(removedTask, tasks.size());
//            } else {
//                throw new BuzzException("Invalid task number!");
//            }
//        } catch (NumberFormatException e) {
//            throw new BuzzException("Please provide a valid task number.");
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    private void resetTasks(TaskList tasks, Ui ui) {
//        ui.confirmReset();
//        Scanner scanner = new Scanner(System.in);
//        String confirmation = scanner.nextLine().trim();
//
//        if (!confirmation.equalsIgnoreCase("BUZZ")) {
//            ui.showMessage("Buzz: Reset cancelled. Your tasks are safe. ✅");
//            return;
//        }
//
//        try {
//            tasks.clear();
//            Storage.clearStorage();
//            ui.showMessage("Buzz: All tasks have been reset. 🚀");
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't reset tasks! " + e.getMessage());
//        }
//    }
//
//    private void handleEvent(String argument, TaskList tasks, Ui ui) throws BuzzException {
//        String[] details = argument.split(" from ", 2);
//        if (details.length < 2) {
//            throw new BuzzException("Invalid event format! Use: event [desc] from [start] to [end]");
//        }
//        String[] times = details[1].split(" to ", 2);
//        if (times.length < 2) {
//            throw new BuzzException("Invalid event format! Missing 'to [end]'.");
//        }
//        addTask(new Event(details[0], times[0], times[1]), tasks, ui);
//    }
//
//    private void handleDeadline(String argument, TaskList tasks, Ui ui) throws BuzzException {
//        String[] details = argument.split(" by ", 2);
//        if (details.length < 2) {
//            throw new BuzzException("Invalid deadline format! Use: deadline [desc] by [due date]");
//        }
//        addTask(new Deadline(details[0], details[1]), tasks, ui);
//    }
//}
