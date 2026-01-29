/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your name?");
		String name = sc.nextLine();
		System.out.println("How many times would you like your name to be printd out?");
		int number = sc.nextInt();
		int time = 0;
		
			while (time<number) {
				if (time == number) {
					break;
				}
				System.out.println(name);
				time = time +1;
			}
		


		
	}
}
