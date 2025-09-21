package BasicPrograms;

import java.util.Scanner;

public class SubtractAdjacentPairsToSingleDigit {
    public static void main(String[] args) {
        System.out.println("Welcome to the Adjacent Digit Subtraction Program:");
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a positive number:");
        String number = sc.nextLine();

        // ! Keep reducing the number until it's a single digit
        while (number.length() > 1) {
            number = subtractAdjacentPairs(number);
            System.out.println("Intermediate Result: " + number);
        }

        // ! Display the final single digit
        System.out.println("The single digit that results from successively subtracting adjacent digits is: " + number);
    }

    // Method to subtract adjacent pairs of digits
    public static String subtractAdjacentPairs(String number) {
        StringBuilder newNumber = new StringBuilder();

        for (int i = 0; i < number.length() - 1; i++) {
            int digit1 = Character.getNumericValue(number.charAt(i));
            int digit2 = Character.getNumericValue(number.charAt(i + 1));

            // Calculate the absolute difference
            int difference = Math.abs(digit1 - digit2);

            // Append the difference to the new number
            newNumber.append(difference);
        }

        return newNumber.toString();
    }
}
