package BasicPrograms;

import java.util.ArrayList;
import java.util.Scanner;

public class FindMissingAndRepeatedNumbersProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter the Size of Array: ");
            int input = sc.nextInt();
            if (input <= 0) {
                System.out.println("Invalid size! Array size must be greater than zero.");
                return;
            }

            int[] arr = new int[input];

            // Read input values
            for (int i = 0; i < arr.length; i++) {
                System.out.println("Enter the Number (between 1 and " + input + "): ");
                arr[i] = sc.nextInt();
                if (arr[i] < 1 || arr[i] > input) {
                    System.out.println("Oops!! You entered an invalid number. Please restart.");
                    return;
                }
            }

            int[] count = new int[input + 1]; // +1 to handle numbers 1 to input
            ArrayList<Integer> missingList = new ArrayList<>();
            ArrayList<Integer> repeatedList = new ArrayList<>();

            // Populate count array
            for (int num : arr) {
                count[num]++;
            }

            // Find missing and repeated numbers
            for (int i = 1; i <= input; i++) {
                if (count[i] == 0) {
                    missingList.add(i);
                } else if (count[i] > 1) {
                    repeatedList.add(i);
                }
            }

            // Display results
            System.out.println("Missing numbers: " + missingList);
            System.out.println("Repeated numbers: " + repeatedList);
        } finally {
            // Ensure Scanner is closed
            sc.close();
        }
    }
}
