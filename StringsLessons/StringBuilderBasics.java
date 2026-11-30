package StringsLessons;

package StringsLessons;

public class StringBuilderBasics {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Tony");

        // 1. Read character & length (same as String)
        System.out.println("Char at 0: " + sb.charAt(0));
        System.out.println("Length: " + sb.length());

        // 2. Mutate character in-place (O(1) - impossible on String)
        sb.setCharAt(0, 'P');
        System.out.println("After setCharAt: " + sb); // Pony

        // 3. Insert & Delete
        sb.insert(0, 'S');
        System.out.println("After insert: " + sb); // SPony

        sb.delete(0, 1); // deletes start index (inclusive) to end index (exclusive)
        System.out.println("After delete: " + sb); // Pony

        // 4. Append at the end (O(1) amortized - most used in DSA)
        sb.append(" Stark");
        System.out.println("After append: " + sb); // Pony Stark

        // 5. Reverse in-place & convert back to String
        sb.reverse();
        String result = sb.toString();
        System.out.println("Reversed String: " + result); // kratS ynoP
    }
}
