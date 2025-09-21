import java.util.Scanner;

public class BitMaskingProgram {
   public static void main(String[] args) {
    //Get Bit Program
    //   int n = 5;//0101
    //   int pos = 3;
    //   int bitMask = 1<<pos;//0001//1000

    //   if ((bitMask & n) == 0) { //And Operation
    //     System.out.println("Bit was zero");
        
    //   }
    //   else{
    //     System.out.println("Bit was one");
    //   }

    //Set bit Program
    //  int n = 5;//0101
    //  int pos = 4;
    //  int bitMask = 1<<pos;//0001//1000

    //  int newNumber = bitMask | n; //OR Operation
    //  System.out.println(newNumber);

     //Clear bit Program
    //   int n = 5;//0101
    //  int pos = 2;
    //  int bitMask = 1<<pos;
    //  int notBitMask = ~(bitMask); //NOT Operation

    //  int newNumber = notBitMask &  n; //AND Operation
    //  System.out.println(newNumber);

     //Update bit Program
     Scanner sc = new Scanner(System.in);

     int n = 5;//0101->0111->dec 7
     int pos = 1;
     int oper = sc.nextInt(); //update bits to 1 else update to 0
     int bitMask = 1<<pos;
     //set operation
     if (oper==1) {
     

     int newNumber = bitMask | n;
     System.out.println(newNumber);

      
     }
     else{
     int newBitMask = ~(bitMask);
     int newNumber = newBitMask & n;
     System.out.println(newNumber);


     }
     
     



   } 
}
