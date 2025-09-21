package DSAPrograms;

public class PermutationProgram {
    public static void printPerm(String str,String permutations){

        if (str.length() == 0) {
            System.out.println(permutations);
            return;
        }
        else{
            for(int i=0;i<str.length();i++){
                char currentChar = str.charAt(i);
                String newString = str.substring(0, i) + str.substring(i + 1);
                printPerm(newString, permutations+currentChar);
    
    
            }
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        printPerm(str, "");
        
    }
}
