/**
 * 
 */
package com.algo.binarySearch.Searchinrotatedsortedarray1;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		int[] nums = { 4, 5, 6, 7, 0, 1, 2 };
		int k = 0;

		Main main = new Main();
		int index = main.search(nums, k);

		System.out.println("Index of " + k + " is: " + index);

	}

	public int search(int[] nums, int k) {

		int low = 0;
		int high = nums.length - 1;

		while (low <= high) {

			int mid = low + (high - low) / 2;

			if (nums[mid] == k) {
				return mid;
			}

			if (nums[low] <= nums[mid]) {

				if (k >= nums[low] && k <= nums[mid]) {

					high = mid - 1;

				} else {
					low = mid + 1;
				}

			} else {

				if (k >= nums[mid] && k <= nums[high]) {

					low = mid + 1;
				} else {
					high = mid - 1;
				}
			}
		}

		return -1;

	}

}
