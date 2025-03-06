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

public class Storage {
    private static final String DIRECTORY = "data";
    private static final String FILE_PATH = DIRECTORY + "/harry.txt";

    public ArrayList<Task> loadTasks(String filePath) throws HarryException {
        ArrayList<Task> tasks = new ArrayList<>();
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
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
            throw new HarryException("Error loading tasks: " + e.getMessage());
        }
        return tasks;
    }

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

    private Task parseTask(String line) throws HarryException {
        String[] parts = line.split(" \\| ");
        if (parts.length < 3) {
            throw new HarryException("Invalid task format: " + line);
        }
        boolean isDone = parts[1].equals("1");

        return switch (parts[0]) {
            case "T" -> new Todo(parts[2], isDone);
            case "D" -> parts.length == 4 ? new Deadline(parts[2], parts[3], isDone) : null;  // Handle 'D' case
            case "E" -> parts.length == 5 ? new Event(parts[2], parts[3], parts[4], isDone) : null;
            default -> null;
        };
    }
}




