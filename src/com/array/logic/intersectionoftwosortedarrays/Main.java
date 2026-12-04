/**
 * 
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
