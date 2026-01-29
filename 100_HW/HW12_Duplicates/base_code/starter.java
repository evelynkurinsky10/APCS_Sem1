/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int [] array = new int[20];
		int duplicates = 0;
		System.out.print("These are the numbers:");
		for (int i = 0; i<20; i++) {
			array[i] = (int)(Math.random()*10+1);
			System.out.print(" "+array[i]);
		}
		System.out.println(" ");
		System.out.println("------------------------------------------------------------------");
		int targetNum = (int)(Math.random()*10+1);
		System.out.println("The random number to look for is: "+targetNum);
		for (int a = 0; a<20; a++) {
			if (array[a]==targetNum) {
				System.out.println("Duplicate found at index "+a);
				duplicates++;
			}
		}
		System.out.println("There were "+duplicates+" duplicates!");
		System.out.println("------------------------------------------------------------------");
		for (int b = 0; b<19; b++) {
			int c = b+1;
			if (array[b] == array[c]) {
				System.out.println("At indexes "+b+" and "+c+" there was a duplicate of "+array[b]);
			}
		}
	}
}
