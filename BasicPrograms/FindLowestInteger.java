package BasicPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class FindLowestInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of Array");
        int size = sc.nextInt();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.println("Enter the " + (i + 1) + " element ");
            arr[i] = sc.nextInt();
        }

        int lowestInt = findLowestInt(arr);
        System.out.println("Lowest Integer : " + lowestInt);

    }

    public static int findLowestInt(int a[]) {
        Arrays.sort(a);
        int lowestInt = 1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == lowestInt) {
                lowestInt++;
            }
        }
        return lowestInt;

    }
}
