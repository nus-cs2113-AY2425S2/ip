package ash.ui.Task;

public class Event extends Task {
    private final String startTime;
    private final String endTime;

    public Event(String title, String startTime, String endTime) {
        super(title);
        setType("[E]");
        this.startTime = startTime;
        this.endTime = endTime;
    }

    @Override
    public void printTask() {
        System.out.println(getType() + isCompleted() + " " + getTitle() + " (from: " + startTime + " to: " + endTime + ")");
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + startTime + "|" + endTime;
    }
}
