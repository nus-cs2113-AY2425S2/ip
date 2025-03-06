package harry.tasklist;

import harry.task.Task;
import harry.task.Deadline;
import harry.task.Event;
import harry.ui.Ui;
import harry.exception.HarryException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.stream.Collectors;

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
        if (isValidIndex(index)) {
            Task removedTask = tasks.remove(index);
            ui.showTaskDeleted(removedTask, tasks.size());
        } else {
            throw new HarryException("Invalid task number!");
        }
    }

    public void markTask(int index, Ui ui) throws HarryException {
        if (isValidIndex(index)) {
            tasks.get(index).markAsDone();
            ui.showTaskMarked(tasks.get(index));
        } else {
            throw new HarryException("Invalid task number!");
        }
    }

    public void unmarkTask(int index, Ui ui) throws HarryException {
        if (isValidIndex(index)) {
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

    public void findTasks(String keyword, Ui ui) {
        List<Task> matchingTasks = tasks.stream()
                .filter(task -> task.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());

        if (matchingTasks.isEmpty()) {
            ui.showMessage("No matching tasks found.");
        } else {
            ui.showMatchingTasks(matchingTasks);
        }
    }

    public List<Task> findByDate(LocalDate date) {
        return tasks.stream()
                .filter(task -> (task instanceof Deadline && ((Deadline) task).isOnDate(date)) ||
                        (task instanceof Event && ((Event) task).isOnDate(date)))
                .collect(Collectors.toList());
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < tasks.size();
    }
}



