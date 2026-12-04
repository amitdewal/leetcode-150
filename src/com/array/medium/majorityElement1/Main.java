/**
 * 
 */
package com.array.medium.majorityElement1;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		int[] nums = { 3, 2, 3 };
		Main main = new Main();
		System.out.println(main.majorityElement(nums));

	}

	public int majorityElement(int[] nums) {

		int candidate = 0;
		int count = 0;

		for (int num : nums) {

			if (count == 0) {
				candidate = num;
			}
			if (num == candidate) {
				count++;
			} else {
				count--;
			}
		}

		return candidate;

	}
}
