package buzz.features;

import buzz.utils.BuzzException;
import buzz.utils.Storage;
import buzz.utils.Ui;

import java.io.IOException;


/**
 * Represents a list of tasks and provides methods to manipulate the tasks,
 * such as adding, removing, updating, and persisting them.
 */
public class TaskList {
    protected Task[] tasks = new Task[100];
    private int taskCount = 0;

    /**
     * Loads tasks from the provided array into the task list.
     * Only tasks up to the capacity of the internal array are loaded.
     *
     * @param loadedTasks an array of tasks loaded from storage
     * @param count       the number of tasks to load
     */
    public void loadTasks(Task[] loadedTasks, int count) {
        for (int i = 0; i < count && i < tasks.length; i++) {
            tasks[i] = loadedTasks[i];
        }
        taskCount = Math.min(count, tasks.length);
    }

    /**
     * Returns the number of tasks currently stored.
     * This method counts only non-null tasks.
     *
     * @return the number of tasks in the list
     */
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

    /**
     * Retrieves the task at the specified index.
     *
     * @param index the index of the task to retrieve
     * @return the task at the specified index
     * @throws BuzzException if the index is invalid
     */
    public Task get(int index) throws BuzzException {
        if (index < 0 || index >= taskCount) {
            throw new BuzzException("Buzz: Invalid task index! 🚨");
        }
        return tasks[index];
    }

    public void clear() {
        for (int i = 0; i < taskCount; i++) {
            tasks[i] = null;
        }
        taskCount = 0;
    }

    public void add(Task task) throws BuzzException {
        if (taskCount >= tasks.length) {
            throw new BuzzException("Buzz: Task list is full! ❌");
        }
        tasks[taskCount++] = task;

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
    public void deleteTask(int taskNumber, Ui ui) throws BuzzException {
        Task removedTask = remove(taskNumber);
        try {
            Storage.saveTasks(tasks, taskCount);
            ui.taskDeleted(removedTask, taskCount);
        } catch (IOException e) {
            ui.showMessage("Buzz: Couldn't save changes! " + e.getMessage());
        }
    }

    /**
     * Resets the task list by clearing all tasks and the storage file.
     * Updates the user interface with the reset status.
     *
     * @param ui the user interface for feedback
     */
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

