/**
 * 
 */
package com.algo.binarySearch.floorandCeilinSortedArray;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		
		int[] nums = { 64 };
		int x = 393;
		Main main = new Main();
		int[] result = main.getFloorAndCeil(nums, x);
		System.out.println("Floor: " + result[0] + ", Ceil: " + result[1]);
	}

	public int[] getFloorAndCeil(int[] nums, int x) {
		int floor = -1;
		int ceil = -1;

		int low = 0;
		int high = nums.length-1;

		while (low <= high) {

			int mid = low + (high - low) / 2;

			if (nums[mid] <= x) {
				floor = nums[mid];
				low = mid + 1;

			} else {
				high = mid - 1;
			}
		}

		low = 0;
		high = nums.length-1;
		while (low <= high) {

			int mid = low + (high - low) / 2;

			if (nums[mid] >= x) {
				ceil = nums[mid];
				
				high = mid - 1;

			} else {
				low = mid + 1;
			}
		}

		return new int[] { floor, ceil };

	}
}
