package DSAPrograms;

public class CountTotalPathInmazeProgram {

    public static int countPath(int i,int j,int n,int m){
        if (i == n && j == m) {
            return 0;
        }
        if (i == n-1 && j == m-1) {
            return 1;
        }
        else{
            //move downward
        int downward = countPath(i+1, j, n, m);

        //move towards rigth
        int rigthward = countPath(i, j+1, n, m);
        return downward + rigthward;
        }
    }

    public static void main(String[] args) {
        int n = 3, m = 3;
        int totalPaths = countPath(0, 0, n, m);
        System.out.println(totalPaths);
    }
}