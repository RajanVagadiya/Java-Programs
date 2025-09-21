import java.util.Scanner;

public class CreateUserNameProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Email : ");
        String Email = sc.next(); //Define size of array
       // int numbers[] = new int[size];
       String UserName = "";

       for(int i=0;i<Email.length();i++){
            if (Email.charAt(i)=='@') {
                break;
            }
            else{
                UserName = UserName + Email.charAt(i);
            }
       }
       System.out.println(UserName);

    }
}
