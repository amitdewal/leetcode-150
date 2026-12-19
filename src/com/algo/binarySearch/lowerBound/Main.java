/**
 * 
 */
package com.algo.binarySearch.lowerBound;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = { 1, 2, 4, 4, 5, 6 };
		int x = 4;
		Main main = new Main();
		System.out.println(main.lowerBound(nums, x));
	}

	public int lowerBound(int[] nums, int x) {
		int left = 0;
		int right = nums.length - 1;
		int ans = nums.length;

		while (left <= right) {

			int mid = left + (right - left) / 2;

			if (nums[mid] >= x) {
				ans = mid;
				right = mid - 1;

			} else {
				left = mid + 1;
			}
		}

		return ans;

	}

}
