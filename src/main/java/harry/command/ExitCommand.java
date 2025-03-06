package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;

/**
 * Represents a command to exit the application.
 */
public class ExitCommand extends Command {

    /**
     * Executes the exit command by displaying an exit message.
     *
     * @param tasks   The task list (not used in this command).
     * @param ui      The UI instance to display messages.
     * @param storage The storage instance (not used in this command).
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        ui.showExitMessage();
    }

    /**
     * Indicates that this command is an exit command.
     *
     * @return true, since this command signifies exiting the application.
     */
    @Override
    public boolean isExit() {
        return true;
    }
}

