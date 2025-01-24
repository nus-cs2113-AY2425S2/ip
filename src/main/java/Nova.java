import java.util.Scanner;

public class Nova {
    public static void main(String[] args) {
        // Greeting message
        System.out.println("____________________________________________________________");
        System.out.println(" Hello! I'm Nova");
        System.out.println(" What can I do for you?");
        System.out.println("____________________________________________________________");

        Scanner scanner = new Scanner(System.in);

        String input;
        while (!(input = scanner.nextLine()).equals("bye")) {
            System.out.println(input);
        }

        scanner.close();
        System.out.println("____________________________________________________________");
        System.out.println(" Bye. Hope to see you again soon!");
        System.out.println("____________________________________________________________");

    }
}
