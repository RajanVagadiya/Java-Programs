package BasicPrograms;

import java.util.Scanner;

// public class ArshadNumberProgram {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the Number");
//         String n = sc.nextLine();
//         // Input convert into String Array
//         String[] nStr= n.split("");
//         // Create Integer Array
//         int[] nInt = new int[nStr.length];
//         // Parse String into Integer 
//         for(int i=0;i<nStr.length;i++){
//           nInt[i] = Integer.parseInt(nStr[i]);
//         }

//         Boolean isArshadNumber = ArshadNumberChecker(nInt, n);
//         System.out.println(isArshadNumber);
//     }
    
//     public static Boolean ArshadNumberChecker(int[] arr, String inStr){
//         int sum =0;
//         for(int i=0;i<arr.length;i++){
//          sum = sum + arr[i];
//         }
//         int inInt = Integer.parseInt(inStr);
//         if (inInt % sum == 0) {
//             System.out.println("Yes This is an Arshad Number");
//             return true;
//         }
//         else{
//             System.out.println("Sorry This is not Arshad Number");
//             return false;
//         }
//     }
// }


public class ArshadNumberProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        
        boolean isArshad = isArshadNumber(number);
        
        if (isArshad) {
            System.out.println(number + " is an Arshad Number");
        } else {
            System.out.println(number + " is not an Arshad Number");
        }
    }
    
    public static boolean isArshadNumber(int num) {
        int originalNum = num;
        int sumOfDigits = 0;
        // Calculate the sum of digits
        for(int i=num; i>0; i=i/10){
            int rem = num % 10; // Get last digit
            sumOfDigits = sumOfDigits+ rem; // Add to sum of digits
            num /= 10;          // Remove last digit
        }
        
        // Check if original number is divisible by sum of its digits
        return originalNum % sumOfDigits == 0;
    }
}
