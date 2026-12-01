package SlidingWindowLessons;

import java.lang.reflect.Array;
import java.util.Arrays;

public class PermutationString {
    
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        int k = s1.length();
        int[] windowCounts = new int[26];
        int[] s1Counts = new int[26];
        int j = 0;
        int i= 0;
        for (int idx = 0; idx < s1.length(); idx++) {
            s1Counts[s1.charAt(idx) - 'a']++;
        }       
        while (j<s2.length()){
            windowCounts[s2.charAt(j) - 'a'] ++;
            if(j-i+1 == k){
                if (Arrays.equals(s1Counts, windowCounts)) return true;
                windowCounts[s2.charAt(i) - 'a']--;
                i ++;
            }
            j ++;
        }
        return false;
    }
    public static void main(String argts[]){
        PermutationString ps = new PermutationString();

        String s1 = "ab";
        String s2 = "eidbaooo";
        String s3 = "eidboaoo";

        System.out.println("Output 1: \"" + ps.checkInclusion(s1, s2) + "\""); // Expected: true
        System.out.println("Output 2: \"" + ps.checkInclusion(s1, s3) + "\""); // Expected: false
        
    }
}

