/**
 * 
 */
package com.array.hard.countInversion;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = { 2, 4, 1, 3, 5 };

		Main main = new Main();

		System.out.println(main.numberOfInversions(nums));
	}

	public long numberOfInversions(int[] nums) {

		int n = nums.length;
		int count = 0;

		for (int i = 0; i < n; i++) {

			for (int j = i + 1; j < n; j++) {

				if (nums[i] > nums[j]) {
					count++;
				}
			}

		}

		return count;

	}

}
