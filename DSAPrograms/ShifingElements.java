package DSAPrograms;

public class ShifingElements {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int n = arr.length;
        int k = 2; // Number of positions to shift

        // Shift elements to the right by k positions
        for (int i = n - 1; i >= k; i--) {
            arr[i] = arr[i - k];
        }

        // Fill the first k positions with zeros
        for (int i = 0; i < k; i++) {
            arr[i] = 0;
        }

        // Print the modified array
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
