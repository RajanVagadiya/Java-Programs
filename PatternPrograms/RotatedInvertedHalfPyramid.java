import java.util.Scanner;

public class RotatedInvertedHalfPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to print pattern");
        int n = sc.nextInt();

        //Outer loop
        for(int i=1;i<=n;i++){
            //Inner loop --> space print
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //Inner ioop --> star print
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
