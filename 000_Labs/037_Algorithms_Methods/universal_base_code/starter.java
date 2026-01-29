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
		int [] array = new int[100];
		for (int i = 0; i<array.length; i++) {
			array[i] = (int)(Math.random()*100+1);
		}
		toStringArray(array);
		System.out.println("The average is " + getArrayAverage(array));
		System.out.println("The max is "+getArrayMax(array));
		System.out.println("The min is " + getArrayMin(array));
	}
	
	public static void toStringArray(int[] args) {
		for (int i = 0; i<args.length; i++) {
			System.out.println(args[i]);
		}
	}

	public static int getArrayAverage(int[] arr) {
		int average = 0;
		for (int i = 0; i<arr.length; i++) {
			average = average + arr[i];
		}
		average = average/arr.length;
		return average;
	}

	public static int getArrayMax(int[] args) {
		int max = Integer.MIN_VALUE;
		for (int i = 0; i<args.length; i++) {
			if (args[i]>max) {
				max = args[i];
			} 
		}
		return max;
	}

	public static int getArrayMin(int[] args) {
		int min = Integer.MAX_VALUE;
		for (int i = 0; i<args.length; i++) {
			if (args[i] < min) {
				min = args[i];
			}
		}
		return min;
	}

}