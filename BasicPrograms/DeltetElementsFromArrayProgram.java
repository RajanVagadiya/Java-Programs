package BasicPrograms;

import java.util.Scanner;

public class DeltetElementsFromArrayProgram {
    public static void main(String[] args) {
        int size,loc;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        size = sc.nextInt();
        int a[] = new int[size];

        System.out.println("Enter the elements in array :");
        for(int i=0;i<size;i++){
            a[i]= sc.nextInt();
        }
        System.out.println("Enter Array location :");
        loc = sc.nextInt();

        for(int i=loc;i<size-1;i++){
            a[i] = a[i+1];
        }
        size--;
        for(int i=0;i<size;i++){
            System.out.println(a[i]+ " ");
        }

    }
}
