/**
 * 
 */
package com.algo.sorting.selectionSort;

/**
 * Start from the first index of the array.
 * Assume the current index contains the smallest element.
 * Check all the remaining elements to find the actual smallest element.
 * Remember the index of the smallest element.
 * After checking all remaining elements, swap the smallest element with the
 * element at the current index.
 * Move to the next index.
 * Repeat until the array is sorted.
 */
public class Main {

	public static void main(String[] args) {

		int[] nums = { 64, 25, 12, 22, 11 };

		Main main = new Main();

		int[] sortedArray = main.selectionSort(nums);

		for (int i : sortedArray) {
			System.out.print(i + " ");
		}
	}

	public int[] selectionSort(int[] nums) {

		for (int i = 0; i < nums.length - 1; i++) {

			int minIndex = i;

			for (int j = i + 1; j < nums.length; j++) {

				if (nums[j] < nums[minIndex]) {

					minIndex = j;
				}

			}

			// swapping

			int temp = nums[i];
			nums[i] = nums[minIndex];
			nums[minIndex] = temp;

		}

		return nums;

	}
}
