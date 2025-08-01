package com.wll.leetcode.分类.学习分类.贪心;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author wuyuele
 * @date 2025/7/8 23:18
 * @description
 *
 * 假设有打乱顺序的一群人站成一个队列，数组 people 表示队列中一些人的属性（不一定按顺序）。每个 people[i] = [hi, ki] 表示第 i 个人的身高为 hi ，前面 正好 有 ki 个身高大于或等于 hi 的人。
 *
 * 请你重新构造并返回输入数组 people 所表示的队列。返回的队列应该格式化为数组 queue ，其中 queue[j] = [hj, kj] 是队列中第 j 个人的属性（queue[0] 是排在队列前面的人）。
 */
public class ReconstructQueue {

    public int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people,(a,b)->{
            if (a[0]-b[0]!=0) return b[0]-a[0];
            return a[1]-b[1];
        });
        List<int[]> que = new ArrayList<>();
        for (int i=0;i<people.length;i++){
            que.add(people[i][1], people[i]);
        }
        return que.toArray(new int[people.length][2]);
    }
}
