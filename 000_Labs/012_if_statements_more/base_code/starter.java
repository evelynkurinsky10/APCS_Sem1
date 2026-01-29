/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input your first number");
		int number1 = sc.nextInt();
		System.out.println("Input your second number");
		int number2 = sc.nextInt();
		
		if (number1 != number2){
			System.out.println("Your two numbers are different.");
		}
		else {
			System.out.print("Your two numbers are equal.");
		}
	}
}
