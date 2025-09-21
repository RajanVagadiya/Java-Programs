package BasicPrograms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class DifferenceBetweenTwoLists {
    public static void main(String[] args) {
        System.out.println("Welcome to the Program of finding the difference between two lists");
        Scanner sc = new Scanner(System.in);
        // ? using Colllection framework method
        // Initialize the lists
        // ArrayList<Integer> list1 = new ArrayList<>();
        // ArrayList<Integer> list2 = new ArrayList<>();
        // ArrayList<Integer> list3 = new ArrayList<>();

        // // Taking input for the first list
        // System.out.println("Enter the number of elements for the first list:");
        // int n1 = sc.nextInt();
        // System.out.println("Enter the elements of the first list:");
        // for (int i = 0; i < n1; i++) {
        // list1.add(sc.nextInt());
        // }
        // System.out.println("List 1 is: " + list1);

        // // Taking input for the second list
        // System.out.println("Enter the number of elements for the second list:");
        // int n2 = sc.nextInt();
        // System.out.println("Enter the elements of the second list:");
        // for (int i = 0; i < n2; i++) {
        // list2.add(sc.nextInt());
        // }
        // System.out.println("List 2 is: " + list2);

        // // Convert lists to sets to remove duplicates and handle the difference logic
        // Set<Integer> set1 = new HashSet<>(list1);
        // Set<Integer> set2 = new HashSet<>(list2);

        // // Find elements unique to each list
        // Set<Integer> uniqueToList1 = new HashSet<>(set1);
        // uniqueToList1.removeAll(set2); // Elements in set1 but not in set2

        // Set<Integer> uniqueToList2 = new HashSet<>(set2);
        // uniqueToList2.removeAll(set1); // Elements in set2 but not in set1

        // // Combine the unique elements into list3
        // list3.addAll(uniqueToList1);
        // list3.addAll(uniqueToList2);

        // // Display the result
        // System.out.println("Unique elements in list 1: " + uniqueToList1);
        // System.out.println("Unique elements in list 2: " + uniqueToList2);
        // System.out.println("List of unique elements: " + list3);

        // ? Using Array

        System.out.println("Welcome to the Program of finding the difference between two lists");
        // Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Size of 1st Array:");
        int size1 = sc.nextInt();
        int[] a1 = new int[size1];

        // Input elements for the first array
        for (int i = 0; i < a1.length; i++) {
            System.out.println("Enter element " + (i + 1) + ":");
            a1[i] = sc.nextInt();
        }

        System.out.println("Enter the Size of 2nd Array:");
        int size2 = sc.nextInt();
        int[] a2 = new int[size2];

        // Input elements for the second array
        for (int i = 0; i < a2.length; i++) {
            System.out.println("Enter element " + (i + 1) + ":");
            a2[i] = sc.nextInt();
        }

        // Create a third array with maximum possible size
        int maxSize = size1 + size2;
        int[] a3 = new int[maxSize];
        int index = 0;

        // Find elements in a1 that are not in a2
        for (int i = 0; i < a1.length; i++) {
            boolean isEqual = isElementEqual(a1[i], a2);
            if (isEqual == false) {
                System.out.println("Unique element in 1st Array: " + a1[i]);
                a3[index] = a1[i];
                index++;
            }
        }

        // Find elements in a2 that are not in a1
        for (int i = 0; i < a2.length; i++) {
            boolean isEqual = isElementEqual(a2[i], a1);
            if (isEqual == false) {
                System.out.println("Unique element in 2nd Array: " + a2[i]);
                a3[index] = a2[i];
                index++;
            }
        }

        // Print the combined unique elements in a3
        System.out.println("Unique elements of both arrays:");
        for (int i = 0; i < index; i++) {
            // System.out.println("Before Sorting Array :");
            System.out.print(a3[i] + " ");

        }

        int[] uniqueElementsArr = Arrays.copyOf(a3, index);
        int[] a = sortElements(uniqueElementsArr);
        System.out.println("Unique elements of both arrays, sorted:");
        for (int i : a) {
            System.out.print(i + " ");
        }

    }

    // Function to check if an element is in the array
    public static boolean isElementEqual(int element, int[] arr) {
        for (int i : arr) {
            if (i == element) {
                return true;
            }
        }
        return false;
    }

    public static int[] sortElements(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
}
