/**
 * 
 */
package com.algo.binarySearch.upperBound;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = { -94183,-91340,-87112,-72026,-65639,-24479,-12167,29555,37240,49615,67123,67800 };
		int x = -18095;
		Main main = new Main();
		System.out.println(main.upperBound(nums, x));

	}

	public int upperBound(int[] nums, int x) {

		int ans = nums.length;
		int left = 0;
		int right = nums.length - 1;

		while (left <= right) {
			
			int mid = left + (right-left)/2;
			
			if(nums[mid]>x) {
				ans = mid;
				
				right = mid-1;
				
			}else {
				left = mid+1;
			}

		}
		return ans;

	}

}
