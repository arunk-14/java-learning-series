package ArraysLessons;
/*
type[][] arrayName = new type[rows][columns];
*/

/*
Take a matrix as input from the user.
Search for a given number x and print the indices at which it occurs.
If not found return -1.
*/

import java.util.Arrays;
import java.util.Scanner;

public class ArraysTwoDimensionBasica {

     static int[][] inputArray(int rows, int columns, Scanner sc){
        int[][] numarray = new int[rows][columns];
        for(int i=0; i < rows; i++){
            for(int j=0; j < columns; j++){
                System.out.println("Enter element "+ (i+1) + "of array: ");
                numarray[i][j] = sc.nextInt();
            }
        }
        return numarray;
    }
    
    static void findNumber(int number, int numarray[][]){
        boolean found = false;
        for(int k=0; k < numarray.length; k++){
            for(int l=0; l < numarray[k].length; l++){
                if(number == numarray[k][l]){
                    System.out.println("Element found at position: " + k + ", "+ l );
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Element not found (-1)");
        }
    }
    public static void main(String args[]){
        System.out.println("Enter the rows and columns of array: ");
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int columns = sc.nextInt();

        System.out.println("Enter the element to be searched: ");
        int number = sc.nextInt();

        int[][] numberArray = inputArray(rows, columns, sc);
        findNumber(number, numberArray);
        sc.close();
    }
}
