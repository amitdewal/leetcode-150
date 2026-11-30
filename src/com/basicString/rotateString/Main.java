/**
 * 
 */
package com.basicString.rotateString;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {

		Main main = new Main();
		String s = "abcde";
		String goal = "cdeab";
		System.out.println(main.rotateString(s, goal));
	}

	public boolean rotateString(String s, String goal) {

		if (s.length() != goal.length()) {
			return false;

		}
		String combind = s + s;
		return combind.contains(goal);
	}
}
