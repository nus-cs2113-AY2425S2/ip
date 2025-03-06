package ash.ui;

import java.util.ArrayList;
import ash.ui.Task;

/**
 * Manages a list of tasks, allowing adding, deleting, and retrieving tasks.
 */
public class TaskList {
    ArrayList<Task> taskList = new ArrayList<>();

    /**
     * Retrieves a task by index.
     *
     * @param index the index of the task
     * @return the task at the specified index
     */
    Task getTask(int index) {
        return taskList.get(index);
    }

    /**
     * Adds a task to the list.
     *
     * @param task the task to add
     */
    void addTask(Task task) {
        taskList.add(task);
    }

    /**
     * Deletes a task from the list.
     *
     * @param task the task to delete
     */
    void deleteTask(Task task) {
        taskList.remove(task);
    }

    /**
     * Prints all tasks in the list.
     */
    void printList() {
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
    int size() {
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
            if(task.title.contains(keyword)) {
                System.out.print("     " + index + ".");
                task.printTask();
                index++;
            }

        }
    }
}
