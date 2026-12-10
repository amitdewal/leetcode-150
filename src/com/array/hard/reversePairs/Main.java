/**
 * 
 */
package com.array.hard.reversePairs;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {

		int[] nums = {2147483647,1073741824};
		Main main = new Main();
		System.out.println(main.reversePairs(nums));
	}

	public int reversePairs(int[] nums) {
		int count =0;
		for (int i = 0; i < nums.length; i++) {
			
			for (int j = i+1; j < nums.length; j++) {
				
				if((long)nums[i]> 2L*nums[j]) {
					count++;
				}
			}
		}

		return count;

	}
}
