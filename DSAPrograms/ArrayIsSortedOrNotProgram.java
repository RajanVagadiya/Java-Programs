package DSAPrograms;

public class ArrayIsSortedOrNotProgram {
    public static boolean isSorted(int arr[],int index){
        if (index == arr.length-1) {//Base case condition
            return true;
        }
        else{
            if (arr[index] < arr[index+1]) {
                //array is sorted till now 
                return isSorted(arr, index+1);
            }
            else{
                return false;
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,20,3,4};
        System.out.println(isSorted(arr, 0));
        
    }
}
