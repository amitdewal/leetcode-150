/**
 * 
 */
package com.array.logic.unionoftwosortedarrays;

import java.util.ArrayList;

/**
 * Given two sorted arrays nums1 and nums2, return an array that contains the
 * union of these two arrays. The elements in the union must be in ascending
 * order.
 * 
 * The union of two arrays is an array where all values are distinct and are
 * present in either the first array, the second array, or both.
 * 
 * Example 1: Input: nums1 = [1, 2, 3, 4, 5], nums2 = [1, 2, 7]
 * 
 * Output: [1, 2, 3, 4, 5, 7]
 * 
 * Explanation:
 * 
 * The elements 1, 2 are common to both, 3, 4, 5 are from nums1 and 7 is from
 * nums2
 * 
 * Example 2: Input: nums1 = [3, 4, 6, 7, 9, 9], nums2 = [1, 5, 7, 8, 8]
 * 
 * Output: [1, 3, 4, 5, 6, 7, 8, 9]
 * 
 * Explanation:
 * 
 * The element 7 is common to both, 3, 4, 6, 9 are from nums1 and 1, 5, 8 is
 * from nums2
 */
public class Main {

	public static void main(String[] args) {

		Main main = new Main();

		int[] nums1 = { 1, 2, 3, 4, 5 };
		int[] nums2 = { 1, 2, 7 };

		int[] result = main.unionArray(nums1, nums2);

		for (int i : result) {
			System.out.print(i + " ");
		}

	}

	public int[] unionArray(int[] nums1, int[] nums2) {

		ArrayList<Integer> result = new ArrayList<Integer>();

		int i = 0;
		int j = 0;

		while (i < nums1.length && j < nums2.length) {

			if (nums1[i] < nums2[j]) {

				if (result.isEmpty() || result.get(result.size() - 1) != nums1[i]) {
					result.add(nums1[i]);
				}
				i++;

			} else if (nums1[i] > nums2[j]) {
				if (result.isEmpty() || result.get(result.size() - 1) != nums2[j]) {
					result.add(nums2[j]);

				}
				j++;

			} else {
				if (result.isEmpty() || result.get(result.size() - 1) != nums1[i]) {
					result.add(nums1[i]);

				}
				i++;
				j++;
			}

		}

		while (i < nums1.length) {
			if (result.isEmpty() || result.get(result.size() - 1) != nums1[i]) {
				result.add(nums1[i]);
			}
			i++;
		}

		while (j < nums2.length) {
			if (result.isEmpty() || result.get(result.size() - 1) != nums2[j]) {
				result.add(nums2[j]);

			}
			j++;
		}

		int finalResult[] = new int[result.size()];

		for (int k = 0; k < result.size(); k++) {
			finalResult[k] = result.get(k);
		}

		return finalResult;

	}

}
