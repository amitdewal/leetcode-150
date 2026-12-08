/**
 * 
 */
package com.array.medium.kadanesAlgorithm;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		Main main = new Main();
		int maxSubArray = main.maxSubArray(new int[] { -2,1,-3,4,-1,2,1,-5,4
				
		});
		System.out.println(maxSubArray);

	}

	public int maxSubArray(int[] nums) {

		int currentSum = nums[0];
		int maxSum = nums[0];
		for (int i = 1; i < nums.length; i++) {

			currentSum = Math.max(nums[i], currentSum + nums[i]);

			maxSum = Math.max(maxSum, currentSum);
		}
		return maxSum;

	}
}
