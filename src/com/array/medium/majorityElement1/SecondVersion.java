/**
 * 
 */
package com.array.medium.majorityElement1;

import java.util.HashMap;
import java.util.Map;

/**
 * 
 */
public class SecondVersion {

	public static void main(String[] args) {
		
		int[] nums = { 3, 2, 3 };
		SecondVersion main = new SecondVersion();
		System.out.println(main.majorityElement(nums));

	}

	public int majorityElement(int[] nums) {
		int n = nums.length;

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int num : nums) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

			if (entry.getValue() > n / 2) {
				return entry.getKey();
			}
		}

		return -1;// if not found

	}

}
