import java.util.Scanner;

public class NumberPatternProgram {
    public static void main(String[] args) {
        System.out.println("Enter the number of row for printing number :");
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int count=1;
        for(int i=1;i<=row;i++){
            for(int j=1;j<=i;j++){
                System.out.print(count+" ");
                count= count+2;
            }
            System.out.println();
        }
    }
}
