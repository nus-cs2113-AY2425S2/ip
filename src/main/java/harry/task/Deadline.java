package harry.task;

import harry.exception.HarryException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Deadline extends Task {
    private final LocalDateTime by;
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HHmm");
    private static final DateTimeFormatter OUTPUT_FORMAT = DateTimeFormatter.ofPattern("MMM d yyyy, h:mm a");

    public Deadline(String description, String by) throws HarryException {
        super(description);
        try {
            this.by = LocalDateTime.parse(by, INPUT_FORMAT); // Attempt to parse the date-time string
        } catch (DateTimeParseException e) {
            throw new HarryException("OOPS!!! Invalid deadline format. Please use 'yyyy-MM-dd HHmm'.");
        }
    }

    public Deadline(String description, String by, boolean isDone) throws HarryException {
        super(description, isDone);
        try {
            this.by = LocalDateTime.parse(by, INPUT_FORMAT);
        } catch (DateTimeParseException e) {
            throw new HarryException("OOPS!!! Invalid deadline format. Please use 'yyyy-MM-dd HHmm'.");
        }
    }

    @Override
    public String toString() {
        return "[D]" + "[" + getStatusIcon() + "]" + " " + description + " (by: " + by.format(OUTPUT_FORMAT) + ")";
    }

    @Override
    public String toSaveFormat() {
        return "D | " + (isDone ? "1" : "0") + " | " + description + " | " + by.format(INPUT_FORMAT);
    }

    public boolean isOnDate(LocalDate date) {
        return by.toLocalDate().equals(date);
    }
}


