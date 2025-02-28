package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import harry.task.Task;
import harry.exception.HarryException;

public class AddCommand extends Command {
    private final Task task;

    public AddCommand(Task task) {
        this.task = task;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) throws HarryException {
        tasks.addTask(task, ui);
        storage.saveTasks(tasks.getTasks());
    }
}

