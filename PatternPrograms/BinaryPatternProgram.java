public class BinaryPatternProgram {
    public static void main(String[] args) {
        // int n = 5; // Number of rows for the pattern

        // // Loop for each row
        // for (int i = 1; i <= n; i++) {
        //     // Loop for printing spaces
        //     for (int j = n; j > i; j--) {
        //         System.out.print(" ");
        //     }
        //     // Loop for printing binary digits
        //     for (int k = 1; k <= (2 * i - 1); k++) {
        //         if (k % 2 == 0) {
        //             System.out.print("0");
        //         } else {
        //             System.out.print("1");
        //         }
        //     }
        //     // Move to the next line after each row
        //     System.out.println();
        // }

        String ptr = "10101";

        // Loop for the lower half of the pattern
        for(int i= ptr.length()-1; i>=0;i--){
            String newStr = ptr.substring(0, i);
            System.out.println(newStr);
            // int numar = Integer.parseInt(newStr, i + 1);
            // System.out.println(numar);
            // Convert the string to a character array
            char[] arr = newStr.toCharArray();
            // Loop through the character array to print each character
            for (char c : arr) {
                // Print the character
                int num = Integer.parseInt(String.valueOf(c));
                System.out.print(num);
            }
            System.out.println();
        }
    }
}
