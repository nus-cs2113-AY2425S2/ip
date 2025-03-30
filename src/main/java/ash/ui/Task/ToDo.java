package ash.ui.Task;

public class ToDo extends Task {
    public ToDo(String title) {
        super(title);
        setType("[T]");
    }

    @Override
    public String toFileString() {
        return super.toFileString();
    }
}
