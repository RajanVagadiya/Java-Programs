package BasicPrograms;

import java.util.ArrayList;
import java.util.Scanner;

public class NumberFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> counted = new ArrayList<>(); // Stores already counted elements

        System.out.println("Enter the elements into the arraylist:");
        for (int i = 0; i < 8; i++) { // Fixed the input to 8 elements
            list.add(sc.nextInt());
        }

        // Check for redundant elements
        for (int i = 0; i < list.size(); i++) {
            int element = list.get(i);
            if (counted.contains(element)) {
                continue; // Skip already counted elements
            }

            int count = 0;
            for (int j = 0; j < list.size(); j++) {
                if (element == list.get(j)) {
                    count++;
                }
            }

            // Print the frequency of the current element
            System.out.println(element + " occurred " + count + " times");

            // Add the element to the counted list
            counted.add(element);
        }
    }
}
