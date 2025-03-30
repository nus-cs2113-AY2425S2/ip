package ash.ui.Storage;

import ash.ui.Task.Deadline;
import ash.ui.Task.Event;
import ash.ui.Task.Task;
import ash.ui.Task.ToDo;

import java.io.*;
import java.util.Scanner;

/**
 * Handles file storage operations for saving and loading tasks.
 */
public class Storage {
    private final String filePath;

    /**
     * Constructs a Storage object with the specified file path.
     *
     * @param filePath the file path to store tasks
     */
    public Storage(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Saves the tasks to a file.
     *
     * @param taskList the task list to save
     */
    public void saveTasksToFile(TaskList taskList) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Task task : taskList.getTasks()) {
                writer.write(task.toFileString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks to file.");
        }
    }

    /**
     * Loads tasks from a file and adds them to the task list.
     *
     * @param taskList the task list to populate with loaded tasks
     */
    public void loadTasksFromFile(TaskList taskList) {
        File file = new File(filePath);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] data = scanner.nextLine().split("\\|");
                Task task = null;
                switch (data[0]) {
                    case "T":
                        task = new ToDo(data[2]);
                        break;
                    case "D":
                        task = new Deadline(data[2], data[3]);
                        break;
                    case "E":
                        task = new Event(data[2], data[3], data[4]);
                        break;
                }
                if (task != null) {
                    if (data[1].equals("1")) task.markCompleted();
                    taskList.addTask(task);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks from file.");
        }
    }
}