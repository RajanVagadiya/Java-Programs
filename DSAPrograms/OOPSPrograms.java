package DSAPrograms;

import java.util.Scanner;

class Pen{
   String color;
   String Type;

   public void write(){
    System.out.println("Writing somthing...");
   }
   public void printColor(){
    System.out.println(this.color);
   }
}

class Student{
    String name;
    int age;
    Student(){

    }
    Student(Student s2){
        this.name = s2.name;
        this.age = s2.age;
    }

    public void printInfo(String name){
       // System.out.println(this.name);
        System.out.println(age);
    }
    public void printInfo(int age){
        System.out.println(age);
    }

    public void printInfo(String name,int age){
        System.out.println(name+" "+ age);
    }
}
public class OOPSPrograms {
    public static void main(String[] args) {
        // Pen ssnetural = new Pen();
        // ssnetural.color = "Blue";
        // ssnetural.Type = "gel";
        // ssnetural.write();

        // Pen sionoSoftek = new Pen();
        // sionoSoftek.color = "Black";
        // sionoSoftek.Type = "ballPoint";
        // ssnetural.printColor();
        // sionoSoftek.printColor();

        // Student s1 = new Student();
        // s1.name = "Rajan";
        // s1.age = 24;
        // s1.printInfo(s1.age);
        // s1.printInfo(s1.name,s1.age);

        // Student s2 = new Student(s1);
        // s2.printInfo();

        EquilateralTriangle eq = new EquilateralTriangle();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side :");
        int side = sc.nextInt();
        eq.area(side);


    }
}

//Inheritance
class Shape{
    public void area(){
        System.out.println("Displays area");
    }


}
//single inheritance
class Triangle extends Shape{
    public void area(int length,int height){
        System.out.println((1/2)*(length*height));
    }
}
//multilevel inheritance
class EquilateralTriangle extends Triangle{
    public void area(int side){
     double A = (Math.sqrt(3)/4)*(Math.pow(side, 2));
     System.out.println("Area of EquilateralTriangle :" + A);
    }
}
//herarachical inheritance
class Circle extends Shape{
    public void area(int redius){
      System.out.println((3.14)*redius*redius);
    }
}
