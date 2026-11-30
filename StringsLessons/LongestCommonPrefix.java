package StringsLessons;

// Pattern: Vertical Character-by-Character Scanning | Time: O(S) | Space: O(1)
public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        for(int i=0; i<strs[0].length(); i++){
            char c = strs[0].charAt(i);
            for(int j=1; j<strs.length; j++){
                if((strs[j].length() == i) || (strs[j].charAt(i) != c)){
                    return strs[0].substring(0, i);
                } 
            }

        }
        return strs[0];
    }

    public static void main(String[] args) {
        LongestCommonPrefix sol = new LongestCommonPrefix();

        String[] t1 = {"flower", "flow", "flight"};
        String[] t2 = {"dog", "racecar", "car"};
        String[] t3 = {"ab", "a"};

        System.out.println("Output 1: \"" + sol.longestCommonPrefix(t1) + "\""); // Expected: "fl"
        System.out.println("Output 2: \"" + sol.longestCommonPrefix(t2) + "\""); // Expected: ""
        System.out.println("Output 3: \"" + sol.longestCommonPrefix(t3) + "\""); // Expected: "a"
    }
}