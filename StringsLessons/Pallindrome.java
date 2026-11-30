package StringsLessons;

import java.util.Scanner;

public class Pallindrome {

    public Boolean isPalindrome(String s){
        int left = 0;
        int right = s.length() - 1;
        while (left<right) {
        
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left ++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right --;
            }

           if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
            return false;
           }
           left ++;
           right --;
        }
        return true;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the input text: ");
        String textInput = sc.nextLine();

        Pallindrome pl = new Pallindrome();
        pl.isPalindrome(textInput);
        System.out.println("Reversed: "+textInput);
    }
}
