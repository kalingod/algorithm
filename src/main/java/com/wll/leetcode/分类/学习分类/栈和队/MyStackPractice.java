package com.wll.leetcode.分类.学习分类.栈和队;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * @author wuyuele
 * @date 2025/6/19 16:40
 * @description 请你仅使用两个队列实现一个后入先出（LIFO）的栈，并支持普通栈的全部四种操作（push、top、pop 和 empty）。
 * <p>
 * 实现 MyStack 类：
 * <p>
 * void push(int x) 将元素 x 压入栈顶。
 * int pop() 移除并返回栈顶元素。
 * int top() 返回栈顶元素。
 * boolean empty() 如果栈是空的，返回 true ；否则，返回 false 。
 */

public class MyStackPractice {
    Queue<Integer> queueStore;

    public MyStackPractice() {
        queueStore = new ArrayDeque<>();
    }

    public void push(int x) {
        queueStore.offer(x);
    }

    public int pop() {
        moveToEndElement();
        return queueStore.poll();
    }

    public int top() {
        moveToEndElement();
        int result = queueStore.peek();
        queueStore.offer(queueStore.poll());
        return result;
    }

    public boolean empty() {
        return queueStore.isEmpty();
    }

    public void moveToEndElement(){
        int size = queueStore.size();
        size--;
        while (size > 0) {
            size--;
            queueStore.offer(queueStore.poll());
        }
    }

}
