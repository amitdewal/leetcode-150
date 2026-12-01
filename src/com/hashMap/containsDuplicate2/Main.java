/**
 * 
 */
package com.hashMap.containsDuplicate2;

import java.util.HashMap;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		
		int[] nums = { 1, 2, 3, 1 };
		int k = 3;

		Main main = new Main();
		boolean result = main.containsNearbyDuplicate(nums, k);
		System.out.println(result);
		

	}

	public boolean containsNearbyDuplicate(int[] nums, int k) {

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();// key as number, value as index

		for (int i = 0; i < nums.length; i++) {

			if (map.containsKey(nums[i])) {

				Integer prevIndex = map.get(nums[i]);

				if (i - prevIndex <= k) {
					return true;
				}

			}

			map.put(nums[i], i);
		}
		return false;

	}
}
