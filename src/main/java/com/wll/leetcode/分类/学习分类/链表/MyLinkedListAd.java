package com.wll.leetcode.分类.学习分类.链表;

import com.wll.leetcode.common.ListNode;

/**
 * @author wuyuele
 * @date 2025/6/16 14:36
 * @description TODO: 简要说明该类的作用
 */
public class MyLinkedListAd {
    private ListNode[] arr;
    private int size = 0;
    private int headIndex = 0;

    public MyLinkedListAd() {
        arr = new ListNode[8];
        headIndex = arr.length / 2;
    }

    public int get(int index) {
        if (index < 0 || index > size) return -1;
        return arr[index + headIndex].val;
    }

    public void addAtHead(int val) {
        if (headIndex == 0) {


        }
    }


    public void resize() {
        ListNode[] newArr = new ListNode[arr.length << 1];


        copyRange(arr,newArr,0,arr.length,arr.length);
    }

    /**
     * 从source 的startSource复制到size个到新数组的startEnd开始的位置
     *
     * @param source
     * @param target
     * @param startSource
     * @param size
     * @param startTarget
     */
    private void copyRange(ListNode[] source, ListNode[] target, int startSource, int size, int startTarget) {
        // 简单实现，跳过合法性检测
        for (int i = 0; i < size; i++) {
            target[i + startTarget] = source[i + startSource];
        }
    }
}
