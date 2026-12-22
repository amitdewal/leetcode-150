/**
 * 
 */
package com.algo.sorting.mergeSorting;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = { 5, 4, 3, 2, 1 };

		Main main = new Main();

		int[] sortedArray = main.mergeSort(nums);

		for (int i : sortedArray) {
			System.out.print(i + " ");
		}

	}

	public int[] mergeSort(int[] nums) {

		sort(nums, 0, nums.length - 1);

		return nums;

	}

	public void sort(int[] nums, int left, int right) {

		if (left < right) {

			int mid = left + (right - left) / 2;

			sort(nums, left, mid);
			sort(nums, mid + 1, right);

			merge(nums, left, mid, right);

		}

	}

	public void merge(int[] nums, int left, int mid, int right) {
		int n1 = mid - left + 1;
		int n2 = right - mid;

		int[] leftArr = new int[n1];
		int[] rightArr = new int[n1];

		// fill the left array
		for (int i = 0; i < n1; i++) {

			leftArr[i] = nums[left + i];

		}

		// fill the right array
		for (int i = 0; i < n2; i++) {

			rightArr[i] = nums[mid + 1 + i];

		}

		int i = 0;
		int j = 0;
		int k = left;

		// fill the orignal array

		while (i < n1 && j < n2) {

			if (leftArr[i] <= rightArr[j]) {

				nums[k] = leftArr[i];
				i++;
				k++;

			} else {
				nums[k] = rightArr[j];
				j++;
				k++;
			}

		}

		while (i < n1) {
			nums[k] = leftArr[i];
			i++;
			k++;
		}

		while (j < n2) {
			nums[k] = rightArr[j];
			j++;
			k++;
		}
	}

}
