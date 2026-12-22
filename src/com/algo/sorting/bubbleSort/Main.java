/**
 * 
 */
package com.algo.sorting.bubbleSort;

import java.util.Arrays;

/**
 * Start from the first element of the array. Compare the current element with
 * the next element. If the current element is greater than the next element,
 * swap them. If the current element is smaller, leave them as they are. Move to
 * the next pair of adjacent elements. Continue until you reach the end of the
 * unsorted portion. After the first complete pass, the largest element will be
 * at the end. Repeat the process, reducing the unsorted portion by one element
 * after each pass. Continue until the array is sorted.
 */
public class Main {

	public static void main(String[] args) {

		Main main = new Main();
		System.out.println(Arrays.toString(main.bubbleSort(new int[] { 64, 25, 12, 22, 11 })));

	}

	public int[] bubbleSort(int[] nums) {

		for (int i = 0; i < nums.length - 1; i++) {// passes

			for (int j = 0; j < nums.length - 1 - i; j++) {

				if (nums[j] > nums[j + 1]) {
					int temp = nums[j];
					nums[j] = nums[j + 1];
					nums[j + 1] = temp;

				}
			}
		}

		return nums;

	}
}
