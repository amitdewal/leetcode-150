/**
 * 
 */
package com.array.hard.maximumProductSubarrayinanArray;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {

		int[] nums = { 2, 3, -2, 4 };
		Main main = new Main();
		System.out.println(main.maxProduct(nums));
		
		System.out.println(main.maxProductVersionSecond(nums));

	}

//	Maximum Product Subarray in an Array
	public int maxProduct(int[] nums) {

		int maxProduct = Integer.MIN_VALUE;

		for (int i = 0; i < nums.length; i++) {

			int product = 1;

			for (int j = i; j < nums.length; j++) {
				product = product * nums[j];
				maxProduct = Math.max(maxProduct, product);
			}
		}

		return maxProduct;

	}

	public int maxProductVersionSecond(int[] nums) {

		int maximumProduct = nums[0];
		int minimumProduct = nums[0];
		int answer = nums[0];

		for (int i = 1; i < nums.length; i++) {

			int current = nums[i];

			int tempMax = Math.max(current, Math.max(maximumProduct * current, minimumProduct * current));
			minimumProduct = Math.min(current, Math.max(maximumProduct * current, minimumProduct * current));
			maximumProduct = tempMax;
			answer = Math.max(answer, maximumProduct);
		}

		return answer;
	}
}
