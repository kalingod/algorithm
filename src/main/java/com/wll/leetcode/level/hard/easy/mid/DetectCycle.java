package com.wll.leetcode.level.hard.easy.mid;

import com.wll.leetcode.common.ListNode;
import com.wll.leetcode.common.ListUtils;

import java.util.HashSet;
import java.util.Set;

/**
 * 找到列表成环的位置，核心是算法：快慢指针，第一次相遇后，交换指针，再次相遇必是成环点，可以数学法证明
 * <p>
 * 1.找到
 */
public class DetectCycle {
    public ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) return null;
        ListNode slowNode = head;
        ListNode fastNode = head;

        while (fastNode != null && fastNode.next != null) {
            slowNode = slowNode.next;
            fastNode = fastNode.next.next;
            if (slowNode == fastNode) {
                break;
            }
        }
        if (fastNode == null || fastNode.next == null) {
            return null;
        }
        fastNode = head;
        while (slowNode != fastNode) {
            slowNode = slowNode.next;
            fastNode = fastNode.next;
        }

        return fastNode;
    }

    public ListNode detectCycle1(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        while (head != null) {
            if (visited.contains(head)) {
                return head;
            }
            head = head.next;
        }
        return null;
    }
}
