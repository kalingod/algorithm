package com.wll.leetcode.分类.学习分类.链表;

import com.wll.leetcode.common.ListNode;
import com.wll.leetcode.common.ListUtils;

/**
 * @author wuyuele
 * @date 2025/6/16 21:02
 * @description 给你一个链表，两两交换其中相邻的节点，并返回交换后链表的头节点。你必须在不修改节点内部的值的情况下完成本题（即，只能进行节点交换）。
 * <p>
 * 链表头部会发生变化的时，且需要返回链表的头部，可以考虑使用一个虚拟的链表head
 */
public class SwapPairs {

    public static void main(String[] args) {
        ListNode generate = ListUtils.generate(new int[]{1, 2, 3, 4,});
        ListNode listNode = swapPairs(generate);

        System.out.println(listNode);

    }

    public static ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode dummyHead = new ListNode();
        dummyHead.next = head;
        ListNode coursor = dummyHead;
        while (coursor.next != null && coursor.next.next != null) {
            ListNode temp1 = coursor.next;
            ListNode temp2 = coursor.next.next;
            temp1.next = temp2.next;
            temp2.next = temp1;
            coursor.next = temp2;
            coursor = temp1;
        }
        return dummyHead.next;
    }

}
