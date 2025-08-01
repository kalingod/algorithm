package com.wll.leetcode.分类.学习分类.贪心;

/**
 * @author wuyuele
 * @date 2025/7/6 23:20
 * @description 给你一个整数数组 prices ，其中 prices[i] 表示某支股票第 i 天的价格。
 * <p>
 * 在每一天，你可以决定是否购买和/或出售股票。你在任何时候 最多 只能持有 一股 股票。你也可以先购买，然后在 同一天 出售。
 * <p>
 * 返回 你能获得的 最大 利润 。
 * <p>
 * 每一天假设今天卖了，如果是之前的某某一天最低买的就好了的马后炮的方式买
 */
public class MaxProfit {
    public int maxProfit(int[] prices) {
        int max = 0;
        for (int i = 1; i < prices.length; i++) {
            max += Math.max(0, prices[i] - prices[i - 1]);
        }
        return max;
    }
}
