package DSAPrograms;

public class PrintKeyboardCoimbinationProgram {
    public static String[] keypad = {".","abc","def","ghi","jkl","mnop","pqrs","tu","vwx","yz"};

    public static void printComb(String str,int index,String combination){
          System.out.println("I go to program");
        if (index == str.length()) {
            System.out.println(combination);
            return;
        }
        else{
            char currentChar = str.charAt(index);
            String mapping = keypad[currentChar - '0'];

            System.out.println("Yahoo I go to loop");
        for(int i=0;i<mapping.length();i++){
            printComb(str, index+1, combination+mapping.charAt(i));
            }
            System.out.println("Oh I out of loop");
        }
    }
    public static void main(String[] args) {
        String str = "12";
        printComb(str, 0, "");
        
    }
}
