/**
 * 
 */
package com.basicString.validAnagram;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {

		Main m = new Main();
		String s = "anagram";
		String t = "nagaram";
		System.out.println(m.anagramStrings(s, t));

	}

	public boolean anagramStrings(String s, String t) {

		// if length is not equal not anagram
		if (s.length() != t.length()) {
			return false;
		}

		// make frequency array
		int[] freq = new int[26];// a = 97

		// count from s
		for (int i = 0; i < s.length(); i++) {
                 char ch = s.charAt(i);
                 
                 freq[ch-'a']++; // index is the char and index value is the frequency
		}
		
		// decrese from t
		
		for (int i = 0; i < t.length(); i++) {
			
			char ch = t.charAt(i);
			freq[ch-'a']--;
		}
		
		for (int count : freq) {
			if (count !=0) { // means freq is zero for all char if they are same in number like "madam" 
				return false;
			}
		}
		return true;

	}

}
