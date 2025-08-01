package com.wll.leetcode.level.hard.easy;

public class MaxProfit {
    public static void main(String[] args) {

    }

    public int maxProfit(int[] prices) {
        if (prices.length <= 1) {
            return 0;
        }
        int lowestPrice = prices[0];
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] - lowestPrice > maxProfit) {
                maxProfit = prices[i] - lowestPrice;
            }
            if (lowestPrice > prices[i]) {
                lowestPrice = prices[i];
            }
        }
        return maxProfit;
    }
}
