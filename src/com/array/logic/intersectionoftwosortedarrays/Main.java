/**
 * Given two sorted arrays, nums1 and nums2, return an array containing the intersection of these two arrays. Each element in the result must appear as many times as it appears in both arrays; that is, if an element appears x times in nums1 and y times in nums2, it should appear min(x, y) times in the result.

The intersection of two arrays is an array where all values are present in both arrays. Since both input arrays are sorted, the resulting intersection array should also be in sorted order.

Example 1:
Input: nums1 = [1, 2, 2, 3, 5], nums2 = [1, 2, 7]

Output: [1, 2]

Explanation:

The elements 1, 2 are the only elements present in both nums1 and nums2

Example 2:
Input: nums1 = [1, 2, 2, 3, 3, 3], nums2 = [2, 3, 3, 4, 5, 7]

Output: [2, 3, 3]

Explanation:

The element 2 appears in both arrays only one time.

The element 3 appears in both arrays two times so we add element 3 equal to its number of occurrences.
 */
package com.array.logic.intersectionoftwosortedarrays;

import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {

		Main main = new Main();

		int[] nums1 = { 1, 2, 3, 4, 5 };
		int[] nums2 = { 1, 2, 7 };

		int[] result = main.intersectionArray(nums1, nums2);

		for (int i : result) {
			System.out.print(i + " ");
		}

	}

	public int[] intersectionArray(int[] nums1, int[] nums2) {

		int n1 = nums1.length;
		int n2 = nums2.length;
		int i = 0;
		int j = 0;
		ArrayList<Integer> result = new ArrayList<Integer>();

		while (i < n1 && j < n2) {

			if (nums1[i] == nums2[j]) {
				result.add(nums1[i]);
				i++;
				j++;
			} else if (nums1[i] < nums2[j]) {
				i++;
			} else {
				j++;
			}
		}

		int arr[] = new int[result.size()];
		for (int k = 0; k < result.size(); k++) {
			arr[k] = result.get(k);
		}

		return arr;

	}

}
