package com.pattern.twoPointer.ThreeSum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

	public static void main(String[] args) {

		int[] nums = { -1, 0, 1, 2, -1, -4 };

		Main main = new Main();

		List<List<Integer>> result = main.threeSum(nums);

		System.out.println(result);

	}

	public List<List<Integer>> threeSum(int[] nums) {

		List<List<Integer>> result = new ArrayList<>();

		Arrays.sort(nums);

		for (int i = 0; i < nums.length - 2; i++) {

			// skip duplicate

			if (i > 0 && nums[i] == nums[i - 1]) {
				continue;
			}
			int left = i + 1;
			int right = nums.length - 1;

			while (left < right) {
				int sum = nums[i] + nums[left] + nums[right];

				if (sum == 0) {
					result.add(Arrays.asList(nums[i], nums[left], nums[right]));

					left++;
					right--;

					// skip duplicate left value
					while (left < right && nums[left] == nums[left - 1]) {
						left++;
					}

					// skip duplicate right values

					while (left < right && nums[right] == nums[right + 1]) {
						right--;
					}
				} else if (sum < 0) {
					left++;
				} else {
					right--;
				}
			}
		}
		return result;

	}

}
