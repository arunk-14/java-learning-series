package ArraysLessons;
/*
Take an array as input from the user.
Search for a given number x and print the index at which it occurs.
If number not found print -1
*/

import java.util.*;

public class ArraySearch {
    
    static int[] inputArray(int size, Scanner sc){
        int[] numarray = new int[size];
        for(int i=0; i < numarray.length; i++){
            System.out.println("Enter element "+ (i+1) + "of array: ");
            numarray[i] = sc.nextInt();
        }
        return numarray;
    }
    
    static int findNumber(int number, int numarray[]){
        for(int j=0; j < numarray.length; j++){
            if(numarray[j] == number){
                return  j;
            }
        }
       return  -1;
    }
    public static void main(String args[]){
        System.out.println("Enter the size of array: ");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        System.out.println("Enter the element to be searched: ");
        int number = sc.nextInt();

        int[] numberArray = inputArray(size, sc);
        System.out.println("Element found at position: "+findNumber(number, numberArray));
        sc.close();
    }
}
