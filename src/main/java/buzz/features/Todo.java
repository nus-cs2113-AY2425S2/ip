package buzz.features;

/**
 * Represents a simple Todo task.
 * Inherits from Task and does not include any additional fields.
 */
public class Todo extends Task {
    public Todo(String description) {
        super(description);
    }

    @Override
    public String toString() {
        return "[T]" + super.toString();
    }
}
