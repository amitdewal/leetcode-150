/**
 * 
 */
package com.array.medium.rearrangearrayelementsbysign;

import java.util.Arrays;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		Main solution = new Main();

        int[] nums = {2, 4, 5, -1, -3, -4};

        int[] result = solution.rearrangeArray(nums);

        System.out.println(Arrays.toString(result));
	}

	public int[] rearrangeArray(int[] nums) {

		int[] ans = new int[nums.length];
		int positiveIndex = 0;// first number is postivive
		int negativeIndex = 1;

		for (int i = 0; i < nums.length; i++) {

			if (nums[i] > 0) {

				ans[positiveIndex] = nums[i];
				positiveIndex += 2;

			} else {
				ans[negativeIndex] = nums[i];
				negativeIndex += 2;
			}

		}
		return ans;

	}

}
