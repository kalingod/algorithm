//package com.wll.leetcode.mid.二叉树;
//
//import com.wll.leetcode.common.TreeNode;
//
//import java.util.ArrayList;
//import java.util.List;
//
///**
// * 给定一个二叉搜索树，找出所有的众数
// * <p>
// * 普通二叉树，全局遍历得到数组，然后统计元素最多的元素，统计每个元素的个数，只要等于最多的，就是众数
// * <p>
// * 二叉搜索树其实有序的，所以这里相当于有序数组找到众数，只需要双指针，若相等count+1,然后比较和众的数字，如果想等就是众数，如果大
// * 则之前放入的都随无效的众数，结果清空然后让入该结果
// * <p>
// * 技巧：通过一次遍历，动态的更新众数的次数，动态的保留动态的数字，不满足就清零，所以一次遍历实现
// */
//public class FindMode {
//    private int count = 0;
//    public List<Integer> result = new ArrayList<>();
//    public TreeNode pre;
//    public int maxCount = 0;
////
////    public int[] findMode(TreeNode root) {
////        traversal(root);
////        return result.stream()
////                .mapToInt(Integer::intValue)
////                .toArray();
////    }
//
//    public void traversal(TreeNode root) {
//        if (root == null) return;
//        traversal(root.left);
//
//        if (pre == null || root.val != pre.val) {
//            count = 1;
//        } else {
//            count++;
//        }
//
//        if (count > maxCount) {
//            result.clear();
//            result.add(root.val);
//            maxCount = count;
//        } else if (count == maxCount) {
//            result.add(root.val);
//        }
//        pre = root;
//        traversal(root.right);
//    }
//
////
////    ArrayList<Integer> resList;
////    int maxCount;
////    int count;
////    TreeNode pre;
////
////    public int[] findMode(TreeNode root) {
////        resList = new ArrayList<>();
////        maxCount = 0;
////        count = 0;
////        pre = null;
////        findMode1(root);
////        int[] res = new int[resList.size()];
////        for (int i = 0; i < resList.size(); i++) {
////            res[i] = resList.get(i);
////        }
////        return res;
////    }
//
//    public void findMode1(TreeNode root) {
//        if (root == null) {
//            return;
//        }
//        findMode1(root.left);
//
//        int rootValue = root.val;
//        // 计数
//        if (pre == null || rootValue != pre.val) {
//            count = 1;
//        } else {
//            count++;
//        }
//        // 更新结果以及maxCount
//        if (count > maxCount) {
//            resList.clear();
//            resList.add(rootValue);
//            maxCount = count;
//        } else if (count == maxCount) {
//            resList.add(rootValue);
//        }
//        pre = root;
//
//        findMode1(root.right);
//    }
//}
