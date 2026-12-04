/**
 * 
 */
package com.array.medium.leadersinanArray;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {

		int[] nums = { 16, 17, 4, 3, 5, 2 };
		Main main = new Main();
		List<Integer> result = main.leaders(nums);
		System.out.println(result);
	}

	public List<Integer> leaders(int[] nums) {

		ArrayList<Integer> result = new ArrayList<Integer>();
		int rightMax = Integer.MIN_VALUE;
		for (int i = nums.length-1; i >= 0; i--) {

			if (nums[i] > rightMax) {

				result.add(nums[i]);
				rightMax = nums[i];
			}

		}
		Collections.reverse(result);
		return result;
	}
}
