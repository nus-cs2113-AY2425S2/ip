package ash.ui;

import java.util.ArrayList;
import ash.ui.Task;

public class TaskList {
    ArrayList<Task> taskList = new ArrayList<>();

    Task getTask(int index) {
        return taskList.get(index);
    }

    void addTask(Task task) {
        taskList.add(task);
    }

    void deleteTask(Task task) {
        taskList.remove(task);
    }

    void printList() {
        int index = 1;
        for (Task task : taskList) {
            System.out.print("     " + index + ".");
            task.printTask();
            index++;
        }
    }

    int size() {
        return taskList.size();
    }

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
