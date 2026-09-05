package keshav.leetcode;

public class StockBuySell2 {
    static void main() {
        int[] prices ={7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }
    static int maxProfit(int[] prices) {
        // [7,1,5,3,6,4]
        int buy = Integer.MAX_VALUE;
        int profit = 0;
        for(int price : prices){
            if(price < buy){
                buy = price;
            }
            int currentProfit = price - buy;
            if(currentProfit > profit){
                profit = profit + currentProfit;
                buy = Integer.MAX_VALUE;
            }
        }
        return profit;
    }
}
