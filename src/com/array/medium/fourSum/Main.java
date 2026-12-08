/**
 * 
 */
package com.array.medium.fourSum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {

		int[] nums = { 1, 0, -1, 0, -2, 2 };
		int target = 0;

		Main main = new Main();
		List<List<Integer>> result = main.fourSum(nums, target);

		System.out.println("Result: " + result);

	}

	public List<List<Integer>> fourSum(int[] nums, int target) {

		List<List<Integer>> result = new ArrayList<>();

		Arrays.sort(nums);

		for (int i = 0; i < nums.length - 3; i++) {

			// Skip duplicate first number
			if (i > 0 && nums[i] == nums[i - 1]) {
				continue;
			}

			for (int j = i + 1; j < nums.length - 2; j++) {

				// Skip duplicate second number
				if (j > i + 1 && nums[j] == nums[j - 1]) {
					continue;
				}

				int left = j + 1;
				int right = nums.length - 1;

				while (left < right) {

					long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

					if (sum == target) {

						List<Integer> group = new ArrayList<>();

						group.add(nums[i]);
						group.add(nums[j]);
						group.add(nums[left]);
						group.add(nums[right]);

						result.add(group);

						left++;
						right--;

						// Skip duplicate left values
						while (left < right && nums[left] == nums[left - 1]) {
							left++;
						}

						// Skip duplicate right values
						while (left < right && nums[right] == nums[right + 1]) {
							right--;
						}

					} else if (sum < target) {

						left++;

					} else {

						right--;
					}
				}
			}
		}

		return result;
	}

}
