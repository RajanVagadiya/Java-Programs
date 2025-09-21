import java.util.Scanner;

public class GetCircleCircumferenceProgram {

    public static double CircleCircumference(double radius){

        return (2*Math.PI*radius);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius : ");
        double radius = sc.nextDouble();

        System.out.println("Cicumference of Circle is :" + CircleCircumference(radius));

    
    }
}
