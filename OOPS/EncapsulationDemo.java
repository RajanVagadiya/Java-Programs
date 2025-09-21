package OOPS;

public class EncapsulationDemo {
    public static void main(String[] args) {
        Employee1 emp = new Employee1("Manan", 1234567890);
        System.out.println(emp.getphoneNumber());
        emp.calculateSalary();
        //emp.setphoneNumber(4);
        System.out.println(emp.getEmpId());
        System.out.println(emp.getEmpName());
        System.out.println(emp.getphoneNumber());
    }
}



