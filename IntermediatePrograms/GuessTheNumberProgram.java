import java.util.Random;
import java.util.Scanner;

class CheckRandomNum {

    public int count;

    public void setCount(int countNum) {
        count = countNum;
    }

    public int getCount() {
        return count;
    }

    public boolean isCorrect(int randomNum, int userNum) {

        if (userNum > randomNum) {
            System.out.println("Hint : Try to Assume Smaller Number");
            return false;
        } else if (userNum == randomNum) {
            System.out.println("Congretulations !! You guess Correct Number ");
            return true;
        } else {
            System.out.println("Hint : Try to Assume Bigger Number");
            return false;
        }

    }
}

public class GuessTheNumberProgram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CheckRandomNum cr = new CheckRandomNum();
        // Generate the randome number
        // int randomNum = (int) (Math.random() * 100); //? first Method to Generate
        // Random Number
        Random rNum = new Random();
        int rNumber = rNum.nextInt(100); // ? Second Method to Generate Random Number
        System.out.println("Enter the Maximum Limit to check the Number");
        int maxCount = sc.nextInt();
        int count = 0;
        while (count <= maxCount) {
            System.out.println("Enter the Number Between 1 to 100");
            int userNum = sc.nextInt();
            boolean isCorrectNum = cr.isCorrect(rNumber, userNum);
            count++;
            cr.setCount(count);
            if (isCorrectNum) {
                System.out.println("Random number is " + rNumber);
                System.out.println("Great!! You are used " + cr.getCount() + " Count");
                break;
            } else {
                if (cr.getCount() > maxCount) {
                    System.out.println("Sorry Unfortunetly You can not able to guess the correct random number ");
                    break;
                }
                System.out.println("Count Reduce Upto " + (maxCount - cr.getCount()));
            }

        }

        System.out.println("Weldone !! And Process is Terminated!!");

    }
}
