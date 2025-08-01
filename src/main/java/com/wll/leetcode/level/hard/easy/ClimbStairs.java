package com.wll.leetcode.level.hard.easy;

public class ClimbStairs {
    public int climbStairs(int n) {
        if (n ==1){
            return 1;
        }
        int oneStair = 1;
        int twoStair = 2;
        int current = oneStair;
        int next = twoStair;
        for (int i = 1; i <= n - 2; i++) {
            int temp = current + next;
            current = next;
            next = temp;
        }
        return next;
    }
}
