package com.wll.leetcode.分类.学习分类.回溯;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/4 16:22
 * @description 给你一个字符串 s，请你将 s 分割成一些 子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案
 * <p>
 * 思路：全量尝试切割位置，然后判断是否适是回文
 */
public class Partition {


    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        backtracing(s, 0, new ArrayList<>(), result);
        return result;
    }

    public void backtracing(String s, int start, List<String> path, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < s.length(); i++) {
            if (check(s, start, i)) {
                path.add(s.substring(start, i + 1));
                backtracing(s, i + 1, path, result);
                path.remove(path.size() - 1);
            }
        }
    }

    public boolean check(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

}
