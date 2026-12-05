/**
 * 
 */
package com.basic.math.palindromeNumber;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		Main main = new Main();
		int n = 121;
		boolean isPalindrome = main.isPalindrome(n);
		System.out.println("Is " + n + " a palindrome? " + isPalindrome);

	}

	public boolean isPalindrome(int n) {
		
		if (n < 0) {// negative numbers are not palindrome
			return false;
			
		}

		int original = n;

		int reverse = 0;

		while (n != 0) {
			int digit = n % 10;

			reverse = reverse * 10 + digit;
			n=n/10;
		}

		return original==reverse;

	}
}
