package buzz.utils;

import buzz.features.Task;

/**
 * The Ui class manages all user interactions by printing messages,
 * prompting for input, and displaying task-related information.
 */
public class Ui {

    public void greet() {
        System.out.println("Buzz: Hey there! I'm Buzz... not Buzz Lightyear, okay? I'm the REAL Buzz from Brawl Stars! 🐝");
        System.out.println("Buzz: I'm here to chat, drop some knowledge, and maybe flex my brawler skills.");
        System.out.println();
    }

    public void promptUser() {
        System.out.print("You: ");
    }

    /**
     * Displays an error message to the user with formatting.
     *
     * @param message the error message to display
     */
    public void showError(String message) {
        printLine();
        System.out.println("Buzz: " + message);
        printLine();
    }

    /**
     * Displays a message to the user with consistent formatting.
     *
     * @param message the message to display
     */
    public void showMessage(String message) {
        System.out.println("Buzz: " + message);
        printLine();
    }

    public void listTasks(Task[] tasks, int taskCount) {
        printLine();
        if (taskCount == 0) {
            System.out.println("Buzz: You have no tasks in your list.");
        } else {
            System.out.println("Buzz: Here are the tasks in your list:");
            for (int i = 0; i < taskCount; i++) {
                System.out.println((i + 1) + ". " + tasks[i]);
            }
        }
        printLine();
    }

    public void taskAdded(Task task, int taskCount) {
        printLine();
        System.out.println("Buzz: Added: " + task);
        System.out.println("      Now you have " + taskCount + " tasks in the list.");
        System.out.println("      ✅ Task saved successfully to storage!");
        printLine();
    }

    public void taskMarkedDone(Task task) {
        printLine();
        System.out.println("Buzz: I've marked this task as done, 1 less task to playing Brawl Stars!");
        System.out.println(task);
        printLine();
    }

    public void taskMarkedUndone(Task task) {
        printLine();
        System.out.println("Buzz: OK, I've unmarked this task, ugh I guess u better do it now.");
        System.out.println(task);
        printLine();
    }

    public void taskDeleted(Task task, int taskCount) {
        printLine();
        System.out.println("Buzz: Noted. I've removed this task:");
        System.out.println("      " + task);
        System.out.println("      Now you have " + taskCount + " tasks in the list.");
        printLine();
    }

    /**
     * Prompts the user for confirmation before resetting all tasks.
     * The user must type 'BUZZ' to proceed with deletion.
     */
    public void confirmReset() {
        printLine();
        System.out.println("⚠️ WARNING: This will delete ALL your tasks permanently!");
        System.out.print("Type 'BUZZ' to proceed, or anything else to cancel: ");
    }

    public void goodbye() {
        printLine();
        System.out.println("Buzz: Alright back to Brawl Stars :] byebye!");
        printLine();
    }

    public void printLine() {
        System.out.println("-------------------------------------");
    }
}


