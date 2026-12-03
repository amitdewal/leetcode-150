/**
 * 
 */
package com.array.logic.findmissingnumber;

import java.util.HashSet;

/**
 * 
 */
public class SecondVersion {
	public static void main(String[] args) {
		
		int[] nums = { 0, 1, 2, 4, 5, 6 };
		SecondVersion secondVersion = new SecondVersion();
		int missingNumber = secondVersion.missingNumber(nums);
		System.out.println("Missing number: " + missingNumber);

	}

	public int missingNumber(int[] nums) {

		// using hashset
		HashSet<Integer> set = new HashSet<Integer>();
		for (int num : nums) {
			set.add(num);
		}

		for (int i = 0; i <= nums.length; i++) {

			if (!set.contains(i)) {
				return i;

			}

		}

		return -1;

	}

}
