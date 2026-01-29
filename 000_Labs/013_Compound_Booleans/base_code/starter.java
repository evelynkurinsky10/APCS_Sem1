/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Input a number:");
		int number1 = sc.nextInt();
		System.out.println("Input another number:");
		int number2 = sc.nextInt();
		System.out.println("Input another number:");
		int number3 = sc.nextInt();
		
		if (number1 > number2 && number1 > number3) {
			System.out.println("The first number is the largest number.");
		}
		if (number2 > number1 && number2 > number3) {
			System.out.println("The second number is the largest number.");
		}
		if (number3 > number2 && number3 > number1) {
			System.out.println("The third number is the largest number.");
		}
		
		if (number1 < number2 && number1 < number3) {
			System.out.println("The first number is the smallest number.");
		}
		if (number2 < number1 && number2 < number2) {
			System.out.println("The second number is the smallest number.");
		}
		if (number3 < number2 && number3 < number1) {
			System.out.println("The third number is the smallest number.");
		}
	}
}
