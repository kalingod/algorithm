package com.wll.leetcode.level.hard.easy.mid;

import java.util.ArrayList;
import java.util.List;

public class Combine {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> path = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        backtraceing(n, k, 1);
        return result;
    }

    public void backtraceing(int n, int k, int startIndex) {
        if (path.size() == k) result.add(new ArrayList<>(path));
        for (int i = startIndex; i <=n; i++) {
            path.add(i);
            backtraceing(n, k, i + 1);
            path.remove(path.size() - 1);
        }

    }

    public static void main(String[] args) {

    }
}
