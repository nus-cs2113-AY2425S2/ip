package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import harry.exception.HarryException;

/**
 * Represents a command to delete a task from the task list.
 */
public class DeleteCommand extends Command {
    private final int index;

    /**
     * Constructs a DeleteCommand with the specified task index.
     *
     * @param index The index of the task to be deleted.
     */
    public DeleteCommand(int index) {
        this.index = index;
    }

    /**
     * Executes the delete command by removing the task from the list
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
        tasks.deleteTask(index, ui);
        storage.saveTasks(tasks.getTasks());
    }
}

