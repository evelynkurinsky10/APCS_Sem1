/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Input your first number:");
		int number1 = sc.nextInt();
		System.out.print("Input your second number:");
		int number2 = sc.nextInt();
		
		if (number2>number1) {
			System.out.print(number1+" - "+number2+" is your range.");
			int range1 = (int)(Math.random()*(number2-number1+1)+number1);
			System.out.println(" "+range1+" is a number in your range.");
		}
		while (number2<number1){
			System.out.println("Your second number must be greater than your first number. Input a new second number:");
			number2 = sc.nextInt();
		}
	
		System.out.println("Here are five numbers generated in that range:");
		
		int counter = 0;
		while (counter<5) {
			System.out.print((int)(Math.random()*(number2-(number1))+number1));
			System.out.print(" ");
			counter =  counter+1;
		}
	}
}