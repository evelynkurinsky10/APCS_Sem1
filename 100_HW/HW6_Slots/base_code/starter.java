/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int wager = 0;
		int one;
		int two;
		int three;
		int money = 100;
		String answer;
		
		System.out.println("Slot Machine Rules: ");
		System.out.println("1. Each player starts with $100.");
		System.out.println("2. Input a wager less than your total amount of money.");
		System.out.println("3. The slot machine will roll 3 numbers from 1 to 10.");
		System.out.println("	a. If two numbers match, you double your money.");
		System.out.println("	b. If three numbers match, you triple your money.");
		System.out.println("	c. If none match, you lose your money.");
		System.out.println("--------------------------------------------------");
		System.out.println(" ");
		
		System.out.println("Would you like to play the slots?  Yes/yes/Y/y");
		answer = sc.nextLine();
		
		while (((!answer.equals("Yes")) && (!answer.equals("yes")) && (!answer.equals("Y")) && (!answer.equals("y"))) && ((!answer.equals("No")) && (!answer.equals("no")) && (!answer.equals("n")) && (!answer.equals("N")))) {
			System.out.println("That wasn't quite the correct answer. Try again.");
			System.out.println("--------------------------------------------------");
			System.out.println("Would you like to play the slots?  Yes/yes/Y/y");
			answer = sc.nextLine();
		}
		
		while ((answer.equals("Yes")) || (answer.equals("yes")) || (answer.equals("Y")) || (answer.equals("y"))) {
			System.out.println("You have $"+money+". How much would you like to wager?");
			wager = sc.nextInt();
			sc.nextLine();
				while (wager>money) {
				System.out.println("You do not have the funds for this wager. Please input a smaller number.");
				wager = sc.nextInt();
				sc.nextLine();
				}
		
			System.out.println("Great! Let's play!!!");
			System.out.println("Your roles are:");
			
			one = (int)(Math.random()*9);
			two = (int)(Math.random()*9);
			three = (int)(Math.random()*9);
			
			System.out.println("_____________________");
			System.out.println("| "+one+" | "+two+" | "+three);
			System.out.println("_____________________");
			
				if ((one==two || one ==three || two==three)) {
					System.out.println("You won! Your wager has now been doubled");
					money = wager*2+money;
					System.out.println("You now have $"+money);
					System.out.println("--------------------------------------------------");
				}
				
				if (one==two && one==three) {
					System.out.println("JACKPOT! Your wager has now been tripled!!");
					money = wager*3+money;
					System.out.println("You now have $"+money);
					System.out.println("--------------------------------------------------");
				}
				
				if (one!=two && one!=three && two!=three) {
					System.out.println("You didn't win this time. Maybe next time.");
					money = money-wager;
					System.out.println("You now have $"+money);
					System.out.println("--------------------------------------------------");
				}	
				if (money == 0) {
					System.out.println("You have run out of money! Thanks for coming, come back soon!");
					break;
				}
			System.out.println("Would you like to play the slots?  Yes/yes/Y/y");
			answer = sc.nextLine();
				
		}
	
		if ((answer.equals("No")) || (answer.equals("no")) || (answer.equals("n")) || (answer.equals("N"))) {
			System.out.println("Sad to see you go! You still have $100 left. Come again soon! Thanks!");
		}
	}
}