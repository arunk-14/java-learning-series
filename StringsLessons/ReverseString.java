package StringsLessons;

import java.util.Scanner;

public class ReverseString {
    
    public StringBuilder reverse(StringBuilder textInput){

            int left = 0;
            int right = textInput.length() - 1;
            while (left<right) {
                char temp = textInput.charAt(left);
                textInput.setCharAt(left, textInput.charAt(right));
                textInput.setCharAt(right, temp);
                left ++;
                right --;
            }
        return textInput;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the input text: ");
        StringBuilder textInput = new StringBuilder(sc.nextLine());

        ReverseString rs = new ReverseString();
        rs.reverse(textInput);
        System.out.println("Reversed: "+textInput);
    }
}
