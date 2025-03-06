package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import java.time.LocalDate;
import java.util.List;
import harry.task.Task;

/**
 * Command to find and display tasks that match a specific date.
 * This command filters tasks based on their associated date and shows them to the user.
 */
public class FindByDateCommand extends Command {
    private final LocalDate date;

    /**
     * Constructor for FindByDateCommand.
     *
     * @param date The date to search for tasks.
     */
    public FindByDateCommand(LocalDate date) {
        this.date = date;
    }

    /**
     * Executes the command to find tasks by the specified date.
     * If tasks are found, they are displayed to the user, otherwise a message is shown indicating no tasks are found.
     *
     * @param tasks   The TaskList containing all tasks.
     * @param ui      The user interface object used to show messages to the user.
     * @param storage The storage object used to interact with saved data (not used in this command).
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        List<Task> matchingTasks = tasks.findByDate(date);
        if (matchingTasks.isEmpty()) {
            ui.showMessage("Oops! No events found on " + date);
        } else {
            ui.showTaskList(matchingTasks);
        }
    }
}



