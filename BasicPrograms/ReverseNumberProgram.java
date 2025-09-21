package BasicPrograms;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class ReverseNumberProgram {
    public static void main(String[] args) {
        System.out.println("Enter the Number");
        @SuppressWarnings("resource")
       Scanner sc = new Scanner(System.in);
       int reverseNumber = 0;
       int number = sc.nextInt();
       int c = number;
        while (number > 0) {
            int digit = number % 10;
            reverseNumber = (reverseNumber * 10) + digit;
            number = number/10;
        }
        System.out.println("Reverse Number is :" + reverseNumber);
        if (c == reverseNumber) {
            System.out.println("Boom !! this Number Palindrom ");
        }
        else{
            System.out.println("Sorry!! this number is not Palindrom");
        }

        //By using Array
        // int temp;
        // int arr[] = {1,2,3,4,5,6};
        // int n = arr.length;
        // for(int i=0;i<=n/2-1;i++){
        //     temp = arr[i];
        //     arr[i] = arr[n-i-1];
        //     arr[n-i-1] = temp;
        // }
        // System.out.println("Reverse array is " + Arrays.toString(arr));
    }
}
