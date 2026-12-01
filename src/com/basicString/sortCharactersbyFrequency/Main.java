/**
 * 
 */
package com.basicString.sortCharactersbyFrequency;

import java.util.ArrayList;
import java.util.List;

/**
 * You are given a string s. Return the array of unique characters, sorted by
 * highest to lowest occurring characters.
 * 
 * If two or more characters have same frequency then arrange them in alphabetic
 * order.
 * 
 * Example 1: Input : s = "tree"
 * 
 * Output : ['e', 'r', 't' ]
 * 
 * Explanation :
 * 
 * The occurrences of each character are as shown below :
 * 
 * e --> 2
 * 
 * r --> 1
 * 
 * t --> 1.
 * 
 * The r and t have same occurrences , so we arrange them by alphabetic order.
 * 
 * Example 2: Input : s = "raaaajj"
 * 
 * Output : ['a' , 'j', 'r' ]
 * 
 * Explanation :
 * 
 * The occurrences of each character are as shown below :
 * 
 * a --> 4
 * 
 * j --> 2
 * 
 * r --> 1
 */
public class Main {
	public static void main(String[] args) {

		Main m = new Main();
		String s = "raaaajj";
		System.out.println(m.frequencySort(s));
	}

	public List<Character> frequencySort(String s) {

		s = s.toLowerCase();

		int[] freq = new int[26];

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			freq[ch - 'a']++;
		}

		List<Character> uniqueChar = new ArrayList<>();

		for (int i = 0; i < freq.length; i++) {

			if (freq[i] > 0) {

				uniqueChar.add((char) (i + 'a')); // i+'a' this expression make the char from num
			}
		}
		uniqueChar.sort((a, b) -> {

			int freqA = freq[a - 'a'];
			int freqB = freq[b - 'a'];

			if (freqA != freqB) {
				return freqB - freqA;

			}
			return a - b;

		});

		return uniqueChar;
	}
}
