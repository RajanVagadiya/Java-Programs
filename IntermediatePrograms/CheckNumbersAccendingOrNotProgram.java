import java.util.Scanner;

public class CheckNumbersAccendingOrNotProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int size = sc.nextInt();//Define size of array
        int numbers[] = new int[size];

        //Input
         for(int i=0;i<numbers.length;i++){
               numbers[i] = sc.nextInt();       
        }
        boolean isAssending = true;

        for(int i=0;i<numbers.length-1;i++){
            if (numbers[i]>numbers[i+1]) {
                isAssending = false;
            }
        }

        if (isAssending) {
            System.out.println("The Array is sorted in assending Order :");
        }
        else{
            System.out.println("The Array is not sorted in assending Order :");
        }
    }
}
