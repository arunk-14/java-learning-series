package StringsLessons;

public class FirstUniqueCharacter {
    
    public int uniqueChar(String s) {
        int[] counts = new int[26];
        for(int i=0; i < s.length(); i++){
            counts[s.charAt(i) - 'a']++;
        }
        for(int j=0; j < s.length(); j++){
            if(counts[s.charAt(j) - 'a'] == 1){
                return j;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        FirstUniqueCharacter sol = new FirstUniqueCharacter();

        String t1 = "leetcode";
        String t2 = "loveleetcode";
        String t3 = "aabb";

        System.out.println("Output 1: \"" + sol.uniqueChar(t1) + "\""); // Expected: 0
        System.out.println("Output 2: \"" + sol.uniqueChar(t2) + "\""); // Expected: 2
        System.out.println("Output 3: \"" + sol.uniqueChar(t3) + "\""); // Expected: -1
    }
}
