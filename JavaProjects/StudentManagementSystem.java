import java.util.ArrayList;
import java.util.Scanner;

class StudentData {
    public double enrollmentNumber;
    public String name;
    public String emailId;
    protected double password;
    public int currentSem;
    public double CGPA;

    StudentData(double enrollmentNumber, String name, String emailId, double password, int currentSem, double CGPA) {
        this.enrollmentNumber = enrollmentNumber;
        this.name = name;
        this.emailId = emailId;
        this.password = password;
        this.currentSem = currentSem;
        this.CGPA = CGPA;

    }

    public double getEnrollmentNumber() {
        return enrollmentNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }

    public double getPassword() {
        return password;
    }

    public int getCurrentSem() {
        return currentSem;
    }

    public double getCGPA() {
        return CGPA;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Enrollment Number: " + enrollmentNumber + ", Email Id: " + emailId +
                ", Password: " + password + ", Current Semester: " + currentSem + ", CGPA: " + CGPA;
    }

}

class Student {
    static ArrayList<StudentData> students;
    boolean isLogin = false;

    Student(ArrayList<StudentData> students) {
        this.students = students;
    }

    public void addStudent(StudentData student) {
        // Object add into arraylist
        students.add(student);
        // System.out.println("Student data has been added Successfully!!");
        // displayStudent(student);

    }

    public boolean loginStudent(String emailId, double password) {
        System.out.println("Checking Credentials....");
        for (StudentData student : students) {
            if (student.getEmailId().equals(emailId) && student.getPassword() == password) {
                System.out.println("Login Successful!");
                displayStudent(student);
                // System.out.println(students.get((int) student.enrollmentNumber));
                isLogin = true;
                return true;
            } else {
                System.out.println("Invalid Credentials Please Enter Correct Details ");
                return false;
            }
        }
        return false;

    }

    public void displayStudent(StudentData studentData) {

        System.out.println("Name :" + studentData.getName());
        System.out.println("Enrollment Number : " + studentData.getEnrollmentNumber());
        System.out.println("Email Id : " + studentData.getEmailId());
        System.out.println("Password : " + studentData.getPassword());
        System.out.println("Current Semester : " + studentData.getCurrentSem());
        System.out.println("CGPA : " + studentData.getCGPA());
        // System.out.println(studentData);

    }

}

class FacultyData {
    public String name;
    public String emailId;
    private double password;
    public String qualification;
    public String subject;
    public double experience;

    FacultyData(String name, String emailId, double password, String qualification, String subject, double experience) {
        this.name = name;
        this.emailId = emailId;
        this.password = password;
        this.qualification = qualification;
        this.subject = subject;
        this.experience = experience;

    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }

    public double getPassword() {
        return password;
    }

    public String getQualification() {
        return qualification;
    }

    public String getSubect() {
        return subject;
    }

    public double getExperience() {
        return experience;
    }
}

class Faculty {
    Scanner sc = new Scanner(System.in);
    static ArrayList<FacultyData> faculties;
    boolean isLogin = false;

    Faculty(ArrayList<FacultyData> faculties) {
        this.faculties = faculties;
    }

    public void addFaculty(FacultyData facultyData) {
        // Object add into arraylist
        faculties.add(facultyData);
        // System.out.println("Student data has been added Successfully!!");
        // displayStudent(student);

    }

    public void loginFaculty(String emailId, double password) {
        System.out.println("Checking Credentials....");
        for (FacultyData facultyData : faculties) {
            if (facultyData.getEmailId().equals(emailId) && facultyData.getPassword() == password) {
                System.out.println("Login Successfull !!");
                displayFaculty(facultyData);
                isLogin = true;
            }
        }
    }

    public void displayFaculty(FacultyData facultyData) {
        System.out.println("Name : " + facultyData.getName());
        System.out.println("Eamil id : " + facultyData.getEmailId());
        System.out.println("Password : " + facultyData.getPassword());
        System.out.println("Qualification : " + facultyData.getQualification());
        System.out.println("Subject : " + facultyData.getSubect());
        System.out.println("Experience : " + facultyData.getExperience());
    }

    public void displayAllStudentProfiles(ArrayList<StudentData> studentsList) {
        if (!isLogin) {
            System.out.println("Please Login And Try Again !");
            System.out.println("Enter Email Id :");
            String eId = sc.next();
            System.out.println("Enter Password :");
            double password = sc.nextDouble();
            loginFaculty(eId, password);
        }

        if (isLogin) {
            for (StudentData st : studentsList) {
                System.out.println("Name : " + st.getName());
                System.out.println("Enrollment Number :" + st.getEnrollmentNumber());
                System.out.println("Email Id : " + st.getCurrentSem());
                System.out.println("CGPA :" + st.getCGPA());
            }
        }

    }
}

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the PIN Number for Perform Task in Student Management System :");
        int PIN = sc.nextInt();
        ArrayList<StudentData> studentsList = new ArrayList<StudentData>();
        Student st = new Student(studentsList);
        ArrayList<FacultyData> facultyList = new ArrayList<FacultyData>();
        Faculty fc = new Faculty(facultyList);
        switch (PIN) {
            case 1:

                StudentData sd1 = new StudentData(1, "Vishal Ruparelia", "vishalruparelia23@gmail.com", 129053, 6, 6.8);
                StudentData sd2 = new StudentData(2, "Dipesh Sojitra", "dipeshpatel88@gmail.com", 887564, 6, 8.1);
                StudentData sd3 = new StudentData(3, "Abhinav Desai", "abhidesai122@gmail.com", 774592, 6, 7.3);
                // ? Add Data into object
                st.addStudent(sd1);
                st.addStudent(sd2);

                // ! Student Login And View Profile
                System.out.println("Enter the Email id : ");
                String studentLoginId = sc.next();
                System.out.println("Enter the Password :");
                double studentLoginPassword = sc.nextDouble();
                st.loginStudent(studentLoginId, studentLoginPassword);

                break;
            case 2:
                FacultyData fd1 = new FacultyData("Rakesh Parmar", "rakeshparmar45@gmail.com", 198654, "M.Tech & PHD",
                        "Software Engineering", 11);
                FacultyData fd2 = new FacultyData("Anita Parmar", "anitaparmar990@gmail.com", 235654, "M.Tech & PHD",
                        "Cryptography & Network Security", 8);
                FacultyData fd3 = new FacultyData("Tejas Vasavada", "tejasv8912@gmail.com", 567899,
                        "M.Tech & PHD",
                        "Artificial Intelligence", 15);
                FacultyData fd4 = new FacultyData("Rahul Keshvala", "rahulkeshvala688@gmail.com", 9786432,
                        "M.Tech",
                        "Advance Web Programming", 4);
                // ? Add Data into object
                fc.addFaculty(fd1);
                fc.addFaculty(fd2);
                fc.addFaculty(fd3);
                fc.addFaculty(fd4);

                // ! Faculty Login And View Profile
                System.out.println("Enter the Email id : ");
                String facultyLoginId = sc.next();
                System.out.println("Enter the Password :");
                double facultyLoginPassword = sc.nextDouble();
                fc.loginFaculty(facultyLoginId, facultyLoginPassword);
                break;
            case 3:
                // ! Faculty Access all students profile
                if (!fc.isLogin) {
                    System.out.println("Enter the Email id : ");
                    String facultyLoginId3 = sc.next();
                    System.out.println("Enter the Password :");
                    double facultyLoginPassword3 = sc.nextDouble();
                    fc.loginFaculty(facultyLoginId3, facultyLoginPassword3);
                }
                fc.displayAllStudentProfiles(studentsList);
                break;
            case 4:
                // Faculty Login And View-Edit Profile
                System.out.println("On working phase.....");
                break;

            default:
                System.out.println("Invalid Choice !!");
                break;
        }

    }
}
