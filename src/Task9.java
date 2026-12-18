
import java.util.Scanner;

public class Task9 {

    static int readInt(Scanner input) {
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Please enter a number: ");
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StringBuilder text = new StringBuilder("Hello");
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.println("6. Exit");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = readInt(input);

            if (choice == 1) {
                System.out.print("Enter text to append: ");
                String addition = input.nextLine();
                text.append(addition);
                System.out.println("Text appended.");

            } else if (choice == 2) {
                System.out.print("Enter position (0-" + text.length() + "): ");
                int position = readInt(input);
                if (position < 0 || position > text.length()) {
                    System.out.println("Invalid position.");
                } else {
                    System.out.print("Enter text to insert: ");
                    String addition = input.nextLine();
                    text.insert(position, addition);
                    System.out.println("Text inserted.");
                }

            } else if (choice == 3) {
                if (text.length() == 0) {
                    System.out.println("Text is empty.");
                } else {
                    System.out.print("Enter index (0-" + (text.length() - 1) + "): ");
                    int index = readInt(input);
                    if (index < 0 || index >= text.length()) {
                        System.out.println("Invalid index.");
                    } else {
                        text.deleteCharAt(index);
                        System.out.println("Character deleted.");
                    }
                }

            } else if (choice == 4) {
                text.reverse();
                System.out.println("Text reversed.");

            } else if (choice == 5) {
                System.out.println("Current text: " + text);

            } else if (choice == 6) {
                running = false;
                System.out.println("Goodbye!");

            } else {
                System.out.println("Invalid option. Choose 1-6.");
            }
        }

    }
}
