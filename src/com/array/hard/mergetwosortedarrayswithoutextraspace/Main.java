/**
 * 
 */
package com.array.hard.mergetwosortedarrayswithoutextraspace;

/**
 * Given two integer arrays nums1 and nums2. Both arrays are sorted in
 * non-decreasing order.
 * 
 * Merge both the arrays into a single array sorted in non-decreasing order.
 * 
 * The final sorted array should be stored inside the array nums1 and it should
 * be done in-place. nums1 has a length of m + n, where the first m elements
 * denote the elements of nums1 and rest are 0s. nums2 has a length of n.
 * Example 1: Input: nums1 = [-5, -2, 4, 5, 0, 0, 0], nums2 = [-3, 1, 8]
 * 
 * Output: [-5, -3, -2, 1, 4, 5, 8]
 * 
 * Explanation:
 * 
 * The merged array is: [-5, -3, -2, 1, 4, 5, 8], where [-5, -2, 4, 5] are from
 * nums1 and [-3, 1, 8] are from nums2
 * 
 * Example 2: Input: nums1 = [0, 2, 7, 8, 0, 0, 0], nums2 = [-7, -3, -1]
 * 
 * Output: [-7, -3, -1, 0, 2, 7, 8]
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		int[] nums1 = { 1, 2, 3, 0, 0, 0 };
		int m = 3;
		int[] nums2 = { 2, 5, 6 };
		int n = 3;

		Main main = new Main();
		main.merge(nums1, m, nums2, n);

		for (int i = 0; i < nums1.length; i++) {
			System.out.print(nums1[i] + " ");
		}

	}

	public void merge(int[] nums1, int m, int[] nums2, int n) {

		int i = m - 1;
		int j = n - 1;
		int k = m + n - 1;

		while (i >= 0 && j >= 0) {

			if (nums1[i] > nums2[j]) {

				nums1[k] = nums1[i];
				i--;
				k--;

			} else {
				nums1[k] = nums2[j];
				j--;
				k--;
			}

		}

		while (j >= 0) {
			nums1[k] = nums2[j];
			j--;
			k--;
		}

	}

}
