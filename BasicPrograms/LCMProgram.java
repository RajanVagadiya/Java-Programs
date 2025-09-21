package BasicPrograms;

import java.util.Scanner;

public class LCMProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first Number :");
        int firstNum = sc.nextInt();
        System.out.println("Enter the Second Number :");
        int secNum = sc.nextInt();

        double lcm = LCMFinder(firstNum,secNum);
        System.out.println("LCM is :" + lcm);

        sc.close();
    }

    public static double GCDFinder(int a, int b){
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
        
        
    }

    public static double LCMFinder(int f, int s){
        double gcd = GCDFinder(f, s);
        double lcm = ((f*s)/gcd);
        return lcm;
    }
}
