import java.util.Scanner;

public class PhoneNumberConverter {

    // Method to convert alphanumeric phone number to numeric
    public static String convertToDigits(String phoneNumber) {
        // Map of characters to their corresponding digits
        String[] mapping = {
                "0", "1", "2ABC", "3DEF", "4GHI", "5JKL", "6MNO", "7PQRS", "8TUV", "9WXYZ"
        };

        // StringBuilder to hold the converted phone number
        StringBuilder numericPhoneNumber = new StringBuilder();

        // Iterate over each character in the phone number
        for (char c : phoneNumber.toUpperCase().toCharArray()) {
            boolean found = false;

            // Check if character is a digit or hyphen, add it directly
            if (Character.isDigit(c) || c == '-') {
                numericPhoneNumber.append(c);
                found = true;
            } else {
                // Convert letters to their corresponding digit
                for (int i = 0; i < mapping.length; i++) {
                    if (mapping[i].contains(String.valueOf(c))) {
                        numericPhoneNumber.append(i);
                        found = true;
                        break;
                    }
                }
            }

            // If character is not found in the mapping, throw an exception
            if (!found) {
                throw new IllegalArgumentException("Invalid character in phone number: " + c);
            }
        }

        // Return the numeric phone number
        return numericPhoneNumber.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for the alphanumeric phone number
        System.out.print("Enter an alphanumeric phone number: ");
        String input = scanner.nextLine();

        // Convert and display the numeric phone number
        try {
            String result = convertToDigits(input);
            System.out.println("Numeric phone number: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
