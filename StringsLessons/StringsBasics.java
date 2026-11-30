package StringsLessons;

import java.util.Scanner;

public class StringsBasics {
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first name: ");
        String firstName = sc.nextLine();
        System.out.println("Your first name is: "+firstName);
        System.out.println("Your last name: ");
        String lastName = sc.nextLine();
        System.out.println("Your last name is: "+lastName);

        // Concatination : first_name + last_name
        String fullName = firstName+" "+lastName;
        System.out.println("Your full name is: "+fullName);
        System.out.println("your name length is: "+fullName.length());

        //charAt
        for(int i=0; i < fullName.length(); i++){
            System.out.println("Character at position "+ i + "is: "+fullName.charAt(i));
        }

        //sub string
        String sentence = "My name is tony";
        String name = sentence.substring(11, sentence.length());
        System.out.println("Substring: "+name);
       
        //comapreTo
        // name1 > name2 : +ve value
        // name1 == name2 : 0
        // name1 < name2 : -ve value

        String name1 = "Tony";
        String name2 = "Tony";
        String name3 = "tony";

        if(name1.compareTo(name2)==0){
            System.out.println("Strings are equal");
        } else if (name1.compareTo(name2) > 0){
            System.out.println("name1 is greater than name2");
        } else{
             System.out.println("name1 is less than name2");
        }
        if(name1.compareTo(name3)==0){
            System.out.println("Strings are equal");
        } else if (name1.compareTo(name3) > 0){
            System.out.println("name1 is greater than name3");
        } else{
             System.out.println("name1 is less than name3");
        }
        if(name1.compareToIgnoreCase(name3)==0){
            System.out.println("Strings are equal");
        } else if (name1.compareToIgnoreCase(name3) > 0){
            System.out.println("name1 is greater than name3");
        } else{
             System.out.println("name1 is less than name3");
        }
    }
}
