package harry.storage;

import harry.task.Task;
import harry.task.Todo;
import harry.task.Deadline;
import harry.task.Event;
import harry.exception.HarryException;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles loading and saving tasks to a file.
 */
public class Storage {
    private static final String DIRECTORY = "data";
    private static final String FILE_PATH = DIRECTORY + "/harry.txt";

    /**
     * Loads tasks from a file.
     *
     * @param filePath The file path to load tasks from.
     * @return A list of tasks loaded from storage.
     * @throws HarryException If an error occurs during file reading.
     */
    public ArrayList<Task> loadTasks(String filePath) throws HarryException {
        ArrayList<Task> tasks = new ArrayList<>();
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            System.out.println("File not found: " + filePath);
            return tasks;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Task task = parseTask(line);
                if (task != null) {
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            throw new HarryException("Error loading tasks: " + e.getMessage());
        }
        return tasks;
    }

    /**
     * Saves tasks to a file.
     *
     * @param tasks The list of tasks to save.
     * @throws HarryException If an error occurs during file writing.
     */
    public void saveTasks(List<Task> tasks) throws HarryException {
        try {
            Files.createDirectories(Paths.get(DIRECTORY));
            FileWriter writer = new FileWriter(FILE_PATH);
            for (Task task : tasks) {
                writer.write(task.toSaveFormat() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            throw new HarryException("Error saving tasks: " + e.getMessage());
        }
    }

    /**
     * Parses a line from the storage file into a Task object.
     *
     * @param line A string representing a stored task.
     * @return A Task object or null if the format is invalid.
     * @throws HarryException If the task format is invalid.
     */
    private Task parseTask(String line) throws HarryException {
        String[] parts = line.split(" \\| ");
        if (parts.length < 3) {
            throw new HarryException("Invalid task format: " + line);
        }
        boolean isDone = parts[1].equals("1");

        return switch (parts[0]) {
            case "T" -> new Todo(parts[2], isDone);
            case "D" -> parts.length == 4 ? new Deadline(parts[2], parts[3], isDone) : null;
            case "E" -> parts.length == 5 ? new Event(parts[2], parts[3], parts[4], isDone) : null;
            default -> null;
        };
    }
}




