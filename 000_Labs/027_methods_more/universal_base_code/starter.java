/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		BankAccount a;
		int typeOfInformation;
		String owner = new String(" ");
		double balance = 0;
		
		System.out.println("Would you like to create a bank account y/n");
		String answer = sc.nextLine();
			while (!answer.equals("y") && !answer.equals("n")) {
				System.out.println("Please input one of the choices: y/n");
				answer = sc.nextLine();
			}
			if (answer.equals("y")) {
				System.out.println("Would you like to have (1) no information, (2) just your name, or (3) your name and an initial deposit?");
				typeOfInformation = sc.nextInt();
				sc.nextLine();
				if (typeOfInformation == 1) {
					a = new BankAccount();
					a.checkBalance();
					System.out.println("--------------------------------------");
					System.out.println(" ");
					a.displayAccountInfo();
				}
				else if (typeOfInformation == 2) {
					System.out.println("What name would you like your account to be under?");
					owner = sc.nextLine();
					a = new BankAccount(owner);
					a.checkBalance();
					System.out.println(" ");
					System.out.println("--------------------------------------");
					a.displayAccountInfo();
				}
				else if (typeOfInformation == 3) {
					System.out.println("What name would you like your account to be under?");
					owner = sc.nextLine();
					System.out.println("How much would you like to deposit?");
					balance = sc.nextInt();
					a = new BankAccount(owner, balance);
					a.checkBalance();
					System.out.println(" ");
					System.out.println("--------------------------------------");
					a.displayAccountInfo();
				}
				while (typeOfInformation!=1 && typeOfInformation!=2 && typeOfInformation!=3) {
					System.out.println("Error. Would you like to have (1) no information, (2) just your name, or (3) your name and an initial deposit?");
					typeOfInformation = sc.nextInt();
				}
			}
			while (answer.equals("n")) {
				System.out.println("See you soon! Goodbye!");
				break;
			}
			
	}
}

