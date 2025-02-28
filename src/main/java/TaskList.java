import java.util.ArrayList;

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
}
