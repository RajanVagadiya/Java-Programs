import java.util.Scanner;

public class SolidRhombusPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the raw for print Rhombus Pattern");
        int n = sc.nextInt();

        //Outer loop
        for(int i=1;i<=n;i++){
            //Inner loop-->print space
            for(int j=(n-i);j>=1;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=n;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
