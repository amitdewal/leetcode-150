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
		
		int[][] matrix1 = {
			    {1, 2, 3},
			    {4, 5, 6}
			};
		int[][] transpose = transpose(matrix1);
		printMatrix(transpose);
		System.out.println("_____________________");
		transposeInPlace(matrix);
		printMatrix(matrix);
		System.out.println("_____________________");
		reverseRows(matrix);
		printMatrix(matrix);
		
		int[][] matrixR = {
			    {3, 1, 2},
			    {5, 6, 4},
			    {9, 7, 8}
			};
//		rotate(matrixR);
		
		
		sortRows(matrixR);
		printMatrix(matrixR);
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
	
	
	public static int[][] transpose(int[][] matrix) {
		
		int row = matrix.length;
		int col = matrix[0].length;
		int[][] result = new int[col][row];
		
		for (int i = 0; i < row; i++) {
			
			for (int j =0; j < col;j++) {
				   result[j][i] = matrix[i][j];
				
			}
			
		}
		return result;
		
	}
	
	
	public static void transposeInPlace(int[][] matrix) {
		int n = matrix.length;

		for (int i = 0; i < n; i++) {

			for (int j = i + 1; j < n; j++) {

				int temp = matrix[i][j];
				matrix[i][j] = matrix[j][i];
				matrix[j][i] = temp;
			}

		}
	}

	
	public static void reverseRows(int[][] matrix) {
		
		for (int i = 0; i < matrix.length; i++) {
			int left = 0;
			int right = matrix[i].length - 1;

			while (left < right) {

				int temp = matrix[i][left];
				matrix[i][left] = matrix[i][right];
				matrix[i][right] = temp;
				
				left++;
				right--;
			}

		}
	}
	
	public static void rotate(int[][] matrix) {

		// transpose logic
		int n = matrix.length;

		for (int i = 0; i < n; i++) {

			for (int j = i + 1; j < n; j++) {

				int temp = matrix[i][j];
				matrix[i][j] = matrix[j][i];
				matrix[j][i] = temp;
			}

		}

		// reverse row

		for (int i = 0; i < matrix.length; i++) {

			int left = 0;
			int right = matrix[i].length - 1;

			while (left < right) {
				int temp = matrix[i][left];
				matrix[i][left] = matrix[i][right];
				matrix[i][right] = temp;
				left++;
				right--;
			}
		}
	}
	
	  public static void sortRows(int[][] matrix) {
		  
		  for (int i = 0; i < matrix.length; i++) {// means row
			  
			  Arrays.sort(matrix[i]);// means row element/row array
			
		}
	  }
}
