import java.util.Scanner;

public class NumberPyramidPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the raw for print Number Pyramid");
        int n = sc.nextInt();

        //Outer Loop
        for(int i=1;i<=n;i++){
            //Inner loop-->Print space
            for(int j=(n-i);j>=1;j--){
                System.out.print(" ");
            }
            //Inner loop-->Print number
            for(int k=1;k<=i;k++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
