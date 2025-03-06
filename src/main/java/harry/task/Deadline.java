package harry.task;

import harry.exception.HarryException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Represents a task with a deadline.
 */
public class Deadline extends Task {
    private final LocalDateTime by;
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");
    private static final DateTimeFormatter OUTPUT_FORMAT = DateTimeFormatter.ofPattern("MMM d yyyy, h:mm a");

    /**
     * Creates a Deadline task with a description and deadline.
     * @param description The task description.
     * @param by The deadline for the task.
     * @throws HarryException If the deadline format is invalid.
     */
    public Deadline(String description, String by) throws HarryException {
        super(description);
        try {
            this.by = LocalDateTime.parse(by, INPUT_FORMAT); // Attempt to parse the date-time string
        } catch (DateTimeParseException e) {
            throw new HarryException("OOPS!!! Invalid deadline format. Please use 'yyyy-MM-dd HHmm'.");
        }
    }

    /**
     * Creates a Deadline task with a description, deadline, and completion status.
     * @param description The task description.
     * @param by The deadline for the task.
     * @param isDone Whether the task is completed.
     * @throws HarryException If the deadline format is invalid.
     */
    public Deadline(String description, String by, boolean isDone) throws HarryException {
        super(description, isDone);
        try {
            this.by = LocalDateTime.parse(by, INPUT_FORMAT);
        } catch (DateTimeParseException e) {
            throw new HarryException("OOPS!!! Invalid deadline format. Please use 'yyyy-MM-dd HHmm'.");
        }
    }

    /**
     * Returns a string representation of the Deadline task.
     * The string includes the task's status, description, and the formatted deadline.
     *
     * @return A string representation of the Deadline task.
     */
    @Override
    public String toString() {
        return "[D]" + "[" + getStatusIcon() + "]" + " " + description + " (by: " + by.format(OUTPUT_FORMAT) + ")";
    }

    /**
     * Returns the task in a format suitable for saving to a file.
     * The saved format includes the task type, completion status, description, and deadline.
     *
     * @return A string representing the task in a format suitable for saving.
     */
    @Override
    public String toSaveFormat() {
        return "D | " + (isDone ? "1" : "0") + " | " + description + " | " + by.format(INPUT_FORMAT);
    }

    /**
     * Checks if the task's deadline falls on a specific date.
     *
     * @param date The date to check against.
     * @return true if the deadline is on the specified date, false otherwise.
     */
    public boolean isOnDate(LocalDate date) {
        return by.toLocalDate().equals(date);
    }
}


