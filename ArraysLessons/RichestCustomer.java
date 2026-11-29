package ArraysLessons;
// Pattern: 2D Matrix Row-Sum Traversal | Time: O(R * C) | Space: O(1)
public class RichestCustomer {

    public int maximumWealth(int[][] accounts) {
        int maxWealth = 0;
        int currentWealth = 0;
        for(int i=0; i < accounts.length; i++){
            for(int j=0; j < accounts[i].length; j++){
                currentWealth += accounts[i][j];
            }
            if(maxWealth < currentWealth){
                maxWealth = currentWealth;
            }
            currentWealth = 0;
        }
        return maxWealth;
    }

    public static void main(String[] args) {
        RichestCustomer sol = new RichestCustomer();

        int[][] accounts1 = {{1, 5}, {7, 3}, {3, 5}};
        System.out.println("Output 1: " + sol.maximumWealth(accounts1)); // Expected: 10

        int[][] accounts2 = {{2, 8, 7}, {7, 1, 3}, {1, 9, 5}};
        System.out.println("Output 2: " + sol.maximumWealth(accounts2)); // Expected: 17
    }
}