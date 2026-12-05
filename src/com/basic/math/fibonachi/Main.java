/**
 * 
 */
package com.basic.math.fibonachi;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {

		Main main = new Main();
		int n = 10;
		System.out.println("The first " + n + " Fibonacci numbers are: ");
		main.printFibo(n);
		System.out.println("------------");
		int sumOfFibo = main.sumOfFibo(5);
		System.out.println(sumOfFibo);

	}

	public void printFibo(int n) {

		int first = 0;
		int second = 1;

		for (int i = 0; i < n; i++) {

			System.out.println(first);
			int next = first + second;

			first = second;
			second = next;
		}

	}

	public int getFibo(int n) {
		if (n <= 1) {
			return n;
		}
		return getFibo(n - 1) + getFibo(n - 2);
	}

	public int sumOfFibo(int n) {

		if (n <= 1) {
			return n;
		}
		int first = 0;
		int second = 1;
		int sum = 0;

		for (int i = 0; i < n; i++) {

			sum = sum + first;

			int next = first + second;

			first = second;
			second = next;

		}

		return sum;

	}

}
