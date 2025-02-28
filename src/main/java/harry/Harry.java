package harry;

import harry.exception.HarryException;
import harry.tasklist.TaskList;
import harry.storage.Storage;
import harry.ui.Ui;
import harry.command.Command;
import harry.parser.Parser;

public class Harry {

    private final Storage storage;
    private TaskList tasks;
    private final Ui ui;
    private static final String FILE_PATH = "data/harry.txt";

    public Harry() {
        ui = new Ui();
        storage = new Storage(); // Use default constructor of Storage
        try {
            tasks = new TaskList(storage.loadTasks(FILE_PATH)); // Pass file path to loadTasks
        } catch (HarryException e) {
            ui.showLoadingError();
            tasks = new TaskList();
        }
    }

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

    public static void main(String[] args) {
        new Harry().run();
    }
}








