package StringsLessons;

// Pattern: Frequency Array Counting (ASCII Offset) | Time: O(N) | Space: O(1)
public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] counts = new int[26];
        for(int i=0; i < s.length(); i++){
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
        }

        for(int count: counts){
            if(count != 0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        ValidAnagram sol = new ValidAnagram();

        System.out.println("Output 1: " + sol.isAnagram("anagram", "nagaram")); // Expected: true
        System.out.println("Output 2: " + sol.isAnagram("rat", "car")); // Expected: false
        System.out.println("Output 3: " + sol.isAnagram("ab", "a")); // Expected: false
    }
}