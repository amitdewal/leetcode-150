/**
 * 
 */
package com.array.twodimension.basic;

import java.util.Arrays;
import java.util.Iterator;

/**
 * 
 */
public class Main {

	public static void main(String[] args) {

		int[][] matrix = { { 10, 20, 30 },
				           { 40, 50, 60 }, 
				           { 70, 80, 90 } };
//		System.out.println(Arrays.toString(matrix[0]));
//		System.out.println(Arrays.toString(matrix[1]));
//		System.out.println(Arrays.toString(matrix[2]));
//		System.out.println(matrix[0].length);
		printMatrix(matrix);
		int sumMatrix = sumMatrix(matrix);
		System.out.println(sumMatrix);
		int max = findMax(matrix);
		System.out.println(max);
		rowSum(matrix);
		System.out.println();
		columnSum(matrix);

		System.out.println(searchMatrix(matrix, 50));
		
		System.out.println(primaryDiagonalSum(matrix));
		
		System.out.println(secondaryDiagonalSum(matrix));

	}

	public static void printMatrix(int[][] matrix) {

		for (int i = 0; i < matrix.length; i++) {// row

			for (int j = 0; j < matrix[i].length; j++) {// cplumn
				System.out.print(matrix[i][j] + " ");

			}
			System.out.println();
		}

	}

	public static int sumMatrix(int[][] matrix) {

		int sum = 0;

		for (int i = 0; i < matrix.length; i++) {// row

			for (int j = 0; j < matrix[i].length; j++) {// col

				sum = sum + matrix[i][j];

			}

		}

		return sum;

	}

	public static int findMax(int[][] matrix) {

		int max = Integer.MIN_VALUE;

		for (int i = 0; i < matrix.length; i++) {// row

			for (int j = 0; j < matrix[i].length; j++) {// col

				if (matrix[i][j] > max) {
					max = matrix[i][j];
				}

			}

		}

		return max;

	}

	public static void rowSum(int[][] matrix) {

		for (int i = 0; i < matrix.length; i++) {// row

			int sum = 0;
			for (int j = 0; j < matrix[i].length; j++) {// col

				sum += matrix[i][j];

			}
			System.out.println("row-sum " + sum);

		}

	}

	public static void columnSum(int[][] matrix) {

		for (int j = 0; j < matrix[0].length; j++) {

			int sum = 0;
			for (int i = 0; i < matrix.length; i++) {
				sum += matrix[i][j];

			}
			System.out.println("col-sum " + sum);
		}

	}

	public static boolean searchMatrix(int[][] matrix, int target) {

		for (int i = 0; i < matrix.length; i++) {// row

			for (int j = 0; j < matrix[i].length; j++) {// col

				if (matrix[i][j] == target) {

					return true;
				}

			}

		}

		return false;

	}

	public static int primaryDiagonalSum(int[][] matrix) {

		int sum = 0;

		for (int i = 0; i < matrix.length; i++) {

			sum += matrix[i][i];// no need of two loops primary diagonal both row and col value is same;

		}
		return sum;

	}
	
	
	public static int secondaryDiagonalSum(int[][] matrix) {

		int sum = 0;

		for (int i = 0; i < matrix.length; i++) {

			int j = matrix.length -1- i;
			sum += matrix[i][j];

		}
		return sum;

	}
}
