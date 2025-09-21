package BasicPrograms;

import java.util.Scanner;

public class ArmstrongNumberProgram {
    public static void main(String[] args) {
        System.out.println("Enter the Number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int d = num;
        int rem;
        double sum= 0;
        for(int i = num; i>0; i=i/10){
            rem = num%10;
            sum = Math.pow(rem,3)+sum;
            num = num/10;
        }
        if (d == sum) {
            System.out.println("Yes Bro! this is Armstrong Number ");
        }
        else{
            System.out.println("No this not a armstrong Number");
        }
    }
}
