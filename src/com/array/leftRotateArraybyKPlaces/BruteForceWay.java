/**
 * 
 */
package com.array.leftRotateArraybyKPlaces;

/**
 * 
 */
public class BruteForceWay {
	public static void main(String[] args) {
		
		int[] nums = { 1, 2, 3, 4, 5 };

		BruteForceWay main = new BruteForceWay();
		main.rotateArray(nums, 2);

		for (int i = 0; i < nums.length; i++) {
			System.out.print(nums[i] + " ");
		}

	}

	public void rotateArray(int[] nums, int k) {

		int n = nums.length;

		k = k % n;

		for (int i = 0; i < k; i++) {
			int temp = nums[0];

			for (int j = 0; j < n - 1; j++) {

				nums[j] = nums[j + 1];

			}
			nums[n - 1] = temp;
		}

	}
}
