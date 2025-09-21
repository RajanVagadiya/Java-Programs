package DSAPrograms;

import java.util.Scanner;

public class Recursion1Program {
    public static void printNum(int n){ //function calling in form of stack
        if (n==6) {   //Base case condition 
            return;
            
        }
        else{
            System.out.println(n);
            printNum(n+1);//Recursive function

        }
    }
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number :");
    int n = sc.nextInt();
    printNum(n);

   } 
}
