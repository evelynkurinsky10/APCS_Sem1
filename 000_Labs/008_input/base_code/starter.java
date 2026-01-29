/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		System.out.println("What is your name?");
		Scanner sc = new Scanner(System.in);
		String text1 = sc.nextLine();
		System.out.println("How old are you?");
		int number2 = sc.nextInt();
		System.out.print("What month is your birthday in?");
		String text3 = sc.nextLine();
		System.out.println(" ");
		String text4 = sc.nextLine();
		System.out.println("What day were you born in?");
		int number4 = sc.nextInt();
		System.out.println("What year were you born in?");
		int number5 = sc.nextInt();
		System.out.println("How much is a buck fifty?");
		double number6 = sc.nextDouble();
	}
}
