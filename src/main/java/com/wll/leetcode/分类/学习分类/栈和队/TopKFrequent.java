package com.wll.leetcode.分类.学习分类.栈和队;

import java.awt.peer.PanelPeer;
import java.util.*;

/**
 * @author wuyuele
 * @date 2025/6/23 16:00
 * @description 给你一个整数数组 nums 和一个整数 k ，请你返回其中出现频率前 k 高的元素。你可以按 任意顺序 返回答案。
 */
public class TopKFrequent {

    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Map.Entry<Integer, Integer>> priorityQueue = new PriorityQueue<>(
                Comparator.comparingInt(Map.Entry::getValue)
        );
        Map<Integer, Integer> fre = new HashMap<>();
        for (int i :nums) {
            fre.put(i, fre.getOrDefault(i, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : fre.entrySet()) {
            priorityQueue.offer(e);
            if (priorityQueue.size() > k) {
                priorityQueue.poll();
            }
        }
        int[] result = new int[k];
        int index = 0;
        while (!priorityQueue.isEmpty()) {
            result[index++] = priorityQueue.poll().getKey();

        }
        return result;
    }

}
