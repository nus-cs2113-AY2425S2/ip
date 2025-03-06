package harry.task;

import harry.exception.HarryException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Represents an event task with a start and end time.
 */
public class Event extends Task {
    private final LocalDateTime from;
    private final LocalDateTime to;
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");
    private static final DateTimeFormatter OUTPUT_FORMAT = DateTimeFormatter.ofPattern("MMM d yyyy, h:mm a");

    /**
     * Creates an Event task with a description, start time, and end time.
     * @param description The event description.
     * @param from The start time of the event.
     * @param to The end time of the event.
     * @throws HarryException If the date-time format is invalid.
     */
    public Event(String description, String from, String to) throws HarryException {
        super(description);
        try {
            this.from = LocalDateTime.parse(from, INPUT_FORMAT);
            this.to = LocalDateTime.parse(to, INPUT_FORMAT);
        } catch (DateTimeParseException e) {
            throw new HarryException("OOPS!!! Invalid date-time format. Please use 'yyyy-MM-dd HHmm'.");
        }
    }

    /**
     * Creates an Event task with a description, start time, end time, and completion status.
     * @param description The event description.
     * @param from The start time of the event.
     * @param to The end time of the event.
     * @param isDone Whether the event is completed.
     * @throws HarryException If the date-time format is invalid.
     */
    public Event(String description, String from, String to, boolean isDone) throws HarryException {
        super(description, isDone);
        try {
            this.from = LocalDateTime.parse(from, INPUT_FORMAT);
            this.to = LocalDateTime.parse(to, INPUT_FORMAT);
        } catch (DateTimeParseException e) {
            throw new HarryException("OOPS!!! Invalid date-time format. Please use 'yyyy-MM-dd HHmm'.");
        }
    }

    /**
     * Returns a string representation of the Event task.
     * The string includes the task's status, description, start time, and end time.
     *
     * @return A string representation of the Event task.
     */
    @Override
    public String toString() {
        return "[E]" + "[" + getStatusIcon() + "]"
                + " " + description + " (from: " + from.format(OUTPUT_FORMAT)
                + " to: " + to.format(OUTPUT_FORMAT) + ")";
    }

    /**
     * Returns the event in a format suitable for saving to a file.
     * The saved format includes the task type, completion status, description, start time, and end time.
     *
     * @return A string representing the event in a format suitable for saving.
     */
    @Override
    public String toSaveFormat() {
        return "E | " + (isDone ? "1" : "0")
                + " | " + description + " | " + from.format(INPUT_FORMAT)
                + " | " + to.format(INPUT_FORMAT);
    }

    /**
     * Checks if the event occurs on a specific date.
     * The event is considered to occur on the specified date if the date falls within the event's start and end date.
     *
     * @param date The date to check against.
     * @return true if the event occurs on the specified date, false otherwise.
     */
    public boolean isOnDate(LocalDate date) {
        LocalDate fromDate = from.toLocalDate();
        LocalDate toDate = to.toLocalDate();
        return !date.isBefore(fromDate) && !date.isAfter(toDate);
    }
}



