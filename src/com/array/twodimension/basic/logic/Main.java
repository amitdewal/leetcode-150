/**
 * 
 */
package com.array.twodimension.basic.logic;

import java.util.Arrays;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		Integer[][] matrix = {
			    {5, 2, 8},
			    {9, 1},
			    {4, 3, 6},
			    {7, 2},
			    {},
			    {10, 5}
			};
		
		sortLogic(matrix);
		printMatrix(matrix);

	}

	public static void sortLogic(Integer[][] matrix) {

		for (int i = 0; i < matrix.length; i++) {

			Arrays.sort(matrix[i], (a, b) -> Integer.compare(b, a));

		}

		Arrays.sort(matrix, (a, b) -> Integer.compare(sum(a), sum(b)));
	}

	/**
	 * @param b
	 * @return
	 */
	private static int sum(Integer[] b) {
		int total = 0;
		for (int i = 0; i < b.length; i++) {
			total += b[i];
		}
		return total;
	}
	
	
	public static void printMatrix(Integer[][] matrix) {

	    for (int i = 0; i < matrix.length; i++) {

	        for (int j = 0; j < matrix[i].length; j++) {

	            System.out.print(matrix[i][j] + " ");
	        }

	        System.out.println();
	    }
	}

}

