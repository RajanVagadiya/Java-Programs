package BasicPrograms;

import java.util.Scanner;

public class SwapTwoNumbersProgram {
    public static void main(String[] args) {
        System.out.println("Enter two number:");
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        System.out.println("Before Swapping : " + n1 + " " + n2);
        n1 = n1 + n2; // 20+30= 50
        n2 = n1 - n2; // 50-30= 20
        n1 = n1 - n2;// 50-20 = 30
        System.out.println("After Swapping :" + n1 + " " + n2);

    }
}
