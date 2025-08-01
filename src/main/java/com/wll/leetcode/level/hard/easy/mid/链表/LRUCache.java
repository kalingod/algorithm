package com.wll.leetcode.level.hard.easy.mid.链表;

import java.util.ArrayList;
import java.util.HashMap;

import java.util.Map;

/**
 * Least Recently Used 最近使用的不要要保留
 * <p>
 * 这是内存置换常见的算法这一，操作系统的虚拟内存管理，不常用的内存会被换出到磁盘上，常用的驻留在内存中
 */


public class LRUCache {

    private Map<Integer, LinkListNode> tools = new HashMap<>();
    int capacity = 0;
    LinkListNode dummyHead;
    LinkListNode dummyTail;
    int size = 0;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.dummyHead = new LinkListNode();
        this.dummyTail = new LinkListNode();
        dummyHead.next = dummyTail;
        dummyTail.pre = dummyHead;
    }

    public int get(int key) {
        LinkListNode linkListNode = tools.get(key);
        if (linkListNode == null) {
            return -1;
        }
        // 移动到头部
        moveToHead(linkListNode);
        return linkListNode.val;
    }

    public void put(int key, int value) {
        // 如果是覆盖，则将节点放到末尾并更新值为value
        LinkListNode linkListNode = tools.get(key);
        if (linkListNode != null) {
            linkListNode.val = value;
            moveToHead(linkListNode);
        } else {
            LinkListNode newNode = new LinkListNode(key, value);
            tools.put(key,newNode);
            if (size < capacity) {
                addToHead(newNode);
                size++;
            } else {
                tools.remove(dummyTail.pre.key);
                removeNode(dummyTail.pre);
                addToHead(newNode);
            }
        }
    }

    private void addToHead(LinkListNode linkListNode){
        linkListNode.pre = dummyHead;
        linkListNode.next = dummyHead.next;
        dummyHead.next.pre = linkListNode;
        dummyHead.next = linkListNode;
    }

    private void addToTail(LinkListNode linkListNode){
        dummyTail.pre.next = linkListNode;
        linkListNode.pre = dummyTail.pre;

        linkListNode.next = dummyTail;
        dummyTail.pre = linkListNode;
    }

    private void removeNode(LinkListNode linkListNode){
        linkListNode.pre.next = linkListNode.next;
        linkListNode.next.pre = linkListNode.pre;
    }

    private void moveToHead(LinkListNode linkListNode){
        removeNode(linkListNode);
        addToHead(linkListNode);
    }


    private LinkListNode removeTail() {
        LinkListNode res = dummyTail.pre;
        removeNode(res);
        return res;
    }


    static class LinkListNode {
        int val;
        int key;
        public LinkListNode next;
        public LinkListNode pre;

        public LinkListNode() {
        }

        public LinkListNode(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }
}
