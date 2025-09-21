package BasicPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class PalindromNumbersProgram {
    public static void main(String[] args) {
        System.out.println("Enter the number :");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] numStr = str.split("");
        System.out.println(Arrays.toString(numStr));

        int[] numbers = new int[numStr.length];

        for(int i=0;i<numStr.length;i++){
            numbers[i] = Integer.parseInt(numStr[i]);
        }

        Boolean isPlindrom = palendromChecker(numbers);
        System.out.println(isPlindrom);
        
    }

    public static Boolean palendromChecker(int[] arr){

        for(int i=0;i<arr.length;i++){
            if (arr[i] == arr[arr.length-i-1]) {
                System.out.println("Yes Number is Plendrom");
                return true;
            }
            else{
                System.out.println("Number is not Palendrom");
                break;
            }
        }
        return false;

    }
}
