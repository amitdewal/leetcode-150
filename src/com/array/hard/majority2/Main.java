/**
 * 
 */
package com.array.hard.majority2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Given an integer array nums of size n. Return all elements which appear more
 * than n/3 times in the array. The output can be returned in any order.
 * 
 * Example 1: Input: nums = [1, 2, 1, 1, 3, 2]
 * 
 * Output: [1]
 * 
 * Explanation:
 * 
 * Here, n / 3 = 6 / 3 = 2.
 * 
 * Therefore the elements appearing 3 or more times is : [1]
 * 
 * Example 2: Input: nums = [1, 2, 1, 1, 3, 2, 2]
 * 
 * Output: [1, 2]
 * 
 * Explanation:
 * 
 * Here, n / 3 = 7 / 3 = 2.
 * 
 * Therefore the elements appearing 3 or more times is : [1, 2]
 */
public class Main {

	public static void main(String[] args) {

		int[] nums = { 3, 2, 3 };
		Main main = new Main();
		System.out.println(main.majorityElementTwo(nums));

	}

	public List<Integer> majorityElementTwo(int[] nums) {
		int n = nums.length;
		List<Integer> result = new ArrayList<>();

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (int i = 0; i < nums.length; i++) {

			map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

			if (entry.getValue() > n / 3) {

				result.add(entry.getKey());

			}
		}
		return result;

	}

}
