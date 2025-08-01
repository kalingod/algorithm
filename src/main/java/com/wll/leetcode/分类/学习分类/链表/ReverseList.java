package com.wll.leetcode.分类.学习分类.链表;

import com.wll.leetcode.common.ListNode;
import com.wll.leetcode.common.ListUtils;

/**
 * @author wuyuele
 * @date 2025/6/16 20:42
 * @description 给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
 */
public class ReverseList {

    public static void main(String[] args) {

        ListNode generate = ListUtils.generate(new int[]{1, 2, 3, 4,});

        ListNode listNode = reverseList(generate);

        System.out.println(listNode);
    }

    public static ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode pre = head;
        ListNode current = head.next;
        while (current != null) {
            ListNode temp = current.next;
            current.next = pre;
            pre = current;
            current = temp;
        }

        head.next = null;
        return current;
    }

}
