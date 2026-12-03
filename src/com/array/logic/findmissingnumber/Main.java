/**
 * 
 */
package com.array.logic.findmissingnumber;

/**
 * Example 1: Input: nums = [0, 2, 3, 1, 4]
 * 
 * Output: 5
 * 
 * Explanation:
 * 
 * nums contains 0, 1, 2, 3, 4 thus leaving 5 as the only missing number in the
 * range [0, 5]
 * 
 * Example 2: Input: nums = [0, 1, 2, 4, 5, 6]
 * 
 * Output: 3
 * 
 * Explanation:
 * 
 * nums contains 0, 1, 2, 4, 5, 6 thus leaving 3 as the only missing number in
 * the range [0, 6]
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = { 0, 1, 2, 4, 5, 6 };
		Main main = new Main();
		int missingNumber = main.missingNumber(nums);
		System.out.println("Missing number: " + missingNumber);

	}

	public int missingNumber(int[] nums) {
		int n = nums.length;
		int expectedSum = n * (n + 1) / 2;

		int actualSum = 0;
		for (int i = 0; i < n; i++) {
			actualSum += nums[i];
		}

		return expectedSum - actualSum;

	}

}
