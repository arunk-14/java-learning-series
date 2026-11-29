package ArraysLessons;
/* Defining an array
type[] arrayName = new type[size];
     or
type arrayName[] = new type[size];
*/ 
 import java.util.*;

 public class Arraysbasics {
    public static void main(String args[]){
        System.out.println("Marks array with predefined values");
        // int marks[] = {90, 91, 950}; or
        int[] marks = new int[3];
        marks[0] = 90;
        marks[1] = 91;
        marks[2] = 95;

        // System.out.println(marks); this will print the array location in memory

        //printing values inside array : arrayName[index of which value needs to be print]
        System.out.println("Printing values of Marks array");
        for(int i=0; i < marks.length; i++){
            System.out.println(marks[i]);
        }

        System.out.println("Numbers array with value getting initialized by user input");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] numbers = new int[size];

        for(int j=0; j < numbers.length; j++){
            System.out.println("Enter element "+(j+1)+" of array");
            Scanner scnum = new Scanner(System.in);
            numbers[j] = scnum.nextInt();
        }

        System.out.println("Printing values of numbers array");
        for(int k=0; k < numbers.length; k++){
            System.out.println(numbers[k]);
        }
    }
 }