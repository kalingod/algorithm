package com.wll.leetcode.分类.学习分类.链表;

import com.wll.leetcode.common.ListNode;

/**
 * @author wuyuele
 * @date 2025/6/16 13:30
 * @description TODO: 简要说明该类的作用
 */

public class MyLinkedList {
    private final ListNode dummyHead;
    private int size;


    public MyLinkedList() {
        dummyHead = new ListNode();
        dummyHead.next = null;
        size = 0;
    }

    public int get(int index) {
        if (index < 0 || index > size) return -1;
        ListNode curr = dummyHead;
        while (index >= 0) {
            curr = curr.next;
            index--;
        }
        return curr.val;
    }

    public void addAtHead(int val) {
        ListNode node = new ListNode(val);
        node.next = dummyHead.next;
        dummyHead.next = node;
        size++;
    }

    public void addAtTail(int val) {
        addAtIndex(size,val);
    }

    public void addAtIndex(int index, int val) {
        if (index < 0 || index > size) return;

        ListNode curr = dummyHead;
        while (index > 0) {
            curr = curr.next;
            index--;
        }

        ListNode node = new ListNode(val);
        node.next = curr.next;
        curr.next = node;
        size++;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index > size - 1) return;
        ListNode curr = dummyHead;
        while (index > 0) {
            curr = curr.next;
            index--;
        }
        curr.next = curr.next.next;
        size--;
    }

    public static void main(String[] args) {
        MyLinkedList myLinkedList = new MyLinkedList();
        myLinkedList.addAtHead(4);
        myLinkedList.addAtHead(1);
        myLinkedList.addAtHead(5);
        myLinkedList.deleteAtIndex(3);

        myLinkedList.addAtHead(7);
        myLinkedList.addAtHead(3);
        myLinkedList.deleteAtIndex(4);

        System.out.println(myLinkedList);
    }



}
