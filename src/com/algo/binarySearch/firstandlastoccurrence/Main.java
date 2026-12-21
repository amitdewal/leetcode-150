/**
 * 
 */
package com.algo.binarySearch.firstandlastoccurrence;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = { 5, 7, 7, 8, 8, 10 };
		int target = 8;

		Main main = new Main();
		int[] result = main.searchRange(nums, target);

		System.out.println("First and Last Occurrence of " + target + ": [" + result[0] + ", " + result[1] + "]");

	}

	public int[] searchRange(int[] nums, int target) {

		int firstOccurrence = findFirstOccurrence(nums, target);
		int lastOccurrence = findLastOccurrence(nums, target);

		return new int[] { firstOccurrence, lastOccurrence };

	}

	private int findFirstOccurrence(int[] nums, int target) {
		int low = 0;
		int high = nums.length - 1;
		int ans = -1;
		while (low <= high) {
			int mid = low + (high - low) / 2;

			if (nums[mid] == target) {
				ans = mid;

				high = mid - 1;
			} else if (nums[mid] > target) {

				high = mid - 1;
			} else {
				low = mid + 1;
			}
		}
		return ans;

	}

	private int findLastOccurrence(int[] nums, int target) {
		int low = 0;
		int high = nums.length;
		int ans = -1;
		while (low <= high) {
			int mid = low + (high - low) / 2;

			if (nums[mid] == target) {

				ans = mid;
				low = mid + 1;

			} else if (nums[mid] > target) {
				high = mid - 1;
			} else {
				low = mid + 1;
			}
		}
		return ans;

	}

}
