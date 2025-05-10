package ash.ui.Storage;
import ash.ui.Task.Task;

import java.util.ArrayList;

/**
 * Manages a list of tasks, allowing adding, deleting, and retrieving tasks.
 */
public class TaskList {
    private ArrayList<Task> taskList = new ArrayList<>();

    /**
     * Retrieves a task by index.
     *
     * @param index the index of the task
     * @return the task at the specified index
     */
    public Task getTask(int index) {
        return taskList.get(index);
    }

    /**
     * Adds a task to the list.
     *
     * @param task the task to add
     */
    public void addTask(Task task) {
        taskList.add(task);
    }

    /**
     * Deletes a task from the list.
     *
     * @param task the task to delete
     */
    public void deleteTask(Task task) {
        taskList.remove(task);
    }

    /**
     * Prints all tasks in the list.
     */
    public void printList() {
        int index = 1;
        for (Task task : taskList) {
            System.out.print("     " + index + ".");
            task.printTask();
            index++;
        }
    }

    /**
     * Gets the number of tasks in the list.
     *
     * @return the size of the task list
     */
    public int size() {
        return taskList.size();
    }

    /**
     * Retrieves all tasks in the list.
     *
     * @return the list of tasks
     */
    public ArrayList<Task> getTasks() {
        return taskList;
    }

    public void find(String keyword) {
        int index = 1;
        for (Task task : taskList) {
            if(task.getType().contains(keyword)) {
                System.out.print("     " + index + ".");
                task.printTask();
                index++;
            }

        }
    }
}