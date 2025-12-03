package com.practice.arrays.subarrays;

import java.util.HashMap;
import java.util.Map;

public class SubarraysDivisibleByK {
	public static int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int count = 0;
        int prefix = 0;

        for(int curr: nums) {
            prefix += curr;
            int mod = ((prefix % k) + k) % k;
            count += map.getOrDefault(mod, 0);
            map.merge(prefix % k, 1, Integer::sum);
        }

        return count;
	}

	public static void main(String[] args) {
		int[] nums = {4, 5, 0, -2, -3, 1};
		int k = 5;
		System.out.println(subarraysDivByK(nums, k));
	}
}
