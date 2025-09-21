package BasicPrograms;

import java.util.Scanner;

public class ASCIIValueProgram {
    public static void main(String[] args) {
        char ch;
        System.out.println("Enter any character :");
        try (Scanner sc = new Scanner(System.in)) {
            ch = sc.next().charAt(0);
        }
        int num = ch; //* Implicit typecasting
        System.out.println("ASCII Value of :" + ch + " is " + num);
    }
}
