package buzz;

import buzz.features.Task;
import java.util.Scanner;
import java.io.IOException;
import buzz.utils.Storage;
import buzz.features.TaskList;
import buzz.utils.Ui;
import buzz.utils.Parser;

/**
 * The Buzz class serves as the main entry point for the application.
 * It initializes the user interface, task list, parser, and handles the main input loop.
 */
public class Buzz {
    private static final Ui ui = new Ui();
    private static final TaskList taskList = new TaskList();
    private static final Scanner scanner = new Scanner(System.in);
    private static final Parser parser = new Parser();

    /**
     * The main method to start the Buzz application.
     * It greets the user, loads tasks from storage, and enters an input loop
     * to continuously process user commands.
     *
     * @param args the command line arguments (not used)
     */
    public static void main(String[] args) {
        ui.greet();
        loadTasksFromStorage();

        while (true) {
            ui.promptUser();
            String input = scanner.nextLine();

            try {
                parser.processInput(input, taskList, ui);
            } catch (Exception e) {
                ui.showError(e.getMessage());
            }
        }
    }

    /**
     * Loads tasks from the storage file into the task list.
     * This method creates the storage file if it does not exist,
     * loads the tasks up to the maximum allowed size, and displays
     * a message indicating the number of tasks loaded.
     */
    public static void loadTasksFromStorage() {
        try {
            Storage.createStorage();
            Task[] loadedTasks = Storage.loadTasks(taskList.getMaxSize());
            taskList.loadTasks(loadedTasks, loadedTasks.length);
            ui.showMessage("Buzz: Loaded " + taskList.getSize() + " tasks from storage.");
        } catch (IOException e) {
            ui.showMessage("Buzz: Could not load tasks: " + e.getMessage());
        }
    }
}


