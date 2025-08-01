package com.wll.leetcode.分类.学习分类.栈和队;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * @author wuyuele
 * @date 2025/6/19 16:14
 * @description 请你仅使用两个队列实现一个后入先出（LIFO）的栈，并支持普通栈的全部四种操作（push、top、pop 和 empty）。
 * <p>
 * 实现 MyStack 类：
 * <p>
 * void push(int x) 将元素 x 压入栈顶。
 * int pop() 移除并返回栈顶元素。
 * int top() 返回栈顶元素。
 * boolean empty() 如果栈是空的，返回 true ；否则，返回 false 。
 */
public class MyStack {
    Queue<Integer> queueStore;
    Queue<Integer> queueTool;

    public MyStack() {
        queueStore = new ArrayDeque<>();
        queueTool = new ArrayDeque<>();
    }

    public void push(int x) {
        queueTool.add(x);
        while (!queueStore.isEmpty()) {
            queueTool.offer(queueStore.poll());
        }
        Queue<Integer> temp = queueStore;
        queueStore = queueTool;
        queueTool = temp;
    }

    public int pop() {
        return queueStore.poll();
    }

    public int top() {
        return queueStore.peek();
    }

    public boolean empty() {
        return queueStore.isEmpty();
    }

}
