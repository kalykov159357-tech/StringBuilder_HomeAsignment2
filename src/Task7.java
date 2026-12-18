
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String sent = input.nextLine();

        StringBuilder text = new StringBuilder(sent);

        for (int i = text.length() - 1; i >= 0; i--) {
            if (text.charAt(i) == ' ') {
                text.deleteCharAt(i);
            }
        }

        System.out.println("Result: " + text);

    }
}
