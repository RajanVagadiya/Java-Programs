import java.util.Scanner;

public class PalindromicPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the raw for Palindromic pattern :");
        int n = sc.nextInt();

        //Outer loop
        for(int i=1;i<=n;i++){
            //Inner loop for space
            for(int j=(n-i);j>=1;j--){
                System.out.print(" ");
            }
            //Print the numbers of first half
            for(int k=i;k>=1;k--){
                System.out.print(k);
            }
            //Print the numbers of second half
            for(int m=2;m<=i;m++){
                System.out.print(m);
            }
            System.out.println();
        }
    }
}
