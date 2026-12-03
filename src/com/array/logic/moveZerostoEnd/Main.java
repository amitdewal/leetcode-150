/**
 * 
 */
package com.array.logic.moveZerostoEnd;

/**
 * 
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
