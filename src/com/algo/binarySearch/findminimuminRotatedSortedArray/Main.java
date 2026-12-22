/**
 * 
 */
package com.algo.binarySearch.findminimuminRotatedSortedArray;

import java.util.ArrayList;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {

		ArrayList<Integer> arr = new ArrayList<>();
		arr.add(4);
		arr.add(5);
		arr.add(6);
		arr.add(7);
		arr.add(0);
		arr.add(1);
		arr.add(2);

		Main main = new Main();
		int min = main.findMin(arr);

		System.out.println("Minimum element in the rotated sorted array is: " + min);

	}

	public int findMin(ArrayList<Integer> arr) {
		int low = 0;
		int high = arr.size() - 1;
		int ans = Integer.MAX_VALUE;

		while (low <= high) {

			int mid = low + (high - low) / 2;

			if (arr.get(mid) <= arr.get(high)) {

				ans = Math.min(ans, arr.get(mid));
				high = mid - 1;

			} else {
				low = mid + 1;
			}
		}

		return ans;

	}

}
