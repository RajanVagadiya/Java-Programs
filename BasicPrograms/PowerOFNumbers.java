import java.util.Scanner;

public class PowerOFNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number for find the number of power");
        int n = sc.nextInt();

        double result = Math.pow(2, 4);
        System.out.println("Power of " + n + " is " + result);
    }
}
