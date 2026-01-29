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
		System.out.println("What symbol would you like to use?");
		Scanner sc = new Scanner(System.in);
		String symbol = sc.nextLine();
		System.out.println("How many rows would you like?");
		int rows = sc.nextInt();
		System.out.println("How many columns would you like?");
		int columns = sc.nextInt();
		int [][] arr = new int[rows][columns];
		
		for (int r = 0; r<arr.length; r++) {
			for (int c = 0; c<arr[0].length; c++) {
				System.out.print(symbol);
			}
			System.out.println();
		}

		
	}
}
