package BasicPrograms;

import java.util.Scanner;

public class InsertElementInArrayProgram {
    public static void main(String[] args) {
        int loc,item;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size = sc.nextInt();
        int a[] = new int[size + 1];
        System.out.println("Enter the Elements :");
        for(int i=0;i<size;i++){
            a[i] = sc.nextInt();
        }
        //Specify the location to insert element
        System.out.println("Enter the array location :");
        loc = sc.nextInt();
        System.out.println("Enter the item :");
        item = sc.nextInt();

        for(int i=size;i>loc;i--){
            a[i]=a[i-1];
        }
        a[loc]=item;
        size++;
        for(int i=0;i<size;i++){
            System.out.print(a[i] + " ");
        }
    }
}
