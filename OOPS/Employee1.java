package OOPS;

class Employee1 {
    private int empId = 2;
     private String empName;
     private int phoneNumber;
    private int basicSalary = 20000;
    private int incentives = 200; 
    
   Employee1( String empName, int phoneNumber) {
        this.empName = empName;
        this.phoneNumber = phoneNumber;
    }

    public void calculateSalary() {
        int salary = basicSalary + incentives;
        System.out.println(salary);
    }

    public void setphoneNumber(int empId) {
        this.empId = empId;
    }

    public int getEmpId() {
        return empId;
    }
    public int getphoneNumber() {
        return phoneNumber;
    }

    public String getEmpName() {
        return empName;
    }
}
