package buzz.features;


/**
 * Represents a Deadline task that includes a due date.
 * In addition to a description and completion status, it holds a due date.
 */
public class Deadline extends Task {

    public String by;


    /**
     * Constructs a new Deadline task with the specified description and due date.
     *
     * @param description the description of the deadline task
     * @param by          the due date for the task
     */
    public Deadline(String description, String by) {
        super(description);
        this.by = by;

    }

    @Override
    public String toString() {
        return "[D]" + super.toString() + " (by: " + by + ")";
    }
    //The super.toString() method will write whatever that is in the System.out.println in the listTasks() method in Buzz.java
}
