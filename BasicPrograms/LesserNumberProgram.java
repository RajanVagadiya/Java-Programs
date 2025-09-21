package BasicPrograms;

import java.util.Scanner;

public class LesserNumberProgram {
    public static void main(String[] args) {
        System.out.println("Welcome to finding the lesser number program :");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of Array : ");
        int size = sc.nextInt();
        int[] ar = new int[size];
        int count = 0;

        // ! Input the Array
        for (int i = 0; i < ar.length; i++) {
            System.out.println("Enter the " + (i + 1) + " element ");
            ar[i] = sc.nextInt();
        }

        // ! check the number is lesser than to its right element or not
        for (int i = 0; i < ar.length - 1; i++) {
            if (ar[i] < ar[i + 1]) {
                count++;
            }
        }
        System.out.println("elements which are lesser than to its right element:" + count);
    }
}
