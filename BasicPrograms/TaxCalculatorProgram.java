package BasicPrograms;

import java.util.Scanner;

public class TaxCalculatorProgram {
    public static void main(String[] args) {
        System.out.println("Enter salary :");
        Scanner sc = new Scanner(System.in);
        int salary = sc.nextInt();
        if (salary <= 10000) {
            System.out.println(" On "+ salary + " You are not owe any Tax ");
        }
        else if (salary > 10000 && salary <= 50000) {
            double tax = (salary * 0.05);
            System.out.println(tax + " Tax Applicable on Your " + salary + " Amount ");
        }
        else if (salary > 50000 && salary <= 100000){
            double tax = (salary * 0.10);
            System.out.println(tax + " Tax Applicable on Your " + salary + " Amount ");
        }
        else if(salary >100000 && salary <= 200000){
            double tax = (salary * 0.15);
            System.out.println(tax + " Tax Applicable on Your " + salary + " Amount ");
        }
        else if(salary >200000 && salary <= 300000){
            double tax = (salary * 0.20);
            System.out.println(tax + "Tax Applicable on Your " + salary + " Amount ");
        }
        else if(salary >300000 && salary <= 500000){
            double tax = (salary * 0.25);
            System.out.println(tax + " Tax Applicable on Your " + salary + " Amount ");
        }
        else if(salary >500000 && salary <= 1000000){
            double tax = (salary * 0.30);
            System.out.println(tax + " Tax Applicable on Your " + salary + " Amount ");
        }
        else{
            double tax = (salary * 0.40);
            System.out.println(tax + " Tax Applicable on Your " + salary + " Amount ");
        }
    }
}
