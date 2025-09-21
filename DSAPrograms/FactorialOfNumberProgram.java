package DSAPrograms;

public class FactorialOfNumberProgram {
    public static int clacfac(int n){
    if (n==1 || n==0) { //Base case condition
        return 1;
    }
    else{
    int fact_nm1 =  clacfac(n-1);
    int fact_n = n*fact_nm1;
    return fact_n;

    }
    

    }
    public static void main(String[] args) {
        int n = 5;
        int ans = clacfac(n);
        System.out.println(ans);
        
    }
}
