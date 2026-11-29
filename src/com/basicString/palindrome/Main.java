/**
 * 
 */
package com.basicString.palindrome;

/**
 * You are given a string s. Return true if the string is palindrome, otherwise
 * false.
 * 
 * A string is called palindrome if it reads the same forward and backward.
 * 
 * Example 1: Input : s = "hannah"
 * 
 * Output : true
 * 
 * Explanation :
 * 
 * The given string when read backward is -> "hannah", which is same as when
 * read forward.
 * 
 * Hence answer is true.
 * 
 * Example 2: Input : s = "aabbaaa"
 * 
 * Output : false
 * 
 * Explanation :
 * 
 * The given string when read backward is -> "aaabbaa", which is not same as
 * when read forward.
 * 
 * Hence answer is false.
 */
public class Main {
	public static void main(String[] args) {
      
		Main main = new Main();

		String s = "hannah";

		boolean result = main.palindromeCheck(s);

		System.out.println(result);

		s = "aabbaaa";

		result = main.palindromeCheck(s);

		System.out.println(result);
	}

	public boolean palindromeCheck(String s) {

		int left = 0;
		int right = s.length() - 1;

		while (left < right) {

			if (s.charAt(left) != s.charAt(right)) {
				return false;
			}

			left++;
			right--;
		}

		return true;
	}
}
