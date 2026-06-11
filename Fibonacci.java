import java.util.Scanner;
public class Fibonacci {
    // Method to generate and print Fibonacci series
    public static void printFibonacci(int n) {
        int first = 0;
        int second = 1;
        System.out.println("Fibonacci Series:");
        // Loop to print Fibonacci numbers
        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            // Calculate next Fibonacci number
            int next = first + second;
            first = second;
            second = next;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Ask user to enter the number of terms
        System.out.print("Enter number of terms: ");
        // Input validation: Check if input is an integer
        if (sc.hasNextInt()) {
            int terms = sc.nextInt();
            // Input validation: Number of terms must be positive
            if (terms <= 0) {
                System.out.println("Please enter a positive number greater than 0.");
            } else {
                // Call method to print Fibonacci series
                printFibonacci(terms);
            }

        } else {

            // Display error message for invalid input
            System.out.println("Invalid input! Please enter integers only.");
        }

        // Close Scanner object
        sc.close();
    }
}