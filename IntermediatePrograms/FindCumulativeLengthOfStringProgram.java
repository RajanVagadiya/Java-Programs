import java.util.Scanner;

public class FindCumulativeLengthOfStringProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of Array : ");
        int size = sc.nextInt(); //Define Size of array
        String numbers[] = new String[size];

        int totalLength = 0;

        for(int i=0; i<numbers.length;i++){
            numbers[i] = sc.next();
            totalLength = totalLength + numbers[i].length();
        }
        System.out.println(totalLength);
    }
}
