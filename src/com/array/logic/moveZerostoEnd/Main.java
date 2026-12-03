/**
 * 
 */
package com.array.logic.moveZerostoEnd;

/**
 * Given an integer array nums, move all the 0's to the end of the array. The
 * relative order of the other elements must remain the same.
 * 
 * This must be done in place, without making a copy of the array.
 * 
 * Example 1: Input: nums = [0, 1, 4, 0, 5, 2]
 * 
 * Output: [1, 4, 5, 2, 0, 0]
 * 
 * Explanation:
 * 
 * Both the zeroes are moved to the end and the order of the other elements stay
 * the same
 * 
 * Example 2: Input: nums = [0, 0, 0, 1, 3, -2]
 * 
 * Output: [1, 3, -2, 0, 0, 0]
 * 
 * Explanation:
 * 
 * All 3 zeroes are moved to the end and the order of the other elements stay
 * the same
 */
public class Main {
	public static void main(String[] args) {

		int[] nums = { 0, 1, 0, 3, 12 };
		Main main = new Main();
		main.moveZeroes(nums);
		for (int i : nums) {
			System.out.print(i + " ");
		}

	}

	public void moveZeroes(int[] nums) {

		int i = 0; // writer pointer

		for (int j = 0; j < nums.length; j++) {

			if (nums[j] != 0) {
				int temp = nums[i];// picking up zero
				nums[i] = nums[j];
				nums[j] = temp;// shifing zero to right
				i++;
			}
		}

	}
}
