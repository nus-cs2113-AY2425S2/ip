package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;

/**
 * Command to find and display tasks that contain a specific keyword in their description.
 * This command filters tasks based on a search keyword and shows matching tasks to the user.
 */
public class FindCommand extends Command {
    private final String keyword;

    /**
     * Constructor for FindCommand.
     *
     * @param keyword The keyword to search for in the task descriptions.
     */
    public FindCommand(String keyword) {
        this.keyword = keyword;
    }

    /**
     * Executes the command to find tasks that match the specified keyword.
     * If matching tasks are found, they are displayed to the user.
     *
     * @param tasks   The TaskList containing all tasks.
     * @param ui      The user interface object used to show messages to the user.
     * @param storage The storage object used to interact with saved data (not used in this command).
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        tasks.findTasks(keyword, ui);
    }
}
