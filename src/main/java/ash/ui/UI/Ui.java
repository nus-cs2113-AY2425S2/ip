package ash.ui.UI;

import ash.ui.Storage.TaskList;
import ash.ui.Task.Task;

import static ash.ui.Ash.ui;

/**
 * Handles UI-related messages, including greetings, exit messages,
 * and formatted text with borders.
 */
public class Ui {
    private static final String BORDER = "     ____________________________________________________________\n";
    private static final String INDENT = "     ";
    private static final String GREETING = INDENT + "Hello! I'm Ash\n" + INDENT + "What can I do for you?\n";
    private static final String EXIT = INDENT + "Bye, hope to see you again soon!\n";

    /**
     * Returns the formatted greeting message with borders.
     *
     * @return the greeting message
     */
    public String getGreeting() {
        return BORDER + GREETING + BORDER;
    }

    /**
     * Returns the formatted exit message with borders.
     *
     * @return the exit message
     */
    public String getExit() {
        return BORDER + EXIT + BORDER;
    }

    /**
     * Gets the indentation string.
     *
     * @return the indentation string
     */
    public String getIndent(){
        return INDENT;
    }

    /**
     * Gets the border string.
     *
     * @return the border string
     */
    public String getBorder(){
        return BORDER;
    }

    /**
     * Prints a confirmation message after adding a task.
     * @param task The newly added task.
     */
    public void printTaskAdded(Task task, TaskList taskList) {
        System.out.println(ui.getBorder() + ui.getIndent() + "Got it, I have added this task:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getIndent() + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(ui.getBorder());
    }

    public void printTaskMarked(Task task) {
        System.out.println(ui.getBorder() + ui.getIndent() + "Nice! I've marked this task as done:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getBorder());
    }

    public void printTaskUnmarked(Task task) {
        System.out.println(ui.getBorder() + ui.getIndent() + "Nice! I've unmarked this task as not done:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getBorder());
    }

    public void printTaskDeleted(Task task, TaskList taskList) {
        System.out.println(ui.getBorder() + ui.getIndent() + "Got it, I have deleted this task:");
        System.out.print(ui.getIndent());
        task.printTask();
        System.out.println(ui.getIndent() + "Now you have " + taskList.size() + " tasks in the list.");
        System.out.println(ui.getBorder());
    }
}
