package com.wll.leetcode.level.hard.easy;

public class MammingDistance {
    public static void main(String[] args) {
        //int i = hammingDistance(1, 4);
//        System.out.println(0b100000000000000000000000000000);
//        System.out.println(1<<31);
    }
    public int hammingDistance(int x, int y) {
       return ones(x^y);
    }

    public int ones(int num){
        int counts = 0;
        while (num>0){
            num = num & (num - 1);
            counts++;
        }
        return counts;
    }
}
