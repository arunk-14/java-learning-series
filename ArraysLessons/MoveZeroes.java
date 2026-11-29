package ArraysLessons;
import java.util.*;

// Pattern: Two Pointers (In-Place Read/Write) | Time: O(N) | Space: O(1)
public class MoveZeroes {

    public void moveZeroes(int[] nums) {
        int write = 0;
        for(int read=0; read < nums.length; read++){
            if(nums[read] != 0){
                nums[write] = nums[read];
                write ++;
            }
        }
        for (int i = write; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    public static void main(String[] args) {
        MoveZeroes sol = new MoveZeroes();

        int[] nums1 = {0, 1, 0, 3, 12}; 
        sol.moveZeroes(nums1);
        System.out.println("Output 1: " + Arrays.toString(nums1)); // Expected: [1, 3, 12, 0, 0]
        int[] nums2 = {0};
        sol.moveZeroes(nums2);
        System.out.println("Output 2: " + Arrays.toString(nums2)); // Expected: [1, 3, 12, 0, 0] // Expected: [0]
    }
}