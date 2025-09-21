package BasicPrograms;

import java.util.Scanner;

public class ConvertCharCasesProgram {
    public static void main(String[] args) {
        System.out.println("Enter any character :");
        Scanner sc = new Scanner(System.in);
        char ch =sc.next().charAt(0);
        if (ch>='A' && ch<='Z') {
           char ch2 = Character.toLowerCase(ch);
           System.out.println("Lowercase :" + ch2);
        }
        else{
            char ch3 = Character.toUpperCase(ch);
            System.out.println("Uppercase :" + ch3);
        }
    }
}
