package com.wll.leetcode.分类.学习分类.链表;

import com.wll.leetcode.common.ListNode;

/**
 * @author wuyuele
 * @date 2025/6/16 12:47
 * @description 给你一个链表的头节点 head 和一个整数 val ，请你删除链表中所有满足 Node.val == val 的节点，并返回 新的头节点 。
 * <p>
 * 因为是单向链表，所以要操作某个节点，要拿到前一个节点的指针，但是头节点特殊没有前一个节点，所以这里两种方式
 * 1.特殊处理头节点，如果头节点需要删除，特殊删除头
 * 2.给一个虚拟的头，全部统一操作
 */
public class RemoveElements {
    public ListNode removeElements1(ListNode head, int val) {
        ListNode dummyHead = new ListNode();
        dummyHead.next = head;
        ListNode current = dummyHead;
        while (current.next != null) {
            if (current.next.val == val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return dummyHead.next;
    }

    public ListNode removeElements2(ListNode head, int val) {
        while (head != null && head.val == val) {
            head = head.next;
        }

        if (head == null) {
            return head;
        }
        ListNode current = head;
        while (current.next != null) {
            if (current.next.val == val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    public ListNode removeElements(ListNode head, int val) {

        if (head != null) {
            head.val = 999;
        }
        return head;
    }
}
