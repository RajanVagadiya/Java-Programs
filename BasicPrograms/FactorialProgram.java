import java.util.Scanner;

public class FactorialProgram {
    public static void printFactorial(int n){
        int fact=1;
        if (n<0) {
            System.out.println("Invalid Argument");
            return;
        }
        else if (n==0) {
            System.out.println("Factorial of 0 is :"+1);
            
        } 
        else {
            for(int i=n;i>=1;i--){
           fact = fact*i;
           }
            
        }
        
        System.out.println(fact);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printFactorial(n);
    }
}
