import java.util.Scanner;

public class FindNumberFromArrayProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of Array : ");
        int size = sc.nextInt(); //Define Size of array
        int numbers[] = new int[size]; //Allocate 0 to the define size

        //Take User input
        for(int i=0;i<numbers.length;i++){
            System.out.println( "Enter the "+ i + "th Item");
            numbers[i] = sc.nextInt();
        }
        for(int i=0;i<numbers.length;i++){
            System.out.println(numbers[i]);
        }
        //User find thier Entered item in above mentioned array
        System.out.println("Enter the item which user want to find in array :");
        int item = sc.nextInt();
        for(int i=0;i<numbers.length;i++){
            if (numbers[i]==item) {
                System.out.println("Item " + item + "found at Index " + i + " Index");
                
            }
            // else{
            //     System.out.println("Item Doesn't found");
            // }
        }

        


    }
}
