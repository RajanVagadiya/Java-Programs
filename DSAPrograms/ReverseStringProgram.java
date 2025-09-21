package DSAPrograms;

import java.util.Scanner;

public class ReverseStringProgram {
    public static void pritnReverse(String str,int index){
        if (index == 0) {
            System.out.print(str.charAt(index));
        }
        else{
            System.out.print(str.charAt(index));
            pritnReverse(str, index-1);

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string :");
        String s = sc.next();
        pritnReverse(s, s.length()-1); 
        
    }
}
