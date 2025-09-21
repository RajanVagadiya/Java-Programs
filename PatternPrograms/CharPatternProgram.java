public class CharPatternProgram {
    public static void main(String[] args) {
        char i,j, count = 'A';
        for(i=65;i<=70;i++){
            for(j=65;j<=i;j++){
                System.out.print(count + " ");
                count++;
            }
            System.out.println();
        }
    }
}
