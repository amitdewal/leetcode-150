/**
 * 
 */
package com.sorting.insertionSorting;

import java.util.Iterator;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {

		int[] nums = { 5, 4, 3, 2, 1 };

		Main main = new Main();
		int[] sortedArray = main.insertionSort(nums);

		for (int i : sortedArray) {
			System.out.print(i + " ");
		}

	}

	public int[] insertionSort(int[] nums) {

		int n = nums.length;

		for (int i = 1; i < n; i++) {

			int key = nums[i];// this key element we have to find correct position
			int j = i - 1;// // Start comparing from the element immediately before key

			while (j >= 0 && nums[j] > key) {

				nums[j + 1] = nums[j];
				j--;

			}
			nums[j + 1] = key;// j =-1 + 1 =0

		}
		return nums;

	}

}
