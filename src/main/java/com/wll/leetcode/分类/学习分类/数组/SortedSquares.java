package com.wll.leetcode.分类.学习分类.数组;

/**
 * 有序数组的平方排序，有可能有负数
 */
public class SortedSquares {

    public static void main(String[] args) {
        SortedSquares sortedSquares =new SortedSquares();

        int[] ints = new int[]{-4, -1, 0, 3, 10};

        int[] ints1 = sortedSquares.sortedSquares(ints);
        System.out.println(ints1);
    }

    public int[] sortedSquares(int[] nums) {
        if(nums==null||nums.length==0)return new int[0];
        int left = 0;
        int[] result =new int[nums.length];
        int right = nums.length-1;
        int resultIndex = right;
        while (left<=right){
            int leftsq = sq(nums[left]);
            int rightsq = sq(nums[right]);
            if (leftsq>rightsq){
                result[resultIndex]=leftsq;
                left++;
            }else {
                result[resultIndex]=rightsq;
                right--;
            }
            resultIndex--;

        }
        return result;
    }
    public int sq(int num) {
        return Math.multiplyExact(num, num);
    }
}
