package harry.task;

/**
 * Represents a todo task.
 */
public class Todo extends Task {

    /**
     * Creates a Todo task with a description.
     * @param description The task description.
     */
    public Todo(String description) {
        super(description);
    }

    /**
     * Creates a Todo task with a description and completion status.
     * @param description The task description.
     * @param isDone Whether the task is completed.
     */
    public Todo(String description, boolean isDone) {
        super(description, isDone);
    }

    @Override
    public String toString() {
        return "[T]" + "[" + getStatusIcon() + "]" + " " + description;
    }

    @Override
    public String toSaveFormat() {
        return "T | " + (isDone ? "1" : "0") + " | " + description;
    }
}


