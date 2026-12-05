/**
 * 
 */
package com.basic.math.countallDigitsofaNumber;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {

		Main main = new Main();
		int n = 123;
		int count = main.countDigit(n);
		System.out.println("The number of digits in " + n + " is: " + count);
	}

	public int countDigit(int n) {
		int count = 0;
		if (n == 0) {
			return 1;
		}

		while (n != 0) {

			int digit = n % 10;
			count++;
			n = n / 10;
		}

		return count;

	}
}
