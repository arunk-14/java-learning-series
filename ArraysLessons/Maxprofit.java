package ArraysLessons;
import java.util.*;


public class Maxprofit {
    
    static int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        for(int i=1; i < prices.length; i++){
            int currentPrice = prices[i];
            minPrice = Math.min(minPrice, currentPrice);
            maxProfit = Math.max(maxProfit, (currentPrice - minPrice));
        }
        return maxProfit;
    }

    public static void main(String args[]){
      int[] pricesone = {7,1,5,3,6,4};
      int[] pricestwo = {7,6,4,3,1};
      System.out.println("Output 1: " + maxProfit(pricesone)); // Expected: 5
      System.out.println("Output 2: " + maxProfit(pricestwo)); // Expected: 0
    }
}
