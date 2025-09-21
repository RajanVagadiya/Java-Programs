package BasicPrograms;

import java.util.Scanner;

public class CalculatorProgram {
    public static void main(String[] args) {
        System.out.println("Enter the Numbers");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1st Number :");
        int num1 = sc.nextInt();
        System.out.println("Enter the 2nd Number :");
        int num2 = sc.nextInt();
        System.out.println("Select Operation");
        int choice = sc.nextInt();

        if (choice == 1) {
            int sum = (num1+num2);
            System.out.println("Sum is " + sum);
        }
        else if (choice == 2) {
            int sub = (num1-num2);
            System.out.println("Subtracion is :" + sub);
        }
        else if (choice == 3) {
            int mul = (num1*num2);
            System.out.println("Multiplication is :" + mul);
        }
        else if (choice == 4) {
            int div = (num1/num2);
            System.out.println("Division is :" + div);
        }
        else if (choice == 5) {
            int mod = (num1%num2);
            System.out.println("Mod is :" + mod);
        }
        else{
           System.out.println("Choosen Invalid choice : ");
        }
    }
}
