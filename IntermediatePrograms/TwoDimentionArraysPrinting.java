import java.util.Scanner;

public class TwoDimentionArraysPrinting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       // System.out.println("Enter the size of array : ");
        System.out.println("Enter the Total row of Matrix :");
        int row = sc.nextInt();//Define row of matrix
        System.out.println("Enter the Total Column of Matrix :");
        int column = sc.nextInt();//Define column of matix
        int matrix[][] = new int[row][column];

        //Input
         for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                System.out.println("Enter the " + j + " Elemnt " + " of " + i + " Row ");
                matrix[i][j] = sc.nextInt();

            }
        
                    
        }
        //Output
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        //To Search any Number which enter by user and find in matrix
        System.out.println("User specify the item which he/she want to search in matrix :");
        int item = sc.nextInt();
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                if (matrix[i][j]==item) {
                    System.out.println(item + " found at " + i + " Row " + " And " + j + " Column ");
                }
            }
            
        }

        

    }
}
