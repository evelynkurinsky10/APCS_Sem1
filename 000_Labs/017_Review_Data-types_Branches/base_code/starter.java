/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		System.out.println("What is your name?");
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		System.out.println("What is your title? Ex. The Slayer of Dragons.");
		String title = sc.nextLine();
		System.out.println("What would you like to be: a Wizard, Warrior, or a Rogue");
		String role = sc.nextLine();
		
		if (role.equals("Wizard") || role.equals("wizard")) {
			System.out.println("You have chosen the Wizard! Excelsior!");
		}
		else if (role.equals("Warrior") || role.equals("warrior")) {
			System.out.println("You have chosen the Warrior! Huzzah!");
		}
		else if (role.equals("Rogue") || role.equals("rogue")) {
			System.out.println("You have chosen the Rogue! How cunning!");
		}
		else {
			System.out.println("You have not chosen a role.");
		}
		
		System.out.println("You have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.");
		int skillPoints = 20;
		
		System.out.println("Strength (1-10):");
		int strength = sc.nextInt();
			while (strength > 10) {
				System.out.println("Please input a smaller value from 1-10.");
				System.out.println("Strength (1-10):");
				strength = sc.nextInt();
			}
			if (skillPoints<0) {
				System.out.print("You have run out of skill points. Game over.");
			}
			
		skillPoints = skillPoints - strength;
		System.out.println("You have " + skillPoints + " points left to spend.");
	

		System.out.println("Dexteriry (1-10):");
		int dexterity = sc.nextInt();
			while (dexterity > 10) {
				System.out.println("Please input a smaller value from 1-10.");
				System.out.println("Strength (1-10):");
				dexterity = sc.nextInt();
			}
			
		if (skillPoints<0) {
				System.out.print("You have run out of skill points. Game over.");
		}
			
		skillPoints = skillPoints - dexterity;
		System.out.println("You have " + skillPoints + " points left to spend.");
		
		
		System.out.println("Intelligence (1-10):");
		int intelligence = sc.nextInt();
			while (intelligence > 10) {
				System.out.println("Please input a smaller value from 1-10.");
				System.out.println("Strength (1-10):");
				intelligence = sc.nextInt();
			}
			while (intelligence>skillPoints) {
				System.out.println("You do not have enough skill points. You must input a lower number.");
				intelligence = sc.nextInt();
			}
			
			skillPoints = skillPoints - intelligence;
			System.out.println("You have " + skillPoints + " points left to spend.");


		System.out.println("Charisma (1-10):");
		int charisma = sc.nextInt();
			while (charisma > 10) {
				System.out.println("Please input a smaller value from 1-10.");
				System.out.println("Strength (1-10):");
				charisma = sc.nextInt();
			}
			while (charisma>skillPoints) {
				System.out.println("You do not have enough skill points. You must input a lower number.");
				charisma = sc.nextInt();
			}
			
		skillPoints = skillPoints - charisma;
		System.out.println("You have " + skillPoints + " points left to spend for next time.");
		
		System.out.println("--------------------------------------------------");
		System.out.println("You are " + name + ", the " + title +" of CVHS.");
		System.out.println("You are a " + role + " with the following attributes:");
		System.out.println("Strength - " + strength +".");
		System.out.println("Dexterity - " + dexterity +".");
		System.out.println("Intelligence - " + intelligence +".");
		System.out.println("Charisma - " + charisma +".");
		System.out.println(" ");
		System.out.print("Good luck on your quest!!");
	}
}
