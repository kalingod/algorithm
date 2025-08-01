package com.wll.leetcode.分类.学习分类.动态规划;

import java.util.Arrays;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/24 15:36
 * @description 给你一个字符串 s 和一个字符串列表 wordDict 作为字典。如果可以利用字典中出现的一个或多个单词拼接出 s 则返回 true。
 * <p>
 * 注意：不要求字典中出现的单词全部都使用，并且字典中的单词可以重复使用。
 * <p>
 * S看作背包容量 W看做物品，
 * dp[i] 表示s.sub(0,i) 能否由dic组成，可以由子问题：j<i，j从0开始尝试直到小于i, dp[i-j]某个子结果是不是true && sub(i,j)在字典里
 */
public class WordBreak {

    public boolean wordBreak(String s, List<String> wordDict) {
        if (s == null || s.isEmpty()) return true;
        int maxLen = 0;

        for (String str : wordDict) {
            if (str.length() > maxLen) maxLen = str.length();
        }

        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        Arrays.fill(dp, false);
        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = Math.max(0, i - maxLen); j <= i; j++) {
                if (dp[j] && wordDict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }
}
