import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * A simple console calculator that performs basic arithmetic operations.
 * File must be named SimpleCalculator.java because the class is public.
 */
public class SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Simple Calculator === - SimpleCalculator.java:14");

        while (running) {
            // Display menu
            System.out.println("\nSelect an operation: - SimpleCalculator.java:18");
            System.out.println("1. Addition (+) - SimpleCalculator.java:19");
            System.out.println("2. Subtraction () - SimpleCalculator.java:20");
            System.out.println("3. Multiplication (*) - SimpleCalculator.java:21");
            System.out.println("4. Division (/) - SimpleCalculator.java:22");
            System.out.println("5. Exit - SimpleCalculator.java:23");
            System.out.print("Enter your choice (15): - SimpleCalculator.java:24");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5. - SimpleCalculator.java:30");
                scanner.next(); // clear invalid input
                continue;
            }

            if (choice == 5) {
                System.out.println("Exiting calculator. Goodbye! - SimpleCalculator.java:36");
                running = false;
                break;
            }

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice. Please select a valid option. - SimpleCalculator.java:42");
                continue;
            }

            // Get two numbers from the user
            double num1, num2;
            try {
                System.out.print("Enter first number: - SimpleCalculator.java:49");
                num1 = scanner.nextDouble();
                System.out.print("Enter second number: - SimpleCalculator.java:51");
                num2 = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid number. Please enter numeric values. - SimpleCalculator.java:54");
                scanner.next(); // clear invalid input
                continue;
            }

            // Perform the chosen operation
            switch (choice) {
                case 1:
                    System.out.printf("Result: %.2f + %.2f = %.2f%n", num1, num2, num1 + num2);
                    break;
                case 2:
                    System.out.printf("Result: %.2f - %.2f = %.2f%n", num1, num2, num1 - num2);
                    break;
                case 3:
                    System.out.printf("Result: %.2f * %.2f = %.2f%n", num1, num2, num1 * num2);
                    break;
                case 4:
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed. - SimpleCalculator.java:72");
                    } else {
                        System.out.printf("Result: %.2f / %.2f = %.2f%n", num1, num2, num1 / num2);
                    }
                    break;
                default:
                    System.out.println("Unexpected error. - SimpleCalculator.java:78");
            }
        }

        scanner.close();
    }
}