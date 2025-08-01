package com.wll.leetcode.level.hard.easy.mid;

import java.util.ArrayList;
import java.util.List;

/**
 * 给定数字n，返回n对的所有的有效的括号
 */
public class AllVaildParentheses {
    public List<String> generateParenthesis(int n) {
        StringBuilder path = new StringBuilder();
        List<String> result = new ArrayList<>();
        backtracing(n, 0, 0, path, result);
        return result;
    }

    public void backtracing(int n, int open, int close, StringBuilder path, List<String> result) {
        if (open == n && close==n){
            result.add(path.toString());
            return;
        }
        if (open < n) {
            path.append('(');
            backtracing(n, open + 1, close, path, result);
            path.deleteCharAt(path.length() - 1);
        }
        if (close < open) {
            path.append(')');
            backtracing(n, open, close + 1, path, result);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
