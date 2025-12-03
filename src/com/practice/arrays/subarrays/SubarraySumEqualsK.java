package com.practice.arrays.subarrays;

import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {

	public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int count = 0;
        int prefix = 0;

        for(int curr: nums) {
            prefix += curr;
            count += map.getOrDefault(prefix - k, 0);
            map.merge(prefix, 1, Integer::sum);
        }

		return count;
	}

	public static void main(String[] args) {
		int[] nums = {1, 1, 1};
		int k = 2;
		System.out.println(subarraySum(nums, k));
	}
}
