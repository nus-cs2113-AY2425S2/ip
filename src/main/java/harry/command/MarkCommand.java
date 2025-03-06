package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import harry.exception.HarryException;

/**
 * Represents a command to mark a task as done.
 */
public class MarkCommand extends Command {
    private final int index;

    /**
     * Constructs a MarkCommand with the specified task index.
     *
     * @param index The index of the task to be marked as done.
     */
    public MarkCommand(int index) {
        this.index = index;
    }

    /**
     * Executes the mark command by setting the task status to done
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
        tasks.markTask(index, ui);
        ui.showMessage("Task marked as done.");
        storage.saveTasks(tasks.getTasks());
    }
}

