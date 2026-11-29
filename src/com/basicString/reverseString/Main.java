/**
 * 
 */
package com.basicString.reverseString;

import java.util.Arrays;
import java.util.List;

/**
 * Given a string, the task is to reverse it. The string is represented by an
 * array of characters s.
 * 
 * Perform the reversal in place with O(1) extra memory.
 * 
 * Note: no need to return anything, modify the given list.
 * 
 * Example 1: Input : s = ["h", "e" ,"l" ,"l" ,"o"]
 * 
 * Output : ["o", "l", "l", "e", "h"]
 * 
 * Explanation :
 * 
 * The given string is s = "hello" and after reversing it becomes s = "olleh".
 * 
 * Example 2: Input : s = ["b", "y" ,"e" ]
 * 
 * Output : ["e", "y", "b"]
 * 
 * Explanation :
 * 
 * The given string is s = "bye" and after reversing it becomes s = "eyb".
 */
public class Main {

	public static void main(String[] args) {
		
		Main main = new Main();

		List<Character> s = Arrays.asList('h', 'e', 'l', 'l', 'o');

		main.reverseString(s);

		System.out.println(s);

	}

	public void reverseString(List<Character> s) {

		int left = 0;
		int right = s.size() - 1;

		while (left < right) {

			Character temp = s.get(left);

			s.set(left, s.get(right));
			s.set(right, temp);

			left++;
			right--;

		}
	}
}
