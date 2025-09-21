package DSAPrograms;

import java.util.HashSet;

public class SubseuencesOfStringProgram {
    public static void subSequences(String str,int index,String newString,HashSet<String> set){
        if (index == str.length()) {
            if (set.contains(newString)) {
                return;
            }
            else{
                System.out.println(newString);
                set.add(newString);
                return;
            }
            // System.out.println(newString);
            // return;
        }
        else{
            char currentChar = str.charAt(index);
        //To be
        subSequences(str, index+1, newString+currentChar,set);//_+a,ab
        //Or not to be
        subSequences(str, index+1, newString,set);//

        }
        

    }
    public static void main(String[] args) {
        String str = "aaa";
        HashSet<String>set = new HashSet<>();
        subSequences(str, 0, "",set);
        
    }
}
