package harry.task;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Storage {
    private static final String DIRECTORY = "data";  // Storing data in project root
    private static final String FILE_PATH = DIRECTORY + "/harry.txt";  // OS-independent path

    public ArrayList<Task> loadTasks() {
        ArrayList<Task> tasks = new ArrayList<>();
        Path filePath = Paths.get(FILE_PATH);

        if (!Files.exists(filePath)) {
            return tasks; // Return empty list if file does not exist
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
            System.out.println("Error loading tasks: " + e.getMessage());
        }
        return tasks;
    }

    public void saveTasks(List<Task> tasks) {
        try {
            Files.createDirectories(Paths.get(DIRECTORY)); // Ensure directory exists
            FileWriter writer = new FileWriter(FILE_PATH);
            for (Task task : tasks) {
                writer.write(task.toSaveFormat() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    private Task parseTask(String line) {
        String[] parts = line.split(" \\| ");
        if (parts.length < 3) {
            return null; // Invalid format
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


