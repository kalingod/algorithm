//package com.wll.leetcode.mid.链表;
//
//import com.wll.leetcode.common.ListNode;
//import com.wll.leetcode.common.ListUtils;
//
//import java.util.Arrays;
//import java.util.List;
//
///**
// * 排序链表
// */
//public class SortList {
//    public static void main(String[] args) {
//        ListNode generate = ListUtils.generate(new int[]{4, 2, 1, 3});
//        ListNode listNode = sortList(generate);
//        System.out.println(listNode);
//
//
//    }
//
//    public static ListNode sortList2(ListNode head) {
//        ListNode dummyHead = new ListNode();
//        ListNode current = head;
//        while (current != null) {
//            ListNode pre = dummyHead;
//            while (pre.next != null && pre.next.val < current.val) {
//                pre = pre.next;
//            }
//
//            ListNode next = current.next;
//            current.next = pre.next;
//            pre.next = current;
//            current = next;
//        }
//        return dummyHead.next;
//
//    }
//
//    public static ListNode sortList(ListNode head) {
//       return helper(head, null);
//    }
//
//    public static ListNode helper(ListNode head,ListNode tail) {
//        if (head==null) return head;
//        if (head.next==tail){
//            head.next =null;
//            return head;
//        }
//        ListNode slow = head;
//        ListNode fast = head;
//        while (fast!=tail){
//            slow =slow.next;
//            fast =fast.next;
//            if (fast!=tail){
//                fast = fast.next;
//            }
//        }
//
//        ListNode mid = slow;
//
//        ListNode l1 = helper(head,mid);
//        ListNode l2 = helper(mid,tail);
//        return mergeSorted(l1, l2);
//    }
//    public  static ListNode mergeSorted(ListNode l1, ListNode l2) {
//        if (l1 == null) return l2;
//        if (l2 == null) return l1;
//        ListNode dummyHead = new ListNode();
//        ListNode dummyTail = dummyHead;
//        while (l1 != null && l2 != null) {
//            if (l1.val < l2.val) {
//                dummyTail.next = l1;
//                l1 = l1.next;
//            } else {
//                dummyTail.next = l2;
//                l2 = l2.next;
//            }
//            dummyTail = dummyTail.next;
//        }
//        if (l1 != null) {
//            dummyTail.next = l1;
//        }
//        if (l2 != null) {
//            dummyTail.next = l2;
//        }
//        return dummyHead.next;
//    }
//
//
//    public ListNode sortList(ListNode head) {
//        // 递归终止条件：链表为空或只有一个节点
//        if (head == null || head.next == null) {
//            return head;
//        }
//
//        // 找到链表的中点
//        ListNode mid = findMiddle(head);
//        ListNode rightHead = mid.next; // 右半部分的头节点
//        mid.next = null; // 断开链表
//
//        // 递归排序左半部分和右半部分
//        ListNode left = sortList(head);
//        ListNode right = sortList(rightHead);
//
//        // 合并两个有序链表
//        return mergeTwoLists(left, right);
//    }
//
//    // 找到链表的中点（快慢指针法）
//    private ListNode findMiddle(ListNode head) {
//        ListNode slow = head;
//        ListNode fast = head.next; // fast 从 head.next 开始，确保 slow 指向中点或左中点
//        while (fast != null && fast.next != null) {
//            slow = slow.next;
//            fast = fast.next.next;
//        }
//        return slow;
//    }
//
//    // 合并两个有序链表
//    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
//        ListNode dummy = new ListNode(-1); // 虚拟头节点
//        ListNode curr = dummy;
//
//        while (l1 != null && l2 != null) {
//            if (l1.val < l2.val) {
//                curr.next = l1;
//                l1 = l1.next;
//            } else {
//                curr.next = l2;
//                l2 = l2.next;
//            }
//            curr = curr.next;
//        }
//
//        // 将剩余的链表接上
//        if (l1 != null) {
//            curr.next = l1;
//        }
//        if (l2 != null) {
//            curr.next = l2;
//        }
//
//        return dummy.next;
//    }
//}
