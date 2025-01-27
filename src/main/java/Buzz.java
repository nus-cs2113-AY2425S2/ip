import java.util.Scanner;

public class Buzz {
    // Declare Scanner as a class-level variable
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        greet();
        echo();
    }

    //echo method
    public static void echo() {
        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("bye")) {
                printLine();
                bye();
                printLine();
                break;
            }
            printLine();
            System.out.println("Buzz: " + input);
            printLine();
        }
    }

    public static void greet() {
        System.out.println("Buzz: Hey there! I'm Buzz... not Buzz Lightyear, okay? I'm the REAL Buzz from Brawl Stars! \uD83D\uDC1D");
        System.out.println("Buzz: I'm here to chat, drop some knowledge, and maybe flex my brawler skills. (Type 'bye' to exit)");
        System.out.println();
    }

    public static void printLine() {
        System.out.println("-------------------------------------");
    }

    public static void bye() {
        System.out.println("Buzz: Haha, you must be annoyed, huh? byebye!");
    }
}
