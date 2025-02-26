package buzz.features;


/**
 * Represents an event task that has a start time and an end time.
 * In addition to a description and completion status, it stores the event's timing details.
 */
public class Event extends Task {
    public String from;
    public String to;

/**
 * Constructs an Event with the specified description, start time, and end time.
 *
 * @param description the description of the event
 * @param from        the start time of the event
 * @param to          the end time of the event
 * */
    public Event(String description, String from, String to) {
        super(description);
        this.from = from;
        this.to = to;
    }

    @Override
    public String toString() {
        return "[E]" + super.toString() + " (from: " + from + " to: " + to + ")";
    }
}
