import java.util.Scanner;

public class InvertedHalfPyramidWithNumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numer to print inverted number");
        int n = sc.nextInt();

        //Outer loop
        for(int i=n;i>=1;i--){
            //Inner loop
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

    }
}
