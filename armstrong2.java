import java.util.Scanner;
/**
* This program checks whether a user-entered number is an armstrong number.
* An armstrong number is a number that is equal to the sum of its own digits
* raised to the power of the number of digits.
*Example: 153 = 1^3 + 5^3 + 3^3 = 1 + 125 + 27 =153
*/
public class armstrong2 {
    public static void main(String[] args) {
       // Create a Scanner object to read user input from the keyboard standard input stream
       Scanner sc= new Scanner(System.in);
       int num = 0;
       // ---INPUT VALIDATION LOOP---
       // This lloop guaranteesthe program won't crash if bad data is typed
       while (true) {
           System.out.print("Enter a positive whole number: ");
           //Step A:verify if the user typed an actual integer numbers
           if (sc.hasNextInt()) {
               num = sc.nextInt();
               //Step B:Verify if the number is positive (greater than 0)
               if (num > 0) {
                   break; //Input is valid! Break out of the loop safely.
               } else {
                   System.out.println("Validation Error: Please enter a number greater than 0.");
               }
           } else {
               // Step C: Handle bad inputs like strings,letters,or symbols
               System.out.println("Validation Error: That is not a valid whole number.");
               sc.next(); // Clear out the broken input from the scanner memory buffer
           }
       }
       // ---VARIABLES FOR ARMSTRONG LOGIC---
        int originalNum = num; //Store original value to run comparison calculations against
        int result=0;          // Holds the running total calculations sum
        // Calculate the total count of digits in the entered integer
        int digits = String.valueOf(num).length();
        // ---CORE MATHEMATICAL CALCULATIONS---
        //Separate digits one by one, raise to power, and add to sum total
        while (originalNum != 0) {
            // Modulo operator isolates the very last digit
            int remainder = originalNum % 10;
            // Accumulate power values into the final result tracking variable
            result += Math.pow(remainder,digits);
            // Integer division strips away the evaluated last digit
            originalNum /= 10;
       }
       //---FINAL EVALUATION & DISPLAY---
       // Determine matching equality status to confirm numeric type properties
       if(result == num) {
          System.out.println(num + " is an armstrong number.");
       } else {
          System.out.println(num + " is not an armstrong number.");
       }
       sc.close();
    }
}
