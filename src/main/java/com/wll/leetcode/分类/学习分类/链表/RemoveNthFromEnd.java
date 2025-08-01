package com.wll.leetcode.分类.学习分类.链表;

import com.wll.leetcode.common.ListNode;

/**
 * @author wuyuele
 * @date 2025/6/16 21:36
 * @description 给你一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。
 */
public class RemoveNthFromEnd {
    public static ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode dummyHead = new ListNode();
        dummyHead.next = head;
        ListNode fast = head;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }
        ListNode current = dummyHead;
        while (fast != null) {
            fast = fast.next;
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
        return dummyHead.next;
    }

}
