package ash.ui;

import ash.ui.Storage.Storage;
import ash.ui.Storage.TaskList;
import ash.ui.UI.Parser;
import ash.ui.UI.Ui;

import java.util.Scanner;

import static ash.ui.UI.Commands.handleUserInput;

/**
 * The main class for the Ash task management application.
 */
public class Ash {
    static TaskList taskList;
    public static Ui ui;
    public static Storage storage;
    public static Parser parser;
    public static final String FILE_PATH = "tasks.txt";

    /**
     * Main entry point for the application.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        taskList = new TaskList();
        ui = new Ui();
        storage = new Storage(FILE_PATH);
        storage.loadTasksFromFile(taskList);
        parser = new Parser();
        Scanner sc = new Scanner(System.in);


        System.out.println(ui.getGreeting());

        String input = sc.nextLine();

        while (input != null) {
            switch (input) {
                case "Bye":
                    System.out.println(ui.getExit());
                    storage.saveTasksToFile(taskList);
                    return;
                case "list":
                    System.out.println(ui.getBorder());
                    taskList.printList();
                    System.out.println(ui.getBorder());
                    break;
                default:
                    handleUserInput(input, taskList);
            }
            input = sc.nextLine();
        }
    }

}
