package com.wll.leetcode.分类.学习分类.栈和队;

import java.util.Stack;

/**
 * @author wuyuele
 * @date 2025/6/19 17:11
 * @description 给出由小写字母组成的字符串 s，重复项删除操作会选择两个相邻且相同的字母，并删除它们。
 * <p>
 * 在 s 上反复执行重复项删除操作，直到无法继续删除。
 * <p>
 * 在完成所有重复项删除操作后返回最终的字符串。答案保证唯一。
 * <p>
 * <p>
 * 有点像消消乐
 */
public class RemoveDuplicates {
    public static void main(String[] args) {
        String result = removeDuplicates1("abbaca");
        System.out.println(result);
    }

    public static String removeDuplicates1(String s) {
        if (s == null || s.length() <= 1) return s;
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (!stack.isEmpty() && stack.peek() == c) {
                stack.pop();
                continue;
            }
            stack.push(c);
        }
        StringBuilder str = new StringBuilder();
        Stack<Character> tool = new Stack<>();
        while (!stack.isEmpty()) {
            tool.push(stack.pop());
        }
        while (!tool.isEmpty()) {
            str.append(tool.pop());
        }
        return str.toString();
    }


    public static String removeDuplicates(String s) {
        StringBuilder str = new StringBuilder();
        int top = -1;
        for (char c : s.toCharArray()) {
            if (str.length() > 0 && str.charAt(top) == c) {
                str.deleteCharAt(top);
                top--;
            } else {
                str.append(c);
                top++;
            }
        }
        return str.toString();
    }

}
