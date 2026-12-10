/**
 * 
 */
package com.array.hard.majority2;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 */
public class SecondVersion {

	public static void main(String[] args) {
		
		int[] nums = { 1, 2, 1, 1, 3, 2, 2 };
		SecondVersion main = new SecondVersion();
		System.out.println(main.majorityElementTwo(nums));

	}

	public List<Integer> majorityElementTwo(int[] nums) {
		int n = nums.length;
		int candidate1 = 0;
		int count1 = 0;
		int candidate2 = 0;
		int count2 = 0;

		for (int num : nums) {

			if (num == candidate1) {
				count1++;

			} else if (num == candidate2) {
				count2++;

			} else if (count1 == 0) {
				candidate1 = num;
				count1 = 1;
			} else if (count2 == 0) {
				candidate2 = num;
				count2 = 1;
			} else {
				count1--;
				count2--;
			}
		}

		count1 = 0;
		count2 = 0;

		for (int num : nums) {

			if (num == candidate1) {
				count1++;
			} else if (num == candidate2) {
				count2++;
			}
		}

		ArrayList<Integer> result = new ArrayList<Integer>();

		if (count1 > n / 3) {
			result.add(candidate1);
		}

		if (count2 > n / 3) {
			result.add(candidate2);
		}
		return result;

	}

}
