package harry.command;

import harry.tasklist.TaskList;
import harry.ui.Ui;
import harry.storage.Storage;
import java.time.LocalDate;
import java.util.List;
import harry.task.Task;

public class FindByDateCommand extends Command {
    private final LocalDate date;

    public FindByDateCommand(LocalDate date) {
        this.date = date;
    }

    @Override
    public void execute(TaskList tasks, Ui ui, Storage storage) {
        List<Task> matchingTasks = tasks.findByDate(date);
        if (matchingTasks.isEmpty()) {
            ui.showMessage("Oops! No events found on " + date);
        } else {
            ui.showTaskList(matchingTasks);
        }
    }
}



