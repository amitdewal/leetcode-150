/**
 * 
 */
package com.algo.binarySearch.countOccurrencesinaSortedArray;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		Main main = new Main();
		int[] nums = { 2,4,6,8,10};
		System.out.println(main.countOccurrences(nums, 3));

	}

	public int countOccurrences(int[] arr, int target) {

		int firstOcr = firstOccurrence(arr, target);
		 if (firstOcr == -1) {
		        return 0;
		    }
		int lastOcr = lastOccurrence(arr, target);
		return lastOcr - firstOcr + 1;
	}

	private int lastOccurrence(int[] arr, int target) {
		int low = 0;
		int high = arr.length - 1;
		int ans = -1;

		while (low <= high) {
			int mid = low + (high - low) / 2;

			if (arr[mid] == target) {
				ans = mid;
				low = mid + 1;
			} else if (arr[mid] < target) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}

		}

		return ans;
	}

	private int firstOccurrence(int[] arr, int target) {

		int low = 0;
		int high = arr.length - 1;
		int ans = -1;

		while (low <= high) {
			int mid = low + (high - low) / 2;

			if (arr[mid] == target) {
				ans = mid;
				high = mid - 1;
			} else if (arr[mid] < target) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}

		}

		return ans;

	}

}
