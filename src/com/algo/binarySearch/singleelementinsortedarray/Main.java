/**
 * 
 */
package com.algo.binarySearch.singleelementinsortedarray;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		Main main = new Main();
		int[] nums = { 1, 1, 2, 3, 3, 4, 4, 8, 8 };
		System.out.println(main.singleNonDuplicate(nums));

	}

	public int singleNonDuplicate(int[] nums) {

		int low = 0;
		int high = nums.length - 1;

		while (low < high) {

			int mid = low + (high - low) / 2;

			// check mid is odd if yes make it evene
			if (mid % 2 == 1) {
				mid--;
			}

			if (nums[mid] == nums[mid + 1]) {
				// skip both
				low = mid + 2;
			} else {
				high = mid;
			}
		}
		return nums[low];

	}

}
