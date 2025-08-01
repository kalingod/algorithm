package com.wll.leetcode.分类.学习分类.栈和队;

import sun.text.normalizer.CharacterIteratorWrapper;

import java.util.Stack;

/**
 * @author wuyuele
 * @date 2025/6/19 16:09
 * @description 练习
 */
public class MyQueuePractice {
    Stack<Integer> stackIn;
    Stack<Integer> stackOut;
    public MyQueuePractice() {
        stackIn = new Stack<>();
        stackOut = new Stack<>();
    }
    public void push(int x) {
        stackIn.push(x);
    }
    public int pop() {
        dumpIfNecessary();
        return stackOut.pop();

    }
    public int peek() {
        dumpIfNecessary();
        return stackOut.peek();
    }
    public boolean empty() {
        return stackIn.empty() && stackOut.empty();
    }
    public void dumpIfNecessary() {
        if (!stackOut.isEmpty()) return;
        while (!stackIn.isEmpty()) {
            stackOut.push(stackIn.pop());
        }
    }
}
