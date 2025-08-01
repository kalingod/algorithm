package com.wll.leetcode.level.hard.easy;


import com.wll.leetcode.common.ListNode;
import com.wll.leetcode.common.ListUtils;

public class MergeTwoLists {
    public static void main(String[] args) {
        ListNode one = ListUtils.generate(new int[]{1, 2, 4});
        ListNode two = ListUtils.generate(new int[]{1, 3, 4});
        ListNode result = mergeTwoLists(one, two);
        System.out.println(result);
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        ListNode resultHead = new ListNode();
        ListNode resultTail = resultHead;
        ListNode courser1 = list1;
        ListNode courser2 = list2;
        while (courser1 != null && courser2 != null) {
            if (courser1.val < courser2.val) {
                resultTail.next = courser1;
                courser1 = courser1.next;
            } else {
                resultTail.next = courser2;
                courser2 = courser2.next;
            }
            resultTail = resultTail.next;
        }
        if (courser1 != null) {
            resultTail.next = courser1;
        }
        if (courser2 != null) {
            resultTail.next = courser2;
        }
        return resultHead.next;
    }
}
