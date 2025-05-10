package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import harry.exception.HarryException;

/**
 * Represents an abstract command that can be executed.
 */
public abstract class Command {
    /**
     * Executes the command with the given task list, UI, and storage components.
     *
     * @param tasks   The task list to modify.
     * @param ui      The UI component to display messages.
     * @param storage The storage component to save changes.
     * @throws HarryException If an error occurs during execution.
     */
    public abstract void execute(TaskList tasks, Ui ui, Storage storage) throws HarryException;
    /**
     * Determines whether this command is an exit command.
     *
     * @return false by default, unless overridden.
     */
    public boolean isExit() {
        return false;
    }
}

