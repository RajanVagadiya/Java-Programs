package OOPS;

class Employee {
    int id;
    String name;
    double salary;

    public void printDetails() {
        System.out.println("Employee name " + name);
        System.out.println("Employee id :" + id);
    }

    public double getSalary() {
        return salary;
    }
}

public class CustomClass {
    public static void main(String[] args) {
        Employee rajan = new Employee();
        Employee abhijeet = new Employee();
        rajan.id = 1;
        rajan.name = "Rajan";
        rajan.salary = 250000;
        rajan.printDetails();
        abhijeet.id = 2;
        abhijeet.name = "Abhijit";
        abhijeet.salary = 150000;
        double salary = abhijeet.getSalary();
        System.out.println(salary);
        // System.out.println(employee.id);
        // System.out.println(employee.name);
    }
}
