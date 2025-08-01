package com.wll.leetcode.level.hard.easy;

public class CountBits {
    public static void main(String[] args) {

    }

    public int[] countBits1(int n) {
        int[] result = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            result[i] =  ones(i);
        }
        return result;
    }

    public int ones(int num) {
        int count = 0;
        while (num > 0) {
            count = count + (num & 1);
            num = num >> 1;
        }
        return count;
    }

//    public int[] countBits(int n) {
//
//    }

    public int ones1(int num) {
        int count = 0;
        while (num > 0) {
            num = num & (num - 1);
            count++;
        }
        return count;
    }
}
