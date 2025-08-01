package com.wll.leetcode.level.hard.easy.mid.链表;

import com.wll.leetcode.common.ListNode;

/**
 * 给你一个链表，两两交换其中相邻的节点，并返回交换后链表的头节点。你必须在不修改节点内部的值的情况下完成本题（即，只能进行节点交换）。
 */
public class SwapPairs {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode dummyHead = new ListNode();
        dummyHead.next = head;
        ListNode courser = dummyHead;
        while (courser.next != null && courser.next.next != null) {
            ListNode temp1 = courser.next;
            ListNode temp2 = courser.next.next;
            temp1.next = temp2.next;
            temp2.next = temp1;
            courser.next = temp2;
            courser = courser.next.next;
        }
        return dummyHead.next;
    }
}
