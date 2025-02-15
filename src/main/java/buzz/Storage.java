package buzz;

import buzz.features.Task;
import buzz.features.Todo;
import buzz.features.Deadline;
import buzz.features.Event;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Storage {
    private static final String FILE_PATH = "./data/buzz.txt";

    /**
     * Ensures that the storage file and its parent directory exist.
     */
    protected static void createStorage() throws IOException {
        File file = new File(FILE_PATH);
        File parentDir = file.getParentFile();

        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs(); // Create "data" directory if missing
        }

        if (!file.exists()) {
            file.createNewFile(); // Create "duke.txt" if missing
        }
    }

    /**
     * Appends a single task to storage (without overwriting existing content).
     */
    public static void appendTaskToStorage(Task task) throws IOException {
        createStorage(); // Ensure storage exists before appending
        FileWriter writer = new FileWriter(FILE_PATH, true); // Append mode
        writer.write(taskToFileFormat(task) + System.lineSeparator());
        writer.close();
    }

    /**
     * Saves all tasks to storage (overwrites existing content).
     */
    public static void saveTasks(ArrayList<Task> tasks) throws IOException {
//        createStorage(); // Ensure storage exists before writing
        FileWriter writer = new FileWriter(FILE_PATH); // Overwrite mode

        for (Task task : tasks) {
            writer.write(taskToFileFormat(task) + System.lineSeparator());
        }
        writer.close();
    }

    /**
     * Loads tasks from storage.
     * Returns an ArrayList of Task objects.
     */
    //When the program starts, Storage.loadTasks() is called and read each line from the file.
    //Then calls parseTask() to convert the line into a Task object.
    public static ArrayList<Task> loadTasks() throws IOException {
        createStorage(); // Ensure storage exists before reading
        ArrayList<Task> tasks = new ArrayList<>();
        File file = new File(FILE_PATH);

        Scanner scanner = new Scanner(file);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            Task task = parseTask(line);
            if (task != null) {
                tasks.add(task);
            }
        }
        scanner.close();
        return tasks;
    }

    /**
     * Clears all tasks from storage, effectively restarting the to-do list.
     */
    public static void clearStorage() throws IOException {
        createStorage(); // Ensure storage exists before clearing
        new FileWriter(FILE_PATH, false).close(); // Truncate file (erase contents)
    }

    /**
     * Converts a Task object to a formatted string for file storage.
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
     * Parses a line from the file and converts it into a Task object.
     */
    private static Task parseTask(String line) {
        String[] parts = line.split(" \\| ");
        if (parts.length < 3) {
            return null; // Skip invalid lines
        }

        //Extracting Task Information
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