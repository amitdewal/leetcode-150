/**
 * 
 */
package com.hashing.largestSubarraywithSum0;

import java.util.HashMap;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		int[] arr = { 1, 2, -3, 3, 1, -4, 2, 2 };
		Main main = new Main();
		System.out.println(main.maxLen(arr));

	}

	public int maxLen(int[] arr) {
		int length = 0;
		int preSum = 0;
		HashMap<Integer, Integer> seen = new HashMap<Integer, Integer>();
		seen.put(0, -1); // key as sum, vlaue as index
		for (int i = 0; i < arr.length; i++) {

			preSum += arr[i];

			if (seen.containsKey(preSum)) {
				length = Math.max(preSum, i - seen.get(preSum));
			} else {
				seen.put(arr[i], i);
			}

		}

		return length;
	}

}
