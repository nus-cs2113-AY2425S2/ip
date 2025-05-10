package buzz.utils;

import buzz.features.Task;
import buzz.features.Todo;
import buzz.features.Deadline;
import buzz.features.Event;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * The Storage class handles file operations for persisting tasks.
 * It provides methods to create storage, save, load, append, and clear tasks in the storage file.
 */

public class Storage {
    private static final String FILE_PATH = "./data/buzz.txt";

    /**
     * Creates the storage file and its parent directories if they do not exist.
     *
     * @throws IOException if an I/O error occurs during file or directory creation.
     */

    public static void createStorage() throws IOException {
        File file = new File(FILE_PATH);
        File parentDir = file.getParentFile();

        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        if (!file.exists()) {
            file.createNewFile();
        }
    }

    /**
     * Appends a task to the storage file in a specific file format.
     *
     * @param task the task to be appended to storage.
     * @throws IOException if an I/O error occurs while writing to the file.
     */

    public static void appendTaskToStorage(Task task) throws IOException {
        createStorage();
        FileWriter writer = new FileWriter(FILE_PATH, true);
        writer.write(taskToFileFormat(task) + System.lineSeparator());
        writer.close();
    }

    /**
     * Saves an array of tasks to the storage file, overwriting any existing content.
     *
     * @param tasks     the array of tasks to be saved.
     * @param taskCount the number of valid tasks in the array.
     * @throws IOException if an I/O error occurs while writing to the file.
     */

    public static void saveTasks(Task[] tasks, int taskCount) throws IOException {
        FileWriter writer = new FileWriter(FILE_PATH);
        for (int i = 0; i < taskCount; i++) {
            writer.write(taskToFileFormat(tasks[i]) + System.lineSeparator());
        }
        writer.close();
    }

    /**
     * Loads tasks from the storage file up to a specified maximum number.
     *
     * @param maxSize the maximum number of tasks to load.
     * @return an array of tasks loaded from the file.
     * @throws IOException if an I/O error occurs while reading the file.
     */
    public static Task[] loadTasks(int maxSize) throws IOException {
        createStorage();
        Task[] tempTasks = new Task[maxSize];
        File file = new File(FILE_PATH);

        Scanner scanner = new Scanner(file);
        int index = 0;
        while (scanner.hasNextLine() && index < maxSize) {
            String line = scanner.nextLine();
            Task task = parseTask(line);
            if (task != null) {
                tempTasks[index++] = task;
            }
        }
        scanner.close();

        // Resize the array to only include valid tasks
        Task[] tasks = new Task[index];
        System.arraycopy(tempTasks, 0, tasks, 0, index);
        return tasks;
    }


    /**
     * Clears the contents of the storage file.
     *
     * @throws IOException if an I/O error occurs while clearing the file.
     */
    public static void clearStorage() throws IOException {
        createStorage();
        new FileWriter(FILE_PATH, false).close();
    }


    /**
     * Converts a Task object into its file storage format representation.
     *
     * @param task the task to convert.
     * @return a string representing the task in storage format.
     */
    private static String taskToFileFormat(Task task) {
        if (task instanceof Todo) {
            return "T | " + (task.getStatusIcon().equals("X") ? "1" : "0") + " | " + task.getDescription();
        } else if (task instanceof Deadline) {
            Deadline d = (Deadline) task;
            return "D | " + (d.getStatusIcon().equals("X") ? "1" : "0") + " | " + d.getDescription() + " | " + d.by;
        } else if (task instanceof Event) {
            Event e = (Event) task;
            return "E | " + (e.getStatusIcon().equals("X") ? "1" : "0") + " | " + e.getDescription() + " | " + e.from + " | " + e.to;
        }
        return "";
    }

    /**
     * Parses a line from the storage file and converts it into a Task object.
     *
     * @param line the line from the storage file representing a task.
     * @return the Task object parsed from the line, or null if the line is invalid.
     */
    private static Task parseTask(String line) {
        String[] parts = line.split(" \\| ");
        if (parts.length < 3) {
            return null;
        }

        String type = parts[0];
        boolean isDone = parts[1].equals("1");
        String description = parts[2];

        switch (type) {
        case "T":
            Todo todo = new Todo(description);
            if (isDone) todo.markAsDone();
            return todo;
        case "D":
            if (parts.length < 4) return null;
            Deadline deadline = new Deadline(description, parts[3]);
            if (isDone) deadline.markAsDone();
            return deadline;
        case "E":
            if (parts.length < 5) return null;
            Event event = new Event(description, parts[3], parts[4]);
            if (isDone) event.markAsDone();
            return event;
        default:
            return null;
        }
    }
}


