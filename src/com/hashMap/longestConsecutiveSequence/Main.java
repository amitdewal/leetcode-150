/**
 * 
 */
package com.hashMap.longestConsecutiveSequence;

import java.util.HashSet;
import java.util.Iterator;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {
		
		int[] nums = { 100, 4, 200, 1, 3, 2 };

		Main main = new Main();
		int result = main.longestConsecutive(nums);
		System.out.println(result);
		

	}

	public int longestConsecutive(int[] nums) {

		// create the haset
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
