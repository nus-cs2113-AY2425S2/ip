package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import harry.exception.HarryException;

public class MarkCommand extends Command {
    private final int index;

    public MarkCommand(int index) {
        this.index = index;
    }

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

