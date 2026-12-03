/**
 * 
 */
package com.array.logic.removeduplicatesfromsortedarray;

/**
 * If the number of unique elements be k, then,
 * 
 * Change the array nums such that the first k elements of nums contain the
 * unique values in the order that they were present originally. The remaining
 * elements, as well as the size of the array does not matter in terms of
 * correctness. The driver code will assess correctness by printing and checking
 * only the first k elements of the modified array. An array sorted in
 * non-decreasing order is an array where every element to the right of an
 * element is either equal to or greater in value than that element.
 * 
 * Example 1: Input: nums = [0, 0, 3, 3, 5, 6]
 * 
 * Output: 4
 * 
 * Explanation:
 * 
 * Resulting array = [0, 3, 5, 6, _, _]
 * 
 * There are 4 distinct elements in nums and the elements marked as _ can have
 * any value.
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = { 0, 0, 3, 3, 5, 6 };
		Main main = new Main();
		int k = main.removeDuplicates(nums);
		System.out.println("Number of unique elements: " + k);
		System.out.print("Modified array: ");
		for (int i = 0; i < k; i++) {
			System.out.print(nums[i] + " ");
		}

	}

	public int removeDuplicates(int[] nums) {

		int i = 0; // index to keep unique value

		for (int j = 1; j < nums.length; j++) {
			if (nums[j] != nums[i]) {
				i++;
				nums[i] = nums[j];

			}
			
		}

		return i + 1;

	}

}
