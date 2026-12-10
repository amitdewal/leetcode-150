/**
 * 
 */
package com.array.hard.findtherepeatingandmissingnumber;

import java.util.HashMap;

/**
 * Given an integer array nums of size n containing values from [1, n] and each
 * value appears exactly once in the array, except for A, which appears twice
 * and B which is missing.
 * 
 * Return the values A and B, as an array of size 2, where A appears in the 0-th
 * index and B in the 1st index.
 * 
 * Note: You are not allowed to modify the original array.
 * 
 * Example 1: Input: nums = [3, 5, 4, 1, 1]
 * 
 * Output: [1, 2]
 * 
 * Explanation:
 * 
 * 1 appears two times in the array and 2 is missing from nums
 * 
 * Example 2: Input: nums = [1, 2, 3, 6, 7, 5, 7]
 * 
 * Output: [7, 4]
 * 
 * Explanation:
 * 
 * 7 appears two times in the array and 4 is missing from nums.
 */
public class Main {
	public static void main(String[] args) {

		int[] nums = { 1, 2, 4, 3, 2 };
		Main main = new Main();
		int[] result = main.findMissingRepeatingNumbers(nums);
		System.out.println("Repeating number: " + result[0]);
		System.out.println("Missing number: " + result[1]);
		int[] missingRepeatingNumbersVersionTwo = main.findMissingRepeatingNumbersVersionTwo(nums);
		System.out.println("Repeating number: " + missingRepeatingNumbersVersionTwo[0]);
		System.out.println("Missing number: " + missingRepeatingNumbersVersionTwo[1]);
		

	}

	public int[] findMissingRepeatingNumbers(int[] nums) {
		int n = nums.length;

		int freq[] = new int[n + 1];
		int repeating = -1;
		int missing = -1;
		for (int i = 0; i < n; i++) {// frequency map index as number

			freq[nums[i]]++;

		}

		for (int i = 1; i <= n; i++) {

			if (freq[i] == 2) {
				repeating = i;
			}
			if (freq[i] == 0) {
				missing = i;

			}
		}

		return new int[] { repeating, missing };

	}

	public  int[] findMissingRepeatingNumbersVersionTwo(int[] nums) {

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
         int n = nums.length;
         
         int repeating =-1;
         int missing = -1;
		for (int i = 0; i < n; i++) {

			map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
		}
		
		for (int i = 1; i <= n; i++) {
			
			int frequency = map.getOrDefault(i, 0);
			
			if (frequency ==2) {
				repeating=i;
				
			}
			if (frequency==0) {
				missing=i;
				
			}
			
		}

		return new int [] {repeating,missing};
	}

}
