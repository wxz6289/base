package org.king;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class LeetCode {
    public static void main(String[] args) {
        int[] nums = {2, 7, 1, 15, 11, 15, 20, 30};
//        int[] result = twoSum(nums, 31);
//        System.out.println(result[0] + " " + result[1]);
//        List<int[]> result = twoSum2(nums, 31);
//        for (int[] ints : result) {
//            System.out.println(ints[0] + " " + ints[1]);
//        }
        int[] result = pickNumbers(1, 100, 10);
        System.out.println(Arrays.toString(result));
    }
//     找出满足条件的数对
    public static int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    result[0] = i;
                    result[1] = j;
                    return result;
                }
            }
        }
        return result;
    }

//    找出所有满足条件的数对
    public static List<int[]> twoSum2(int[] nums, int target) {
        var result = new ArrayList<int[]>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    result.add(new int[]{i, j});
                }
            }
        }
        return  result.stream().toList();
    }
    // 随机生成n个不重复的数字
    public static int[] pickNumbers(int min, int max, int n) {
        HashSet<Integer> result = new HashSet<Integer>();
        while (result.size() < n) {
            int num = (int) (Math.random() * (max - min + 1)) + min;
            result.add(num);
        }
        
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
