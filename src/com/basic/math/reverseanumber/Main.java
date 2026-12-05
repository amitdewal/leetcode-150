/**
 * 
 */
package com.basic.math.reverseanumber;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		Main main = new Main();
		int n = 1203;
		int reverse = main.reverseNumber(n);
		System.out.println("The reverse of " + n + " is: " + reverse);

	}

	public int reverseNumber(int n) {

		int reverse = 0;
		while (n != 0) {
			int digit = n % 10;
			reverse = reverse * 10 + digit;
			n = n / 10;
		}
		return reverse;

	}

}
