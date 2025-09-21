package DSAPrograms;

import java.util.ArrayList;

public class FindSubsetsProgram {
    public static void printSubs(ArrayList<Integer> subset){
        for(int i=0;i<subset.size();i++){
            System.out.print(subset.get(i)+" ");
        }
        System.out.println();
    }

    public static void findSubsets(int n,ArrayList<Integer> subset){

        if (n == 0) {
            printSubs(subset);
            return;
        }
        //if add
        subset.add(n);
        findSubsets(n-1, subset);

        //if does not want to add
        subset.remove(subset.size()-1);
        findSubsets(n-1, subset);
    }

    public static void main(String[] args) {
    int n = 3;
    ArrayList<Integer> subset = new ArrayList<>();
    findSubsets(n, subset);

    }
}
