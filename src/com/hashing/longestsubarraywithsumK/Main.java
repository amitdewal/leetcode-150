/**
 * 
 */
package com.hashing.longestsubarraywithsumK;

import java.util.HashMap;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {

		int[] nums = { 1, 2, 3, 4, 5 };
		int k = 9;

		Main main = new Main();

		System.out.println(main.longestSubarray(nums, k));
		System.out.println(main.longestSubarrayVersionSecond(nums, k));

	}

	public int longestSubarray(int[] nums, int k) {

		int longest = 0;

		for (int i = 0; i < nums.length; i++) {

			int sum = 0;

			for (int j = i; j < nums.length; j++) {

				sum = sum + nums[j];

				if (sum == k) {
					int length = j - i + 1;

					longest = Math.max(longest, length);
				}

			}
		}

		return longest;

	}

	public int longestSubarrayVersionSecond(int[] nums, int k) {

		HashMap<Integer, Integer> seenSum = new HashMap<Integer, Integer>();
		int length = 0;
		int preSum = 0;

		for (int i = 0; i < nums.length; i++) {
			preSum += nums[i];

			if (seenSum.containsKey(preSum - k)) {
				length = Math.max(length, i - seenSum.get(preSum - k));
			}

			if (!seenSum.containsKey(preSum)) {
				seenSum.put(preSum, i);
			}

		}

		return length;

	}

}
