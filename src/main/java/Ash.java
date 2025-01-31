import java.util.Scanner;

public class Ash {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String greeting = "     Hello! I'm Ash\n     What can I do for you\n";
        String exit = "     Bye, Hope to see you again soon!\n";
        String border = "     ____________________________________________________________\n";
        String indent = "     ";
        System.out.println(border + greeting + border);
        String input = sc.nextLine();

        while (true){
            if(input.equals("Bye")){
                System.out.println(border + exit + border);
                break;
            } else{
                System.out.println(border + indent + input + "\n" + border);
                input = sc.nextLine();
            }
        }
    }
}
