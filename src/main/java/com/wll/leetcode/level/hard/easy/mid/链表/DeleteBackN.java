package com.wll.leetcode.level.hard.easy.mid.链表;

import com.wll.leetcode.common.ListNode;
import com.wll.leetcode.common.ListUtils;

/**
 * 删除倒数第N个节点,核心技巧，这里需要用一个虚拟的头节点来处理方便
 */
public class DeleteBackN {
    public static void main(String[] args) {
        //ListNode listNode =new ListNode(1);
        ListNode generate = ListUtils.generate(new int[]{1, 2, 3, 4, 5});
        removeNthFromEnd(generate,2);
    }
    public static ListNode removeNthFromEnd1(ListNode head, int n) {
        ListNode dummyHead = new ListNode();
        dummyHead.next=head;
        ListNode courser = dummyHead;
        int count = 0;
        while (courser!=null){
            count++;
            courser = courser.next;
        }
        int location = count - n -1;
        courser = dummyHead;
        while (location>0){
            courser = courser.next;
            location--;
        }
        courser.next =  courser.next.next;
        return dummyHead.next;
    }

    /**
     * 让一个指针快跑n步，第二个从0开始，快跑到站，第二个刚好差n个
     *
     * @param head
     * @param n
     * @return
     */
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummyHead = new ListNode();
        dummyHead.next = head;
        ListNode frontNode = dummyHead;
        ListNode backNode = dummyHead;

        // 为了找到n节点的前一个，让快节点多走一步，这样back就在在n前一个找到
        for (int i=0;i<n+1;i++){
            frontNode = frontNode.next;
        }
        while (frontNode!=null){
            frontNode=frontNode.next;
            backNode = backNode.next;
        }
        backNode.next=backNode.next.next;
        return dummyHead.next;
    }



}
