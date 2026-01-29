/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int number= (int)(Math.random()*1000+1);
		System.out.print("Please enter a number between 1 and 1000:");
		int guess = sc.nextInt();
		
		while (guess != number) {
			if (guess > number) {
				System.out.println("Your number was too high, guess again.");
			}
			if (guess < number) {
				System.out.println("Your number was too low, guess again.");	
			}
			guess = sc.nextInt();
		}
		if (guess==number) {
			System.out.print("You got the number! Congrats!");
		}

		
	}
}
