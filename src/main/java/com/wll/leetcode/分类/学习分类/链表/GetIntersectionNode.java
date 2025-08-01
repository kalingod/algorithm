package com.wll.leetcode.分类.学习分类.链表;

import com.wll.leetcode.common.ListNode;

/**
 * @author wuyuele
 * @date 2025/6/16 21:44
 * @description 给你两个单链表的头节点 headA 和 headB ，请你找出并返回两个单链表相交的起始节点。如果两个链表没有交点，返回 null 。
 */
public class GetIntersectionNode {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode p1 = headA;
        ListNode p2 = headB;
        // null == null = true
        while (p1 != p2) {
            p1 = p1 == null ? headB : p1.next;
            p2 = p2 == null ? headA : p2.next;
        }

        return p1;
    }

    public static void main(String[] args) {
        System.out.println(null==null);
    }
}
