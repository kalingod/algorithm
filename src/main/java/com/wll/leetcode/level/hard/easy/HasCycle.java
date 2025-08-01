package com.wll.leetcode.level.hard.easy;

import com.wll.leetcode.common.ListNode;

public class HasCycle {
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }

        ListNode oneStepCourser = head;
        ListNode twoStepCourser = head.next;

        while (oneStepCourser != twoStepCourser) {
            if (twoStepCourser == null || twoStepCourser.next == null) {
                return false;
            }
            oneStepCourser = oneStepCourser.next;
            twoStepCourser = twoStepCourser.next.next;
        }
        return true;
    }
}
