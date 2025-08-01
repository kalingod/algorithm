package com.wll.leetcode.level.hard.easy;

import com.wll.leetcode.common.ListNode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GetIntersectionNode {
    public ListNode getIntersectionNode1(ListNode headA, ListNode headB) {
        Map<ListNode, Integer> counts = new HashMap<>();
        if (headA == null || headB == null) {
            return null;
        }
        while (headA != null && headB != null) {
            counts.put(headA, counts.get(headA) == null ? 0 : counts.get(headA) + 1);
            counts.put(headB, counts.get(headB) == null ? 0 : counts.get(headB) + 1);
            if (counts.get(headA) > 1) {
                return headA;
            }
            if (counts.get(headB) > 1) {
                return headB;
            }
            headA = headA.next;
            headB = headB.next;
        }
        return null;
    }

    public ListNode getIntersectionNode2(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }
        while (headA != null) {
            ListNode courserB = headB;
            while (courserB != null) {
                if (courserB == headA) {
                    return headA;
                }
                courserB = courserB.next;
            }
            headA = headA.next;
        }
        return null;
    }

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }
        Set<ListNode> tools = new HashSet<>();
        while (headA != null) {
            tools.add(headA);
            headA = headA.next;
        }
        while (headB != null) {
            if (tools.contains(headB)) {
                return headB;
            }
            tools.add(headB);
            headB = headB.next;
        }
        return null;
    }
}
