import java.util.Scanner;

public class ReplaceInputStringProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        String str = sc.next();//Define size of array
       // int numbers[] = new int[size];
       String result = "";

       for(int i=0;i<str.length();i++){
          if (str.charAt(i)=='e') {
           // str.replace(str.charAt(i), 'i');
           result = result + 'i';
            
          }
          else{
            result = result + str.charAt(i);
          }
       }
       System.out.println(result);


    }
}
