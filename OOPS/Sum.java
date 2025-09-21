package OOPS;

import java.io.*;

public class Sum {

    // ! This method calculates the total sum of integers input by the user.
    static int CalculateTotal(int n1) {
        int total = 0;
        int[] marks = new int[n1]; // ! Array size is determined by the input number 'n1'

        try { // ! Second way to take input from console
            
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); // ! Buffer to read input
            for (int i = 0; i < n1; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                marks[i] = Integer.parseInt(br.readLine()); // ! Reading and parsing integer input
                total += marks[i]; // ! Adding the input to the total sum
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid integer.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array out of range");
        } catch (IOException e) {
            System.out.println("Input error occurred.");
        }

        return total; // ! Returning the calculated sum
    }

    public static void main(String args[]) throws IOException {
        int Max;
        System.out.println("Enter the numbers:");

        // ! Calling the method to calculate the sum of numbers
        Max = CalculateTotal(3);

        // ! Displaying the calculated sum
        System.out.println("Sum of the numbers is: " + Max);
    }
}
