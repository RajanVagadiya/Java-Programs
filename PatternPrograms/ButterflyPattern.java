import java.util.Scanner;

public class ButterflyPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the raw for print Butterfly");
        int n = sc.nextInt();
        //Outer loop
        //Upper Half
        for(int i=1;i<=n;i++){
            //Inner loop-->Print first part of star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            int space = 2*(n-i);
            //Inner loop-->print Upper spaces
            for(int us=1;us<=space;us++){
                System.out.print(" ");
            }
            //Inner loop-->print second part of star
            for(int s=1;s<=i;s++){
                System.out.print("*");
            }
            System.out.println();

        }

        //Lower half
        for(int i=n;i>=1;i--){
            //Inner loop-->Print first part of star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            int space = 2*(n-i);
            //Inner loop-->print Lower spaces
            for(int us=1;us<=space;us++){
                System.out.print(" ");
            }
            //Inner loop-->print second part of star
            for(int s=1;s<=i;s++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
