import java.util.Locale;
import java.util.Scanner;

public class Task10 {

    static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Invalid value. Enter a number from " + min + " to " + max + ".");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int count = 3;
        String[] names = new String[count];
        int[] ages = new int[count];
        int[] grades = new int[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Student " + (i + 1) + " name: ");
            names[i] = input.nextLine();
            ages[i] = readIntInRange(input, "Student " + (i + 1) + " age: ", 1, 120);
            grades[i] = readIntInRange(input, "Student " + (i + 1) + " grade (0-100): ", 0, 100);
        }

        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====\n");

        int sum = 0;

        for (int i = 0; i < count; i++) {
            report.append(i + 1);
            report.append(". ");
            report.append(names[i]);
            report.append(" | Age: ");
            report.append(ages[i]);
            report.append(" | Grade: ");
            report.append(grades[i]);
            report.append("\n");

            sum += grades[i];
        }

        double average = (double) sum / count;
        report.append("Average grade: ");
        report.append(String.format(Locale.US, "%.2f", average));

        String finalReport = report.toString();
        System.out.println();
        System.out.println(finalReport);

    }
}
