package com.wll.leetcode.common;

public class ListUtils {
    public static ListNode generate(int[] nums) {
        if (nums == null || nums.length == 0) {
            return null;
        }
        ListNode head = new ListNode();
        ListNode tail = head;
        for (int i = 0; i < nums.length; i++) {
            tail.next = new ListNode(nums[i]);
            tail = tail.next;
        }
        return head.next;
    }
}
