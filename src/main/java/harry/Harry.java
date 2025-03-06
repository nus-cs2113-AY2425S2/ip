package harry;

import harry.exception.HarryException;
import harry.tasklist.TaskList;
import harry.storage.Storage;
import harry.ui.Ui;
import harry.command.Command;
import harry.parser.Parser;

/**
 * The main class for the Harry task manager application.
 */
public class Harry {

    private final Storage storage;
    private TaskList tasks;
    private final Ui ui;
    private static final String FILE_PATH = "data/harry.txt";

    /**
     * Constructs a Harry instance, initializing UI, storage, and task list.
     */
    public Harry() {
        ui = new Ui();
        storage = new Storage();
        try {
            tasks = new TaskList(storage.loadTasks(FILE_PATH));
        } catch (HarryException e) {
            ui.showLoadingError();
            tasks = new TaskList();
        }
    }

    /**
     * Runs the main execution loop for handling user commands.
     */
    public void run() {
        ui.showWelcome();
        boolean isExit = false;
        while (!isExit) {
            try {
                String fullCommand = ui.readCommand();
                ui.showLine(); // show the divider line
                Command c = Parser.parse(fullCommand);
                c.execute(tasks, ui, storage);
                isExit = c.isExit();
            } catch (HarryException e) {
                ui.showError(e.getMessage());
            } finally {
                ui.showLine();
            }
        }
    }

    /**
     * The main entry point of the application.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        new Harry().run();
    }
}








