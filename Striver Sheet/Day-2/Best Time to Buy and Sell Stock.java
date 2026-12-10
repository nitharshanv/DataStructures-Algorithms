/*
Best Time to Buy and Sell Stock
===============================

Given an array prices, choose one day to buy and a later day to sell to maximize profit.
Return 0 if no profit can be made.
*/

class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int r = 1;
        int maxprofit = 0;

        while (r < prices.length) {
            int profit = prices[r] - prices[l];
            if (profit > 0) {
                maxprofit = Math.max(profit, maxprofit);
            } else {
                l = r;
            }
            r++;
        }

        return maxprofit;
    }
}
