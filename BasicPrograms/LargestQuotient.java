package BasicPrograms;

import java.util.Scanner;

public class LargestQuotient {
    public static void main(String[] args) {
        System.out.println("Welcome to Program of finding largest Quotient ");
        Scanner sc = new Scanner(System.in);
        int largestQuotient = 0;
        int j;
        System.out.println("Enter the Size of Array :");
        int size = sc.nextInt();
        int numbers[] = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter the " + i + " element ");
            numbers[i] = sc.nextInt();
        }

        for (int i = 0; i < numbers.length; i++) {

            for (j = 0; j < numbers.length; j++) {
                if (numbers[i] > numbers[j]) {
                    int divnumber = (numbers[i]) / (numbers[j]);
                    if (divnumber > largestQuotient) {
                        largestQuotient = divnumber;
                    }
                }
            }

        }

        System.out.println("Largest Quotient of Input is :" + largestQuotient);
    }
}
