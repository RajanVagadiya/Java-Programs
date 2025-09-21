import java.util.Scanner;

public class BInaryTriaglePattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of raws to print binary number");
        int n = sc.nextInt();

        // Outer loop
        for(int i=1;i<=n;i++){
            //Inner loop
            for(int j=1;j<=i;j++){
                if ((i+j)%2==0) {
                    System.out.print(1+" ");
                }
                else {
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }


            // for(int i=1;i<=5;i++){
            //     for(int j=5;j>=i;j--){
            //         System.out.print("*");
            //     }
            //     System.out.println();
            // }

    }
}
