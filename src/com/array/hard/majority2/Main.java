/**
 * 
 */
package com.array.hard.majority2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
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
