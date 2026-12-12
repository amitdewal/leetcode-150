/**
 * 
 */
package com.hashing.longestConsecutiveSequenceinanArray;

import java.util.HashSet;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		int[] nums = { 100, 4, 200, 1, 3, 2 };
		Main main = new Main();
		System.out.println(main.longestConsecutive(nums));

	}

	public int longestConsecutive(int[] nums) {

		HashSet<Integer> set = new HashSet<Integer>();
		for (int num : nums) {
			set.add(num);
		}

		int longest = 0;

		for (int num : set) {

			if (!set.contains(num - 1)) {

				int currentNum = num;
				int count = 1;

				while (set.contains(currentNum + 1)) {
					currentNum++;
					count++;
				}

				longest = Math.max(count, longest);

			}

		}

		return longest;
	}

}
