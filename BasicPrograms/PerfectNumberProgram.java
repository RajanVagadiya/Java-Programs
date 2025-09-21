package BasicPrograms;

import java.util.Scanner;

public class PerfectNumberProgram {
    public static void main(String[] args) {
        int sum = 0;
        System.out.println("Enter the number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for(int i=1;i<num;i++){
           if (num%i==0) {
              sum = sum + i;

           }
        }
        if (num == sum) {
            System.out.println("Perfect Number!!!");
        }
        else{
            System.out.println("Not a Perfect Number");
        }
    }
}
