import java.util.Scanner;

public class Harry {
    // Constant max number of tasks
    private static final int MAX_TASKS = 100;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Task[] tasks = new Task[MAX_TASKS]; // Task list to store user input
        int taskCount = 0;

        System.out.println("____________________________________________________________");
        System.out.println(" Hello! I'm Harry");
        System.out.println(" What can I do for you?");
        System.out.println("____________________________________________________________");

        while (true) {
            String input = scanner.nextLine();
            String[] inputParts = input.split(" ", 2);
            String command = inputParts[0];

            switch (command) {
                case "bye":
                    System.out.println("____________________________________________________________");
                    System.out.println(" Bye. Hope to see you again soon!");
                    System.out.println("____________________________________________________________");
                    scanner.close();
                    return;

                case "list":
                    displayTaskList(tasks, taskCount);
                    break;

                case "mark":
                    if (inputParts.length > 1) {
                        markTaskAsDone(inputParts[1], tasks, taskCount);
                    } else {
                        System.out.println(" Invalid command. Use 'mark [task number]'.");
                    }
                    break;

                case "unmark":
                    if (inputParts.length > 1) {
                        unmarkTask(inputParts[1], tasks, taskCount);
                    } else {
                        System.out.println(" Invalid command. Use 'unmark [task number]'.");
                    }
                    break;

                case "todo":
                    if (inputParts.length > 1) {
                        tasks[taskCount] = new Todo(inputParts[1]);
                        taskCount++;
                        printAddedTask(tasks[taskCount - 1], taskCount);
                    } else {
                        System.out.println(" Invalid command. Use 'todo [task description]'.");
                    }
                    break;

                case "deadline":
                    if (inputParts.length > 1 && inputParts[1].contains(" /by ")) {
                        String[] deadlineParts = inputParts[1].split(" /by ", 2);
                        tasks[taskCount] = new Deadline(deadlineParts[0], deadlineParts[1]);
                        taskCount++;
                        printAddedTask(tasks[taskCount - 1], taskCount);
                    } else {
                        System.out.println(" Invalid command. Use 'deadline [task] /by [time]'.");
                    }
                    break;

                case "event":
                    if (inputParts.length > 1 && inputParts[1].contains(" /from ") && inputParts[1].contains(" /to ")) {
                        String[] eventParts = inputParts[1].split(" /from | /to ");
                        tasks[taskCount] = new Event(eventParts[0], eventParts[1], eventParts[2]);
                        taskCount++;
                        printAddedTask(tasks[taskCount - 1], taskCount);
                    } else {
                        System.out.println(" Invalid command. Use 'event [task] /from [start] /to [end]'.");
                    }
                    break;

                default:
                    System.out.println(" Unknown command. Please try again.");
                    break;
            }
        }
    }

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

    private static void markTaskAsDone(String taskIndexStr, Task[] tasks, int taskCount) {
        try {
            int taskIndex = Integer.parseInt(taskIndexStr) - 1;
            if (taskIndex >= 0 && taskIndex < taskCount) {
                tasks[taskIndex].markAsDone();
                System.out.println("____________________________________________________________");
                System.out.println(" Nice! I've marked this task as done:");
                System.out.println(" " + tasks[taskIndex]);
                System.out.println("____________________________________________________________");
            } else {
                System.out.println(" Invalid task number.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Invalid command. Use 'mark [task number]'.");
        }
    }

    /**
     * Unmarks a task as not done.
     *
     * @param taskIndexStr The index of the task to be unmarked.
     * @param tasks The list of tasks.
     * @param taskCount The number of tasks in the list.
     */
    private static void unmarkTask(String taskIndexStr, Task[] tasks, int taskCount) {
        try {
            int taskIndex = Integer.parseInt(taskIndexStr) - 1;
            if (taskIndex >= 0 && taskIndex < taskCount) {
                tasks[taskIndex].markAsNotDone();
                System.out.println("____________________________________________________________");
                System.out.println(" OK, I've marked this task as not done yet:");
                System.out.println(" " + tasks[taskIndex]);
                System.out.println("____________________________________________________________");
            } else {
                System.out.println(" Invalid task number.");
            }
        } catch (NumberFormatException e) {
            System.out.println(" Invalid command. Use 'unmark [task number]'.");
        }
    }

    private static void printAddedTask(Task task, int taskCount) {
        System.out.println("____________________________________________________________");
        System.out.println(" Got it. I've added this task:");
        System.out.println("   " + task);
        System.out.println(" Now you have " + taskCount + " tasks in the list.");
        System.out.println("____________________________________________________________");
    }
}




