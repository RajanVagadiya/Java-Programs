public class StringFunctions {
    public static void main(String[] args) {
        //Concatenation
        String firstName = "Rajan";
        String lastName = "Vagadiaya";
        String fullName = firstName + " " + lastName;
        System.out.println(fullName);
        //Length
        System.out.println(fullName.length());
        //charAt
        for(int i=0;i<fullName.length();i++){
            System.out.println(fullName.charAt(i));
        }
        //Compare
        String name1 = "Rajan";
        String name2 = "Majan";
        //1 s1 > s2 : +ve value
        //2 s1 = s2 : 0
        //3 s1 < s2 : -ve value
        // if(name1.equals(name2)){
        //     System.out.println("Strings are equal");
        // }
        // else{
        //     System.out.println("Strings are not equal");
        // }

        // if(name1==name2){
        //     System.out.println("Strings are equal");
        // }
        // else{
        //     System.out.println("Strings are not equal");
        // }
           //In certain cases == is give wrong answer see here
        if(new String("Rajan") == new String("Rajan")){
            System.out.println("Strings are equal");
        }
        else{
            System.out.println("Strings are not equal");
        }

        //Substring
        String n = "My name is rajan";
        String name = n.substring(5, n.length());
        System.out.println(name);
        String n2 = n.substring( 7);
        System.out.println(n2);
        System.out.println(n);

        //Strings are immutable in java
    }
}
