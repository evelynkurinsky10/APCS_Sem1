/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int number = (int)(Math.random()*1001);
		System.out.print("Guess a number 1-1000:");
		int guess = sc.nextInt();
		if (number == guess) {
			System.out.println("This number is correct!");
		}
		else {
			System.out.println("This number is incorrect.");
			System.out.print("The number was "+number);
		}
	}
}
