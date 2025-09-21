package BasicPrograms;

import java.util.Scanner;

public class CopyArrayElementsProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int b[] = new int [5];
        System.out.println("Enter value in first array :");
        for(int i=0;i<a.length;i++){
            a[i] = sc.nextInt();
        }
        System.out.println("First array element :");

        for(int i=0;i<a.length;i++){
            System.out.println(a[i]+" ");
        }

        System.out.println("Second array element :");
        for(int i=0;i<a.length;i++){
            b[i] = a[i];
        }
    }
}
