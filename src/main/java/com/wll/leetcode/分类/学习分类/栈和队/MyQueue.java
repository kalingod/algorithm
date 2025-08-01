package com.wll.leetcode.分类.学习分类.栈和队;

import java.util.Stack;

/**
 * @author wuyuele
 * @date 2025/6/19 15:54
 * @description 请你仅使用两个栈实现先入先出队列。队列应当支持一般队列支持的所有操作（push、pop、peek、empty）：
 * <p>
 * 实现 MyQueue 类：
 * <p>
 * void push(int x) 将元素 x 推到队列的末尾
 * int pop() 从队列的开头移除并返回元素
 * int peek() 返回队列开头的元素
 * boolean empty() 如果队列为空，返回 true ；否则，返回 false
 */
public class MyQueue {
    private Stack<Integer> stackStore;
    private Stack<Integer> stackTool;

    public MyQueue() {
        stackStore = new Stack<>();
        stackTool = new Stack<>();
    }

    public void push(int x) {
        stackStore.push(x);
    }

    public int pop() {

        while (!stackStore.isEmpty()) {
            stackTool.push(stackStore.pop());
        }
        int result = stackTool.pop();
        while (!stackTool.isEmpty()) {
            stackStore.push(stackTool.pop());
        }
        return result;
    }

    public int peek() {
        while (!stackStore.isEmpty()) {
            stackTool.push(stackStore.pop());
        }
        int result = stackTool.peek();
        while (!stackTool.isEmpty()) {
            stackStore.push(stackTool.pop());
        }
        return result;
    }

    public boolean empty() {
        return stackStore.empty();
    }

}
