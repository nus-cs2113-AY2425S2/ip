package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import harry.task.Task;
import harry.exception.HarryException;

/**
 * Represents a command to add a task to the task list.
 */
public class AddCommand extends Command {
    private final Task task;

    /**
     * Constructs an AddCommand with the specified task.
     *
     * @param task The task to be added.
     */
    public AddCommand(Task task) {
        this.task = task;
    }

    /**
     * Executes the add task command by adding the task to the task list,
     * displaying a confirmation message, and saving the updated task list.
     *
     * @param tasks   The task list to which the task will be added.
     * @param ui      The UI component to show messages.
     * @param storage The storage component to save the task list.
     * @throws HarryException If an error occurs during saving.
     */
    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws HarryException {
        tasks.addTask(task, ui);
        storage.saveTasks(tasks.getTasks());
    }
}

