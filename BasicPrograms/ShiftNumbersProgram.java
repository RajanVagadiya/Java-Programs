package BasicPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class ShiftNumbersProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ! Get the size of the array
        System.out.println("Enter the size of array:");
        int size = sc.nextInt();
        int[] arr = new int[size];

        // ! Input the array
        for (int i = 0; i < size; i++) {
            System.out.println("Enter the " + (i + 1) + " element:");
            arr[i] = sc.nextInt();
        }

        // ! Get the shift number
        System.out.println("Enter the shift number:");
        int shiftNum = sc.nextInt();

        // ! Create an array to hold the shifted elements
        int[] shiftedArr = new int[size];

        // ! Shift the elements
        for (int i = 0; i < size; i++) {
            int newIndex = (i + size - shiftNum) % size;
            shiftedArr[newIndex] = arr[i];
        }
        // ! Print the shifted array
        System.out.println("Shifted array: " + Arrays.toString(shiftedArr));
    }
}
