/*
2379. Minimum Recolors to Get K Consecutive Black Blocks

You are given a 0-indexed string blocks of length n, where blocks[i] is either 'W' or 'B', representing the color of the ith block. 
The characters 'W' and 'B' denote the colors white and black, respectively.

You are also given an integer k, which is the desired number of consecutive black blocks.

In one operation, you can recolor a white block such that it becomes a black block.

Return the minimum number of operations needed such that there is at least one occurrence of k consecutive black blocks.

*/


package SlidingWindowLessons;

public class MinimumRecolors {

    public int minimumRecolors(String blocks, int k) {

        int length = blocks.length();
        int left = 0;
        int right = 0;
        int wCount = 0;
        int minReplacements = k;
        while (right < length) {
            if(blocks.charAt(right) == 'W'){
                wCount ++;
            }
            if((right-left + 1) == k){
                minReplacements = Math.min(minReplacements, wCount);
                if(blocks.charAt(left) == 'W') {
                    wCount --;
                }
                left ++;
            }
            right ++; 
        }
        return minReplacements;
    }

    public static void main(String args[]){

        String blocks1 = "WBBWWBBWBW";
        int k1 = 7;
        String blocks2 = "WBWBBBW";
        int k2 = 2;

        MinimumRecolors minCo = new MinimumRecolors();

        System.out.println(minCo.minimumRecolors(blocks1, k1)); // Expected: 3
        System.out.println(minCo.minimumRecolors(blocks2, k2)); // Expected: 0

    }
    
}

