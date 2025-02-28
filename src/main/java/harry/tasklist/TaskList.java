package harry.tasklist;

import harry.task.Task;
import harry.ui.Ui;
import harry.exception.HarryException;
import java.util.ArrayList;
import java.util.List;

public class TaskList {
    private final List<Task> tasks;

    public TaskList() {
        this.tasks = new ArrayList<>();
    }

    public TaskList(List<Task> tasks) {
        this.tasks = tasks;
    }

    public void addTask(Task task, Ui ui) {
        tasks.add(task);
        ui.showTaskAdded(task, tasks.size());
    }

    public void deleteTask(int index, Ui ui) throws HarryException {
        if (isValidIndex(index)) { // Fix: Remove negation
            Task removedTask = tasks.remove(index);
            ui.showTaskDeleted(removedTask, tasks.size());
        } else {
            throw new HarryException("Invalid task number!");
        }
    }

    public void markTask(int index, Ui ui) throws HarryException {
        if (isValidIndex(index)) { // Fix: Remove negation
            tasks.get(index).markAsDone();
            ui.showTaskMarked(tasks.get(index));
        } else {
            throw new HarryException("Invalid task number!");
        }
    }

    public void unmarkTask(int index, Ui ui) throws HarryException {
        if (isValidIndex(index)) { // Fix: Remove negation
            tasks.get(index).markAsNotDone();
            ui.showTaskUnmarked(tasks.get(index));
        } else {
            throw new HarryException("Invalid task number!");
        }
    }

    public void listTasks(Ui ui) {
        if (tasks.isEmpty()) {
            ui.showMessage("You have no tasks in your list.");
        } else {
            ui.showTaskList(tasks);
        }
    }

    public List<Task> getTasks() {
        return tasks;
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < tasks.size();
    }
}


