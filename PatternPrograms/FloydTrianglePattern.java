import java.util.Scanner;

public class FloydTrianglePattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of row to print number :");
        int n = sc.nextInt();
        int number=1;

        //Outer loop
        for(int i=1;i<=n;i++){
            //Inner loop
            for(int j=1;j<=i;j++){
                System.out.print(number+" ");
                number++;
            }
            System.out.println();
        }
    }
}
