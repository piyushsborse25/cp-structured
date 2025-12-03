package com.practice.arrays.subarrays;

import java.util.HashMap;
import java.util.Map;

public class MaximumSizeSubarraySumEqualsK {
    public static int maxSubArrayLen(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int maxLen = 0;
        int prefix = 0;

        for (int i = 0, numsLength = nums.length; i < numsLength; i++) {
            int curr = nums[i];
            prefix += curr;
            if (map.containsKey(prefix - k)) {
                maxLen = Math.max(maxLen, i - map.get(prefix - k));
            }
            map.putIfAbsent(prefix, i);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int[] nums = {1, -1, 5, -2, 3};
        int k = 3;
        System.out.println(maxSubArrayLen(nums, k));
    }
}
