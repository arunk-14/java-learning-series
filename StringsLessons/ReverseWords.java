package StringsLessons;

// Pattern: Backward Two-Pointer Scan + StringBuilder | Time: O(N) | Space: O(N)
public class ReverseWords {

    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        int i = s.length() - 1;
        while(i>=0){
            while (i >= 0 && s.charAt(i) == ' ') i--;
            if (i < 0) break;

            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') i--;

            if (sb.length() > 0) sb.append(' ');
            sb.append(s, i + 1, end + 1);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        ReverseWords sol = new ReverseWords();

        System.out.println("\"" + sol.reverseWords("the sky is blue") + "\"");   // Expected: "blue is sky the"
        System.out.println("\"" + sol.reverseWords("  hello world  ") + "\"");   // Expected: "world hello"
        System.out.println("\"" + sol.reverseWords("a good   example") + "\"");  // Expected: "example good a"
    }
}