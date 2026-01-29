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
		int [] array = new int[10];
		int i = 0;
		int num = 9;
		while (i<array.length) {
			array[i] = num;
			System.out.println(array[i]);
			i++;
			num--;
		}
		
	}
}
