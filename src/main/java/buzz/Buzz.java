package buzz;

import buzz.features.Task;
import java.util.Scanner;
import java.io.IOException;
import buzz.utils.Storage;
import buzz.features.TaskList;
import buzz.utils.Ui;
import buzz.utils.Parser;

public class Buzz {
    private static final Ui ui = new Ui();
    private static final TaskList taskList = new TaskList();
    private static final Scanner scanner = new Scanner(System.in);
    private static final Parser parser = new Parser();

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


