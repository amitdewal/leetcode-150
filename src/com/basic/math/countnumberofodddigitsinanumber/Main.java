/**
 * 
 */
package com.basic.math.countnumberofodddigitsinanumber;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		Main main = new Main();
		int n = 0;
		int count = main.countOddDigit(n);
		System.out.println("The number of odd digits in " + n + " is: " + count);

	}

	public int countOddDigit(int n) {

		int count = 0;

		while (n != 0) {

			int digit = n % 10;

			if (digit % 2 != 0) {// means odd
				count++;
			}
			n = n / 10;
		}

		return count;

	}

}
