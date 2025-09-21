package BasicPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class SortArrayUsingMethodProgram {
    public static void main(String[] args) {
        System.out.println("Enter the size of array");
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        int ip = sc.nextInt();
        int a[] = new int[ip];
        System.out.println("Enter the elements in Array :");
        for(int i=0;i<a.length;i++){
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }
}
