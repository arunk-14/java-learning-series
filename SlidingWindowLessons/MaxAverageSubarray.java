package SlidingWindowLessons;

import StringsLessons.FirstUniqueCharacter;

public class MaxAverageSubarray {
    public double findMaxAverage(int[] nums, int k) {
        
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        int j = 0;
        int i = 0;
        while (j<nums.length) {
            sum += nums[j];
            if(j - i + 1 == k){
                maxSum = Math.max(maxSum, sum);
                sum -= nums[i];
                i ++;
            } 
            j ++;
        }
        return (double) maxSum/k;
    }       

    public static void main(String argts[]){
        MaxAverageSubarray maxav = new MaxAverageSubarray();

        int[] nums1 = {1,12,-5,-6,50,3};
        int k1 = 4;
        int[] nums2 = {5};
        int k2 = 1;

        System.out.println("Output 1: \"" + maxav.findMaxAverage(nums1, k1) + "\""); // Expected: 12.75000
        System.out.println("Output 2: \"" + maxav.findMaxAverage(nums2, k2) + "\""); // Expected: 5.00000
        
    }

}
