package harry.tasklist;

import harry.task.Task;
import harry.ui.Ui;
import harry.exception.HarryException;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages a list of tasks, providing methods to add, delete, mark, and unmark tasks.
 */
public class TaskList {
    private final List<Task> tasks;

    /**
     * Constructs an empty TaskList.
     */
    public TaskList() {
        this.tasks = new ArrayList<>();
    }

    /**
     * Constructs a TaskList with existing tasks.
     *
     * @param tasks The list of tasks to initialize with.
     */
    public TaskList(List<Task> tasks) {
        this.tasks = tasks;
    }

    /**
     * Adds a task to the list and displays confirmation.
     *
     * @param task The task to add.
     * @param ui   The UI instance to display messages.
     */
    public void addTask(Task task, Ui ui) {
        tasks.add(task);
        ui.showTaskAdded(task, tasks.size());
    }

    /**
     * Deletes a task from the list if the index is valid.
     *
     * @param index The index of the task to delete.
     * @param ui    The UI instance to display messages.
     * @throws HarryException If the index is invalid.
     */
    public void deleteTask(int index, Ui ui) throws HarryException {
        if (isValidIndex(index)) { // Fix: Remove negation
            Task removedTask = tasks.remove(index);
            ui.showTaskDeleted(removedTask, tasks.size());
        } else {
            throw new HarryException("Invalid task number!");
        }
    }

    /**
     * Marks a task as done if the index is valid.
     *
     * @param index The index of the task to mark.
     * @param ui    The UI instance to display messages.
     * @throws HarryException If the index is invalid.
     */
    public void markTask(int index, Ui ui) throws HarryException {
        if (isValidIndex(index)) { // Fix: Remove negation
            tasks.get(index).markAsDone();
            ui.showTaskMarked(tasks.get(index));
        } else {
            throw new HarryException("Invalid task number!");
        }
    }

    /**
     * Marks a task as not done if the index is valid.
     *
     * @param index The index of the task to unmark.
     * @param ui    The UI instance to display messages.
     * @throws HarryException If the index is invalid.
     */
    public void unmarkTask(int index, Ui ui) throws HarryException {
        if (isValidIndex(index)) { // Fix: Remove negation
            tasks.get(index).markAsNotDone();
            ui.showTaskUnmarked(tasks.get(index));
        } else {
            throw new HarryException("Invalid task number!");
        }
    }

    /**
     * Displays the current list of tasks.
     *
     * @param ui The UI instance to display messages.
     */
    public void listTasks(Ui ui) {
        if (tasks.isEmpty()) {
            ui.showMessage("You have no tasks in your list.");
        } else {
            ui.showTaskList(tasks);
        }
    }

    /**
     * Returns the list of tasks.
     *
     * @return The list of tasks.
     */
    public List<Task> getTasks() {
        return tasks;
    }

    /**
     * Checks if the given index is within the valid range of the task list.
     *
     * @param index The index to check.
     * @return True if the index is valid, false otherwise.
     */
    private boolean isValidIndex(int index) {
        return index >= 0 && index < tasks.size();
    }
}


