import java.util.Scanner;

public class FindGreaterofTwoNumbers {
    public static void checkGreaterNum(int n,int m){
        if (n>m) {
            System.out.println(n + "is Greater than " + m);
        }
        else{
            System.out.println(m + "is greater than " + n);
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number :");
        int n = sc.nextInt();
        System.out.println("Enter the second number");
        int m = sc.nextInt();
        checkGreaterNum(n,m);


    }
}
