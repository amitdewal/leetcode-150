/**
 * 
 */
package com.algo.binarySearch.findouthowmanytimesthearrayisrotated;

import java.util.ArrayList;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		ArrayList<Integer> nums = new ArrayList<>();
		nums.add(15);
		nums.add(18);
		nums.add(2);
		nums.add(3);
		nums.add(6);
		nums.add(12);

		Main main = new Main();
		int result = main.findKRotation(nums);
		System.out.println("The array is rotated " + result + " times.");

	}

	public int findKRotation(ArrayList<Integer> nums) {

		int low = 0;
		int high = nums.size() - 1;
		int ans = Integer.MAX_VALUE;
		int index = -1;

		while (low <= high) {

			int mid = low + (high - low) / 2;

			if (nums.get(mid) <= nums.get(high)) {

				if (nums.get(mid) < ans) {
					ans = nums.get(mid);
					index = mid;
				}
				 high = mid - 1;

			} else {
				 low = mid + 1;
			}

		}
		return index;
	}

}
