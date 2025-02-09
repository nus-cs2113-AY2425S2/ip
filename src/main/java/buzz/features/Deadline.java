package buzz.features;

public class Deadline extends Task {

    protected String by;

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
