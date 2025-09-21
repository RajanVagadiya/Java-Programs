import java.util.Scanner;

public class MinMaxNumberOfAraryProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int size = sc.nextInt();//Define size of array
        int numbers[] = new int[size];

        //Input
        for(int i=0;i<numbers.length;i++){
            numbers[i] = sc.nextInt();

            
        }

        int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;

            for(int i=0;i<numbers.length;i++){
                if (numbers[i]<min) {
                    min = numbers[i];
                }
                if (numbers[i]>max) {
                    max = numbers[i];
                    
                }
            }
        
            System.out.println("Lagest Number is : " + max);
            System.out.println("Smallest Number is : " + min);

    }
}
