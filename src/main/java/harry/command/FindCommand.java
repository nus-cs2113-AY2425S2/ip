package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;

public class FindCommand extends Command {
    private final String keyword;

    public FindCommand(String keyword) {
        this.keyword = keyword;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        tasks.findTasks(keyword, ui);
    }
}
