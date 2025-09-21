package DSAPrograms;

public class PrintxRaiseTonProgram {
    public static int calcPower(int x,int n){
        if (n == 0 ) { //base case 1
            return 1;
            
        }
        if (x == 0) {  //base case 2
            return 0;
        }
        if (n%2 == 0) { //n is even
            return calcPower(x,n/2)*calcPower(x,n/2);
            
        }
        else{
            // is odd
            return calcPower(x, n/2) * calcPower(x, n/2)*x;
        }
        // else{
        //     int xPowernm1 = calcPower(x, n-1);  
        //     int xPowern = x * xPowernm1; //Calculate power of x when return
        //     return xPowern;
        // }
    }
    public static void main(String[] args) {
        int x = 2;
        int n = 5;
        int ans = calcPower(x, n);
        System.out.println(ans);
    }
}
