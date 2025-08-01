package com.wll.leetcode.分类.学习分类.栈和队;

import java.util.Stack;

/**
 * @author wuyuele
 * @date 2025/6/19 17:30
 * @description 给你一个字符串数组 tokens ，表示一个根据 逆波兰表示法 表示的算术表达式。
 * <p>
 * 请你计算该表达式。返回一个表示表达式值的整数。
 * <p>
 * 注意：
 * <p>
 * 有效的算符为 '+'、'-'、'*' 和 '/' 。
 * 每个操作数（运算对象）都可以是一个整数或者另一个表达式。
 * 两个整数之间的除法总是 向零截断 。
 * 表达式中不含除零运算。
 * 输入是一个根据逆波兰表示法表示的算术表达式。
 * 答案及所有中间计算结果可以用 32 位 整数表示。
 */
public class EvalRPN {
    public static void main(String[] args) {


    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> tool = new Stack<>();
        for (String c : tokens) {
            if ("+-*/".contains(c)) {
                int n2 = tool.pop();
                int n1 = tool.pop();
                tool.push(calculate(n1, n2, c));
            } else {
                tool.push(Integer.parseInt(c));
            }
        }
        return tool.pop();
    }

    private int calculate(int n1, int n2, String op) {
        switch (op) {
            case "+":
                return n1 + n2;
            case "-":
                return n1 - n2;
            case "*":
                return n1 * n2;
            case "/":
                return n1 / n2;
        }
        throw new RuntimeException("不支持的操作符");
    }

}
