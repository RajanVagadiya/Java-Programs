import java.util.Scanner;

public class NumberCountProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int positive = 0;
        int Negative = 0;
        int Zeros = 0;
        System.out.println("Press 1 to continue & 0 to stop");
        int input = sc.nextInt();
        while (input==1) {
            System.out.println("Enter the Number");
            int Num = sc.nextInt();
            if (Num>0) {
               positive++; 
            }
            else if(Num<0){
               Negative++;
            }
            else{
                Zeros++;
            }
            System.out.println("Press 1 to continue & 0 to stop");
            input = sc.nextInt();

        }
        System.out.println("Total Positive Numbers are : " + positive);
        System.out.println("Total Negative Numbers are : " + Negative);
        System.out.println("Total Zeros are : " + Zeros);
    }
}
