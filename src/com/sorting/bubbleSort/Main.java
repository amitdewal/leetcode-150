/**
 * 
 */
package com.sorting.bubbleSort;

import java.util.Arrays;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		Main main = new Main();
		System.out.println(Arrays.toString(main.bubbleSort(new int[] { 64, 25, 12, 22, 11 })));
        		 
		

	}

	public int[] bubbleSort(int[] nums) {

		for (int i = 0; i < nums.length - 1; i++) {// passes

			for (int j = 0; j < nums.length - 1 - i; j++) {

				if (nums[j] > nums[j + 1]) {
					int temp = nums[j];
					nums[j] = nums[j + 1];
					nums[j + 1] = temp;

				}
			}
		}

		return nums;

	}
}
