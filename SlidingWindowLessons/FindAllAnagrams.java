package SlidingWindowLessons;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllAnagrams {

    public List<Integer> findAnagrams(String s, String p) {
        int[] totalCount = new int[26];
        int[] pCount = new int[26];
        List<Integer> list = new ArrayList<>();
        int i = 0;
        int j = 0;
        int k = p.length();

        for(int idx=0; idx < p.length(); idx++){
            pCount[p.charAt(idx) - 'a'] ++;
        }
        while (j<s.length()) {
            totalCount[s.charAt(j) - 'a'] ++;
            if(j-i+1 == k){
                if(Arrays.equals(pCount, totalCount)){
                    list.add(i);
                }
                totalCount[s.charAt(i) - 'a'] --;
                i ++;
            }
            j ++;
        }

        return list;
    }

    public static void main(String argts[]){
        FindAllAnagrams fa = new FindAllAnagrams();

        String s1 = "cbaebabacd";
        String p1 = "abc";
        String s2 = "abab";
        String p2 = "ab";

        System.out.println("Output 1: \"" + fa.findAnagrams(s1, p1) + "\""); // Expected: [0,6]
        System.out.println("Output 2: \"" + fa.findAnagrams(s2, p2) + "\""); // Expected: [0,1,2]
        
    }
}
// Given two strings s and p, return an array of all the start indices of p's anagrams in s. You may return the answer in any order.

 