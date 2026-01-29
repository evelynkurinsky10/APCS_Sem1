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
		int [] array = new int[(int)(Math.random()*149+51)];
		
		for(int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*100+1);
		}
		
		int min = Integer.MAX_VALUE;
		for (int a = 0; a<array.length; a++) {
			if (array[a]<min) {
				min = array[a];
			}
		}
		
		System.out.println("The minimum value of the array is "+min);
		
		int max = Integer.MIN_VALUE;
		for (int i = 0; i<array.length; i++) {
			if (array[i]>max) {
				max = array[i];
			}
		}
		
		System.out.println("The maximum value of the array is "+max);
		
		int total = 0;
		int average = 0;
		
		for (int i = 0; i<array.length; i++) {
			total = array[i]+total;
		}
		
		average = total/array.length;
		System.out.println("The average of the values is "+average);
		
	}
}
