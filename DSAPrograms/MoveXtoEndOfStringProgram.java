package DSAPrograms;

public class MoveXtoEndOfStringProgram {
    public static void moveallX(String str,int index,int count,String newString){
        if (index == str.length()) {
            for(int i=0;i<=count;i++){
                newString += 'x';
            }
            System.out.println(newString);
            return;
        }
        else{
            char currentChar = str.charAt(index);
            if (currentChar == 'x') {
            count++;
            moveallX(str, index+1, count, newString);
            }
            else{
            newString += currentChar;
            moveallX(str, index+1, count, newString);
            }
        }
    }
    public static void main(String[] args) {
        String str = "abxxsxxuu";
        moveallX(str, 0, 0, "");
    }
}
