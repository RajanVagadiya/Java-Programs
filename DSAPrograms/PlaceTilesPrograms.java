package DSAPrograms;

public class PlaceTilesPrograms {
    public static int placeTiles(int n,int m){

        if (n == m) {
            return 2;
        }
        if (n < m) {
            return 1;
        }
        //Vertically
        int vertPlacements = placeTiles(n-m, m);
        //Horizontally
        int horPlacements = placeTiles(n-1, m);
        return vertPlacements+ horPlacements;
    }
    public static void main(String[] args) {
        int n = 4, m = 2;
        int output = placeTiles(n, m);
        System.out.println("Answer is :" + output);
    }
}
