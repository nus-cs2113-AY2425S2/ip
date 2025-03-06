package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import harry.exception.HarryException;

/**
 * Represents a command to unmark a task as not done.
 */
public class UnmarkCommand extends Command {
    private final int index;

    /**
     * Constructs an UnmarkCommand with the specified task index.
     *
     * @param index The index of the task to be marked as not done.
     */
    public UnmarkCommand(int index) {
        this.index = index;
    }

    /**
     * Executes the unmark command by setting the task status to not done
     * and saving the updated task list.
     *
     * @param tasks   The task list.
     * @param ui      The user interface.
     * @param storage The storage system.
     * @throws HarryException If the index is invalid.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws HarryException {
        if (index < 0 || index >= tasks.getTasks().size()) {
            throw new HarryException("Invalid task number!");
        }
        tasks.unmarkTask(index, ui);
        ui.showMessage("Task marked as not done.");
        storage.saveTasks(tasks.getTasks());
    }
}

