/*
1456. Maximum Number of Vowels in a Substring of Given Length

Given a string s and an integer k, return the maximum number of vowel letters in any substring of s with length k.

*/

package SlidingWindowLessons;

public class MaxVowels {

    private boolean isVowel(char c){
        return "aeiou".indexOf(c) != -1;
    }
    
    public int maxVowels(String s, int k) {
        int left = 0;
        int right = 0;
        int length = s.length();
        int count = 0;
        int maxCount = 0;
        while (right < length) {
            if(isVowel(s.charAt(right))){
                count ++;
            }
            if((right - left + 1) == k){
                maxCount = Math.max(maxCount, count);
                if(isVowel(s.charAt(left))){
                    count --;
                }
                left ++;
            }
            right ++;
        }
        return maxCount;
    }

    public static void main(String args[]){

        String s1 = "abciiidef";
        int k1 = 3;
        String s2 = "aeiou";
        int k2 = 2;
        String s3 = "leetcode";
        int k3 = 3;

        MaxVowels maxVo = new MaxVowels();

        System.out.println(maxVo.maxVowels(s1, k1)); // Expected: 3
        System.out.println(maxVo.maxVowels(s2, k2)); // Expected: 2
        System.out.println(maxVo.maxVowels(s3, k3)); // Expected: 2
    }
    
}
