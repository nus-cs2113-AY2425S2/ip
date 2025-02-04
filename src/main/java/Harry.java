import java.util.Scanner;

public class Harry {

    // constant for maximum number of tasks
    private static final int MAX_TASKS = 100;

    // task class representing a task with description and done status
    static class Task {
        private String description;
        private boolean isDone;

        // constructor to initialize task with description and default done status
        public Task(String description) {
            this.description = description;
            this.isDone = false;
        }

        // get status of the task (done or not)
        public String getStatusIcon() {
            return (isDone ? "X" : " "); // Return X if done, otherwise return space
        }

        // mark task as done
        public void markAsDone() {
            this.isDone = true;
        }

        // mark task as not done
        public void markAsNotDone() {
            this.isDone = false;
        }

        // override toString method to display task with status
        @Override
        public String toString() {
            return "[" + getStatusIcon() + "] " + description;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // task list to store user input
        Task[] tasks = new Task[MAX_TASKS];
        int taskCount = 0;

        System.out.println("____________________________________________________________");
        System.out.println(" Hello! I'm Harry");
        System.out.println(" What can I do for you?");
        System.out.println("____________________________________________________________");

        String input;
        while (true) {
            input = scanner.nextLine();

            // exit if user types bye
            if (input.equals("bye")) {
                System.out.println("____________________________________________________________");
                System.out.println(" Bye. Hope to see you again soon!");
                System.out.println("____________________________________________________________");
                break;
            }

            // display the stored tasks if user types list
            if (input.equals("list")) {
                displayTaskList(tasks, taskCount);
            }
            // mark a task as done
            else if (input.startsWith("mark ")) {
                markTaskAsDone(input, tasks, taskCount);
            }
            // unmark a task
            else if (input.startsWith("unmark ")) {
                unmarkTask(input, tasks, taskCount);
            }
            // add a new task
            else {
                addNewTask(input, tasks, taskCount);
                taskCount++;
            }
        }

        scanner.close();
    }

    // display the list of tasks
    private static void displayTaskList(Task[] tasks, int taskCount) {
        System.out.println("____________________________________________________________");
        System.out.println(" Here are the tasks in your list:");
        if (taskCount == 0) {
            System.out.println(" No tasks added yet.");
        } else {
            for (int i = 0; i < taskCount; i++) {
                System.out.println((i + 1) + "." + tasks[i]);
            }
        }
        System.out.println("____________________________________________________________");
    }

    // mark task as done
    private static void markTaskAsDone(String input, Task[] tasks, int taskCount) {
        try {
            int taskIndex = Integer.parseInt(input.substring(5)) - 1;
            if (taskIndex >= 0 && taskIndex < taskCount) {
                tasks[taskIndex].markAsDone();
                System.out.println("____________________________________________________________");
                System.out.println(" Nice! I've marked this task as done:");
                System.out.println(" " + tasks[taskIndex]);
                System.out.println("____________________________________________________________");
            } else {
                System.out.println(" Invalid task number.");
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
            System.out.println(" Invalid command. Use 'mark [task number]'.");
        }
    }

    // unmark task as done
    private static void unmarkTask(String input, Task[] tasks, int taskCount) {
        try {
            int taskIndex = Integer.parseInt(input.substring(7)) - 1;
            if (taskIndex >= 0 && taskIndex < taskCount) {
                tasks[taskIndex].markAsNotDone();
                System.out.println("____________________________________________________________");
                System.out.println(" OK, I've marked this task as not done yet:");
                System.out.println(" " + tasks[taskIndex]);
                System.out.println("____________________________________________________________");
            } else {
                System.out.println(" Invalid task number.");
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
            System.out.println(" Invalid command. Use 'unmark [task number]'.");
        }
    }

    // add a new task to the list
    private static void addNewTask(String input, Task[] tasks, int taskCount) {
        tasks[taskCount] = new Task(input);
        System.out.println("____________________________________________________________");
        System.out.println(" added: " + input);
        System.out.println("____________________________________________________________");
    }
}
