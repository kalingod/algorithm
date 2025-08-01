package com.wll.leetcode.level.hard.easy;

import java.util.ArrayList;
import java.util.List;

public class Ynaghui {
    public static void main(String[] args) {
        int numRows = 3;

        for (int i = 0; i < numRows; ++i) {
            System.out.println("current is:"+i);
        }
    }

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 1; i <= numRows; ++i) {
            List<Integer> lineResult = new ArrayList<>();
            for (int j = 1; j <= i; ++j) {
                if (j == 0 || j == i) {
                    lineResult.add(1);
                } else {
                    lineResult.add(result.get(i - 1).get(j - 1) + result.get(i - 1).get(j));
                }
            }
        }
        return result;
    }

}
