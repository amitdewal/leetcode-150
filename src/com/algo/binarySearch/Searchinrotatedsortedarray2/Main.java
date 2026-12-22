/**
 * 
 */
package com.algo.binarySearch.Searchinrotatedsortedarray2;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {

		int[] nums = { 87, 87, -88 };
		int k = -19;

		Main main = new Main();
		boolean found = main.search(nums, k);

		System.out.println("Is " + k + " found in the array? " + found);

	}

	public boolean search(int[] nums, int target) {

		int low = 0;
		int high = nums.length - 1;

		while (low <= high) {

			int mid = low + (high - low) / 2;

			// Target found
			if (nums[mid] == target) {
				return true;
			}

			// Handle duplicates
			if (nums[low] == nums[mid] && nums[mid] == nums[high]) {

				low++;
				high--;

			}

			// Left half is sorted
			else if (nums[low] <= nums[mid]) {

				if (target >= nums[low] && target < nums[mid]) {

					high = mid - 1;

				} else {

					low = mid + 1;
				}
			}

			// Right half is sorted
			else {

				if (target > nums[mid] && target <= nums[high]) {

					low = mid + 1;

				} else {

					high = mid - 1;
				}
			}
		}

		return false;
	}
}
