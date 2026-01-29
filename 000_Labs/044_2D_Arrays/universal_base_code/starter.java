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
		int [][]arr = new int[3][5];
		int average = 0;
		int counter = 0;
		for (int r = 0; r<arr.length; r++) {
			for (int c = 0; c<arr[0].length; c++) {
				arr[r][c] = (int)(Math.random()*10+1);
				average = average+arr[r][c];
				counter++;
			}
		}
		System.out.print(average/counter);
	
		
	}
}
