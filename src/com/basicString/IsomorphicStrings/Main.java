/**
 * 
 */
package com.basicString.IsomorphicStrings;

import java.util.HashMap;
import java.util.Map;

/**
 * Given two strings s and t, determine if they are isomorphic. Two strings s
 * and t are isomorphic if the characters in s can be replaced to get t.
 * 
 * All occurrences of a character must be replaced with another character while
 * preserving the order of characters. No two characters may map to the same
 * character, but a character may map to itself.
 * 
 * Example 1: Input : s = "egg" , t = "add"
 * 
 * Output : true
 * 
 * Explanation :
 * 
 * The 'e' in string s can be replaced with 'a' of string t.
 * 
 * The 'g' in string s can be replaced with 'd' of t.
 * 
 * Hence all characters in s can be replaced to get t.
 * 
 * Example 2: Input : s = "apple" , t = "bbnbm"
 * 
 * Output : false
 * 
 * Explanation :
 * 
 * Strings are matched index by index.
 * 
 * At index 0, 'a' maps to 'b'.
 * 
 * At index 1, 'p' also maps to 'b'.
 * 
 * This is invalid because two different characters (a and p) cannot map to the
 * same character (b) in a one-to-one mapping.
 * 
 * Therefore, no valid mapping exists and the output is false.
 */
public class Main {
	public static void main(String[] args) {

		Main main = new Main();

		String s = "egg";
		String t = "add";

		boolean result = main.isomorphicString(s, t);

		System.out.println(result);

		s = "apple";
		t = "bbnbm";

		result = main.isomorphicString(s, t);

		System.out.println(result);

		s = "paper";
		t = "title";

		result = main.isomorphicString(s, t);

		System.out.println(result);

		s = "foo";
		t = "bar";

		result = main.isomorphicString(s, t);

		System.out.println(result);

		s = "ab";
		t = "aa";

		result = main.isomorphicString(s, t);

		System.out.println(result);

	}

	public boolean isomorphicString(String s, String t) {

		if (s.length() != t.length()) {
			return false; // length are not equal
		}
		Map<Character, Character> mapST = new HashMap<>();
		Map<Character, Character> mapTS = new HashMap<>();

		for (int i = 0; i < s.length(); i++) {
			char ch1 = s.charAt(i);
			char ch2 = t.charAt(i);

			if (mapST.containsKey(ch1)) {

				if (mapST.get(ch1) != ch2) {
					return false;
				}
			}

			if (mapTS.containsKey(ch2)) {
				if (mapTS.get(ch2) != ch1) {
					return false;
				}
			}
			mapST.put(ch1, ch2);
			mapTS.put(ch2, ch1);
		}
		return true;

	}

}
