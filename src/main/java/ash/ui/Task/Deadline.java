package ash.ui.Task;

public class Deadline extends Task {
    String dueDate;

    public Deadline(String title, String dueDate) {
        super(title);
        setType("[D]");
        this.dueDate = dueDate;
    }

    @Override
    public void printTask() {
        System.out.println(getType() + isCompleted() + " " + getTitle() + " (by: " + dueDate + ")");
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + dueDate;
    }
}
