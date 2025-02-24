package buzz.features;

import buzz.utils.BuzzException;
import buzz.utils.Storage;
import buzz.utils.Ui;

import java.io.IOException;

public class TaskList {
    protected Task[] tasks = new Task[100];
    private int taskCount = 0;

    public void loadTasks(Task[] loadedTasks, int count) {
        for (int i = 0; i < count && i < tasks.length; i++) {
            tasks[i] = loadedTasks[i];
        }
        taskCount = Math.min(count, tasks.length);
    }

    public int getSize() {
        int count = 0;
        for (Task task : tasks) {
            if (task != null) {
                count++;
            }
        }
        return count;
    }

    public boolean isEmpty() {
        return taskCount == 0;
    }

    public Task get(int index) throws BuzzException {
        if (index < 0 || index >= taskCount) {
            throw new BuzzException("Buzz: Invalid task index! 🚨");
        }
        return tasks[index];
    }

    public void add(Task task) throws BuzzException {
        if (taskCount >= tasks.length) {
            throw new BuzzException("Buzz: Task list is full! ❌");
        }
        tasks[taskCount++] = task;

    }

    public Task remove(int index) throws BuzzException {
        if (index < 0 || index >= taskCount) {
            throw new BuzzException("Buzz: Invalid task index! ❌");
        }
        Task removedTask = tasks[index];
        for (int i = index; i < taskCount - 1; i++) {
            tasks[i] = tasks[i + 1];
        }
        tasks[--taskCount] = null;

        return removedTask;
    }

    public void clear() {
        for (int i = 0; i < taskCount; i++) {
            tasks[i] = null;
        }
        taskCount = 0;
    }

    public void addTask(Task task, Ui ui) throws BuzzException {
        add(task);
        try {
            Storage.appendTaskToStorage(task);
            ui.taskAdded(task, taskCount);
        } catch (IOException e) {
            ui.showMessage("Buzz: Couldn't save task! " + e.getMessage());
        }
    }

    public void markTaskAsDone(int taskNumber, Ui ui) throws BuzzException {
        get(taskNumber).markAsDone();
        try {
            Storage.saveTasks(tasks, taskCount);
            ui.taskMarkedDone(get(taskNumber));
        } catch (IOException e) {
            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
        }
    }

    public void markTaskAsNotDone(int taskNumber, Ui ui) throws BuzzException {
        get(taskNumber).markAsUndone();
        try {
            Storage.saveTasks(tasks, taskCount);
            ui.taskMarkedUndone(get(taskNumber));
        } catch (IOException e) {
            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
        }
    }

    public void deleteTask(int taskNumber, Ui ui) throws BuzzException {
        Task removedTask = remove(taskNumber);
        try {
            Storage.saveTasks(tasks, taskCount);
            ui.taskDeleted(removedTask, taskCount);
        } catch (IOException e) {
            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
        }
    }

    public void resetTasks(Ui ui) {
        try {
            clear();
            Storage.clearStorage();
            ui.showMessage("Buzz: All tasks have been reset. 🚀");
        } catch (IOException e) {
            ui.showMessage("Buzz: Couldn't reset tasks! " + e.getMessage());
        }
    }

    public void listTasks(Ui ui) {
        ui.listTasks(tasks, taskCount);
    }

    public Task[] getTasks() {
        return tasks;
    }

    public int getMaxSize() {
        return tasks.length;
    }

    //Added function here
    private void saveTasks() {
        try {
            Storage.saveTasks(tasks, taskCount); // ✅ Always save to file after changes
        } catch (IOException e) {
            System.out.println("Buzz: Couldn't save changes! " + e.getMessage());
        }
    }
}


//package buzz.utils;
//
//import buzz.features.Task;
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class TaskList {
//    private final ArrayList<Task> tasks;
//
//    public TaskList() {
//        this.tasks = new ArrayList<>();
//    }
//
//    public void loadTasks(List<Task> loadedTasks) {
//        this.tasks.addAll(loadedTasks);
//    }
//
//    public int getSize() {
//        return tasks.size();
//    }
//
//    public boolean isEmpty() {
//        return tasks.isEmpty();
//    }
//
//    public int size() {
//        return tasks.size();
//    }
//
//    public Task get(int index) throws BuzzException {
//        if (index < 0 || index >= tasks.size()) {
//            throw new BuzzException("Invalid task index!");
//        }
//        return tasks.get(index);
//    }
//
//    public void add(Task task) {
//        tasks.add(task);
//    }
//
//    public Task remove(int index) throws BuzzException {
//        if (index < 0 || index >= tasks.size()) {
//            throw new BuzzException("Invalid task index!");
//        }
//        return tasks.remove(index);
//    }
//
//    public void clear() {
//        tasks.clear();
//    }
//
//    public void addTask(Task task, Ui ui) throws BuzzException {
//        tasks.add(task);
//        try {
//            Storage.appendTaskToStorage(task);
//            ui.taskAdded(task, tasks.size());
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't save task! " + e.getMessage());
//        }
//    }
//
//    public void markTaskAsDone(int taskNumber, Ui ui) throws BuzzException {
//        if (taskNumber < 0 || taskNumber >= tasks.size()) {
//            throw new BuzzException("Invalid task number!");
//        }
//        tasks.get(taskNumber).markAsDone();
//        try {
//            Storage.saveTasks(tasks);
//            ui.taskMarkedDone(tasks.get(taskNumber));
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    public void markTaskAsNotDone(int taskNumber, Ui ui) throws BuzzException {
//        if (taskNumber < 0 || taskNumber >= tasks.size()) {
//            throw new BuzzException("Invalid task number!");
//        }
//        tasks.get(taskNumber).markAsUndone();
//        try {
//            Storage.saveTasks(tasks);
//            ui.taskMarkedUndone(tasks.get(taskNumber));
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    public void deleteTask(int taskNumber, Ui ui) throws BuzzException {
//        if (taskNumber < 0 || taskNumber >= tasks.size()) {
//            throw new BuzzException("Invalid task number!");
//        }
//        Task removedTask = tasks.remove(taskNumber);
//        try {
//            Storage.saveTasks(tasks);
//            ui.taskDeleted(removedTask, tasks.size());
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
//        }
//    }
//
//    public void resetTasks(Ui ui) {
//        try {
//            tasks.clear();
//            Storage.clearStorage();
//            ui.showMessage("Buzz: All tasks have been reset. 🚀");
//        } catch (IOException e) {
//            ui.showMessage("Buzz: Couldn't reset tasks! " + e.getMessage());
//        }
//    }
//
//    public void listTasks(Ui ui) {
//        ui.listTasks(tasks);
//    }
//}
//
////package buzz.utils;
////
////import buzz.features.Task;
////import java.io.IOException;
////import java.util.ArrayList;
////import java.util.List;
////
////public class TaskList {
////    private final ArrayList<Task> tasks;
////
////    public TaskList() {
////        this.tasks = new ArrayList<>();
////    }
////
////    public void loadTasks(List<Task> loadedTasks) {
////        this.tasks.addAll(loadedTasks);
////    }
////
////    public int getSize() {
////        return tasks.size();
////    }
////
////    public void addTask(Task task, Ui ui) throws BuzzException {
////        tasks.add(task);
////        try {
////            Storage.appendTaskToStorage(task);
////            ui.taskAdded(task, tasks.size());
////        } catch (IOException e) {
////            ui.showMessage("Buzz: Couldn't save task! " + e.getMessage());
////        }
////    }
////
////    public void markTaskAsDone(int taskNumber, Ui ui) throws BuzzException {
////        if (taskNumber < 0 || taskNumber >= tasks.size()) {
////            throw new BuzzException("Invalid task number!");
////        }
////        tasks.get(taskNumber).markAsDone();
////        try {
////            Storage.saveTasks(tasks);
////            ui.taskMarkedDone(tasks.get(taskNumber));
////        } catch (IOException e) {
////            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
////        }
////    }
////
////    public void markTaskAsNotDone(int taskNumber, Ui ui) throws BuzzException {
////        if (taskNumber < 0 || taskNumber >= tasks.size()) {
////            throw new BuzzException("Invalid task number!");
////        }
////        tasks.get(taskNumber).markAsUndone();
////        try {
////            Storage.saveTasks(tasks);
////            ui.taskMarkedUndone(tasks.get(taskNumber));
////        } catch (IOException e) {
////            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
////        }
////    }
////
////    public void deleteTask(int taskNumber, Ui ui) throws BuzzException {
////        if (taskNumber < 0 || taskNumber >= tasks.size()) {
////            throw new BuzzException("Invalid task number!");
////        }
////        Task removedTask = tasks.remove(taskNumber);
////        try {
////            Storage.saveTasks(tasks);
////            ui.taskDeleted(removedTask, tasks.size());
////        } catch (IOException e) {
////            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
////        }
////    }
////
////    public void resetTasks(Ui ui) {
////        try {
////            tasks.clear();
////            Storage.clearStorage();
////            ui.showMessage("Buzz: All tasks have been reset. 🚀");
////        } catch (IOException e) {
////            ui.showMessage("Buzz: Couldn't reset tasks! " + e.getMessage());
////        }
////    }
////
////    public void listTasks(Ui ui) {
////        ui.listTasks(tasks);
////    }
////
////    public Task get(int taskNumber) {
////    }
////}
