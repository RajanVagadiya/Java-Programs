package BasicPrograms;

import java.util.Scanner;

public class FindMaxElelementInArrayProgram {
    public static void main(String[] args) {
        int max;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int ip = sc.nextInt();
        int a[] = new int[ip];
        System.out.println("Enter the elements :");
        for(int i=0;i<a.length;i++){
            a[i] = sc.nextInt();
        }
        max = a[0];
        for(int i=0;i<a.length;i++){
            if (a[i]>max) {
                max = a[i];
            }
        }
        System.out.println("Maximum element of array is :" + max);
    }
}
