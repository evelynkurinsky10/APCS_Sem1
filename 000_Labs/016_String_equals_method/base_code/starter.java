/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Would you like to be a Wizard, Warrior, or Rogue?");
		String answer = sc.nextLine();
		if (answer.equals("Wizard") || answer.equals("wizard")) {
			System.out.print("You have chosen Wizard! Excelsior!");
		}
		else if (answer.equals("Warrior") || answer.equals("warrior")) {
			System.out.print("You have chosen Warrior! For honor!");
		}
		else if (answer.equals("Rogue") || answer.equals("rogue")) {
			System.out.print("You have chosen Rogue! How cunning!");
		}
		else {
			System.out.print("You have chosen not to pick a role. Rerun the program.");
		}
	}
}
