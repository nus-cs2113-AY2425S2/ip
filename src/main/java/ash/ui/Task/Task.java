package ash.ui.Task;

public class Task {
    private boolean completed;
    private String isCompleted;
    private final String title;
    private String type;

    public Task(String title) {
        this.title = title;
        this.completed = false;
        this.isCompleted = "[ ]";
    }

    //getters

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public String isCompleted() {
        return isCompleted;
    }

    //setters

    public void setType(String type) {
        this.type = type;
    }

    public void printTask() {
        System.out.println(type + isCompleted + " " + title);
    }

    public void markCompleted() {
        completed = true;
        isCompleted = "[X]";
    }

    public void unmarkCompleted() {
        completed = false;
        isCompleted = "[ ]";
    }

    public String toFileString() {
        return type.replace("[", "").replace("]", "") + "|" + (completed ? "1" : "0") + "|" + title;
    }
}
