/**
 * 
 */
package com.algo.binarySearch;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = { -9798,-689,-79,1979,4429,4895,6466,7994,8365};
		int target = 1271;
		Main main = new Main();
		System.out.println(main.search(nums, target));

	}

	public int search(int[] nums, int target) {

		int left = 0;
		int right = nums.length - 1;

		while (left <= right) {

			int mid = left + (right - left) / 2;

			if (nums[mid] == target) {
				return mid;
			} else if (nums[mid] > target) {
				right = mid - 1;
			}

			else {
				left = mid + 1;
			}
		}
		return -1;

	}

}
