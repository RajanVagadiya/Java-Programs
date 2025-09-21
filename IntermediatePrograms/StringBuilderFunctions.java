public class StringBuilderFunctions {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Rajan");
        System.out.println(sb);

        //Char at index 0
        System.out.println(sb.charAt(0));

        //set char at index 0
        sb.setCharAt(0, 'M');
        System.out.println(sb);

        //Insert char at pericular index
        sb.insert(4, 'N');
        System.out.println(sb);

        //Delete the char or sub-string from any index to any index
        sb.delete(4, 5);
        System.out.println(sb);

        //Reverse the string
        sb.reverse();
        System.out.println(sb);

        //By using loop 
        for(int i=0;i<sb.length()-1-i;i++){
            int front =i;
            int back =sb.length()-1-i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
        }
        System.out.println(sb);

    }
}
