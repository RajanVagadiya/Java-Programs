import java.util.Scanner;

public class DimondPattern {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the raw for print Dimond pattern :");
        // int n = sc.nextInt();

        //*Uppper Half
        
        //*Outer loop
        // for(int i=1;i<=n;i++){
        //     //*Inner loop -->print space
        //     for(int j=(n-i);j>=1;j--){
        //         System.out.print(" ");
        //     }
        //     //*Inner loop -->print star of upper half
        //     for(int k=1;k<=(2*i-1);k++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }


        // //*Lower half
        // for(int i=n;i>=1;i--){
        //     //*Inner loop -->print space
        //     for(int j=1;j<=(n-i);j++){
        //         System.out.print(" ");
        //     }
        //     //*Inner loop -->print star of upper half
        //     for(int k=(2*i-1);k>=1;k--){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        for(int i=1;i<=5;i++){

            for(int j=5;j>i;j--){
                System.out.print(" ");
            }

            for(int k=1;k<=(2*i-1);k++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=4;i>=1;i--){
            for(int j=5;j>i;j--){
                System.out.print(" ");
            }

            for(int k=1;k<=(2*i-1);k++){
                System.out.print("*");
            }
            System.out.println();
        }
   }
}
