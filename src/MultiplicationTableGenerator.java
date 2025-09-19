import java.util.Scanner;

public class MultiplicationTableGenerator {

    public void generateTable() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a positive integer: ");

            // Check if input is an integer
            if (scanner.hasNextInt()) {
                int num = scanner.nextInt();

                if (num > 0) {
                    // Print multiplication table
                    System.out.println("\nMultiplication Table for " + num + ":");
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(num + " x " + i + " = " + (num * i));
                    }
                    break; // exit loop after success
                } else {
                    System.out.println("❌ Please enter a positive integer greater than 0.\n");
                }
            } else {
                System.out.println("❌ Invalid input! Please enter an integer.\n");
                scanner.next(); // clear invalid input
            }
        }
    }
}