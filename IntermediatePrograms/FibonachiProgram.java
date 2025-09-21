import java.util.Scanner;

public class FibonachiProgram {
    public static void Fibonachi(int n){
        int a = 0;
        int b = 1;
        int temp;
        if(n>1){
            for(int i=2;i<=n;i++){
                
                System.out.print(a + " ");
                int c = a + b;
                //temp = c;
                a = b;
                b = c;
                //a = temp;

            }
           // System.out.println();

        }
        
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find fibonachi series :");
        int n = sc.nextInt();
        Fibonachi(n);



    }
}
