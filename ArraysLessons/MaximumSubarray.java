package ArraysLessons;
import java.util.*;

// Pattern: Kadane's Algorithm (Running Subarray Sum) | Time: O(N) | Space: O(1)
public class MaximumSubarray {

    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];
        for(int i=1; i < nums.length; i++){
            if(currentSum < 0){
                currentSum = nums[i];
            } else {
                currentSum = currentSum + nums[i];
            }

            if(currentSum > maxSum){
                maxSum = currentSum;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        MaximumSubarray sol = new MaximumSubarray();

        System.out.println("Output 1: " + sol.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // Expected: 6
        System.out.println("Output 2: " + sol.maxSubArray(new int[]{1})); // Expected: 1
        System.out.println("Output 3: " + sol.maxSubArray(new int[]{-3, -1, -2})); // Expected: -1
    }
}