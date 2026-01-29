/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("How many rows"); 
		int rows = sc.nextInt();
		System.out.println("How many columns");
		int columns = sc.nextInt();
		int [][] arr = new int[rows][columns];
		
		for (int r = 0; r<arr.length; r++) {
			for (int c = 0; c<arr[0].length; c++) {
				arr[r][c] = (int)(Math.random()*10+1);
			}
		}
		
		System.out.println("Pick a row");
		int av = sc.nextInt();
		System.out.println("The average is "+average(av, arr));
		
		System.out.println("The average of the array is "+averAge(arr));
		System.out.print("All of the values of the array : ");
		printAll(arr);
		
	}
	
	public static int average(int row, int[][] arr) {
		int average = 0;
		int r = row;
		while (row == r) {
			for (int c = 0; c<arr[0].length; c++) {
				average = average + arr[row][c];
			}
			r--;
		}
		average = average/arr[0].length;
		return average;
	}
	
	public static int averAge(int[][] arr) {
		int average = 0;
		int counter = 0;
		for (int r = 0; r<arr.length; r++) {
			for (int c = 0; c<arr[0].length; c++) {
				average = average + arr[r][c];
				counter++;
			}
		}
		average = average/counter;
		return average;
	}
	
	public static void printAll(int[][] arr) {
		for (int r = 0; r<arr.length; r++) {
			for (int c = 0; c<arr[0].length; c++) {
				System.out.print((arr[r][c]));
				System.out.println();
			}
		}
	}
}
