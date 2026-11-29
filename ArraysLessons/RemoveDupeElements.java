package ArraysLessons;
public class RemoveDupeElements {

    public int removeDuplicates(int[] nums) {
        int k=1;
        for(int i=1; i < nums.length; i++){
            if(nums[i] != nums[i-1]){
                nums[k] = nums[i];
                k ++;
            }
        }
        return k;
    }

    public static void main(String[] args) {
        RemoveDupeElements sol = new RemoveDupeElements();

        System.out.println("Output 1: " + sol.removeDuplicates(new int[]{1,1,2})); // Expected: 2
        System.out.println("Output 2: " + sol.removeDuplicates(new int[]{0,0,1,1,1,2,2,3,3,4})); // Expected: 5
    }
}
