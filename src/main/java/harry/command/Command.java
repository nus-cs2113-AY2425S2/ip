package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import harry.exception.HarryException;

public abstract class Command {
    public abstract void execute(TaskList tasks, Ui ui, Storage storage) throws HarryException;
    public boolean isExit() {
        return false;
    }
}

