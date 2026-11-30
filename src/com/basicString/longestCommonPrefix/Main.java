/**
 * 
 */
package com.basicString.longestCommonPrefix;

/**
 * Write a function to find the longest common prefix string amongst an array of
 * strings.
 * 
 * If there is no common prefix, return an empty string "".
 * 
 * Example 1: Input : str = ["flowers" , "flow" , "fly", "flight" ]
 * 
 * Output : "fl"
 * 
 * Explanation :
 * 
 * All strings given in array contains common prefix "fl".
 * 
 * Example 2: Input : str = ["dog" , "cat" , "animal", "monkey" ]
 * 
 * Output : ""
 * 
 * Explanation :
 * 
 * There is no common prefix among the given strings in array.
 */
public class Main {
	public static void main(String[] args) {
		
		Main main = new Main();

		String[] str = { "flowers", "flow", "fly", "flight" };

		String result = main.longestCommonPrefix(str);

		System.out.println(result);

		str = new String[] { "dog", "cat", "animal", "monkey" };

		result = main.longestCommonPrefix(str);

		System.out.println(result);

		str = new String[] { "dog", "dogcgy", "doghouse" };

		result = main.longestCommonPrefix(str);

		System.out.println(result);

	}
	 public String longestCommonPrefix(String[] str) {
		 
		 StringBuilder result = new StringBuilder();
		 
		 for (int i = 0; i < str[0].length(); i++) {
			
			 char ch = str[0].charAt(i);// choose the first world from the array and then choose first character from it
		
			 
			 for (int j = 1; j < str.length; j++) {
				
				 
				 if (i >= str[j].length() || str[j].charAt(i)!=ch) {
					 return result.toString();
					
				}
			}
		 
		    result.append(ch); 
		 }
		 
		 
		 
		return result.toString();
	        //your code goes here
	    }
}
