package com.practice.arrays.subarrays;

import java.util.HashMap;
import java.util.Map;

public class MaximumSizeSubarraySumEqualsZero {
	public static int maxSubArrayLenZero(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int maxLen = 0;
        int prefix = 0;

        for (int i = 0, numsLength = nums.length; i < numsLength; i++) {
            int curr = nums[i];
            prefix += curr;
            if (map.containsKey(prefix)) {
                maxLen = Math.max(maxLen, i - map.get(prefix));
            }
            map.putIfAbsent(prefix, i);
        }
        return maxLen;
	}

	public static void main(String[] args) {
		int[] nums = {1, -1, 3, 2, -2, -3, 3};
		System.out.println(maxSubArrayLenZero(nums));
	}
}
