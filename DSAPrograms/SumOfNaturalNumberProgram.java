package DSAPrograms;

import java.util.Scanner;

public class SumOfNaturalNumberProgram {
    public static void printSum(int i,int n,int sum){

        if (i==n) {   //Base case condition 
            sum = sum+i;
            System.out.println(sum);
            return;
        }
        else{
        sum= sum+i;
        printSum(i+1, n, sum); //return here
        System.out.println(i);
        }

    }
        

        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number :");
        int num = sc.nextInt();
        printSum(1, num, 0);
        
    }
}
