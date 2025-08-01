package com.wll.leetcode.level.hard.easy;

import com.wll.leetcode.common.ListNode;
import com.wll.leetcode.common.ListUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IsPalindrome {
    public static void main(String[] args) {
        ListNode generate = ListUtils.generate(new int[]{1, 2});
        isPalindrome(generate);

    }
    public static boolean isPalindrome1(ListNode head) {
        if (head==null){
            return false;
        }
        Stack<ListNode> tool =new Stack<>();
        ListNode courser =head;
        while (courser!=null){
            tool.add(courser);
            courser =courser.next;
        }

        courser = head;
        while (courser != null){
            if (tool.pop().val!=courser.val){
                return false;
            }
            courser = courser.next;
        }
        return true;
    }

    public static boolean isPalindrome(ListNode head) {
        if (head == null){
            return false;
        }
        List<ListNode> listNodes =new ArrayList<>();
        ListNode courser =head;

        while (courser!=null){
            listNodes.add(courser);
            courser = courser.next;
        }
        int preIndex = 0;
        int backIndex = listNodes.size()-1;

        // 不能用相等判断，因为奇偶性不同，可能preIndex 和backIndex会错过
        while (preIndex<=backIndex){
            if (listNodes.get(preIndex).val!=listNodes.get(backIndex).val){
                return false;
            }
            preIndex ++;
            backIndex--;
        }
        return true;
    }
}
