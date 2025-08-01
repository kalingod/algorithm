package com.wll.leetcode.level.hard.easy.mid.链表;


import com.wll.leetcode.common.ListNode;

/**
 * 两数相加，核心思路模拟人手动加的过程
 */
public class AddTowNum {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummyHead = new ListNode();
        ListNode dummyTail = dummyHead;

        if (l1 == null) return l2;
        if (l2 == null) return l1;
        int carry = 0;
        while (l1 != null || l2 != null) {
            int value1 = l1 != null ? l1.val : 0;
            int value2 = l2 != null ? l2.val : 0;
            int sum = value1 + value2 + carry;
            carry = sum / 10;
            dummyTail.next = new ListNode(sum % 10);
            dummyTail = dummyTail.next;
            if (l1!=null){
                l1=l1.next;
            }
            if (l2!=null){
                l2=l2.next;
            }
        }
        if (carry>0){
            dummyTail.next=new ListNode(1);
        }
        return dummyHead.next;
    }
}
