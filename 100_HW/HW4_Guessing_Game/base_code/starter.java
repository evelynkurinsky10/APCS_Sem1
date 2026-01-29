/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		int game = (int)(Math.random()*((3-1)+1)+1);
		
		if (game == 1) {
		
			System.out.println("The goal of this game is to guess a word with two hints!");
			System.out.println("Here is your first hint:");
			System.out.println("The item is a fruit.");
			System.out.println("What is your first guess?");
			String guess1 = sc.nextLine();
			String guess2 = "";
		
			if ((guess1.equals("Apple")) || (guess1.equals("apple"))) {
				System.out.println("Congratulations! You guessed the word!");
			}
			else if ((!guess1.equals("Apple")) && (!guess1.equals("apple"))) {
				System.out.println("Sadly, that was not the word. Here is your next hint:");
				System.out.println("The fruit is red.");
				System.out.println("What is your final guess?");
				guess2 = sc.nextLine();
			}
			if ((guess2.equals("Apple")) || (guess2.equals("apple"))){
				System.out.println("Congratulations! You won!");
			}
			else if ((!guess2.equals("Apple")) && (!guess2.equals("apple")) && (!guess1.equals("Apple")) && (!guess1.equals("apple"))) {
				System.out.println("You lost the game.");
			}
		}
			
		else if (game == 2)	{
			
			System.out.println("The goal of this game is to guess a word with two hints!");
			System.out.println("Here is your first hint:");
			System.out.println("The word is a color");
			System.out.println("What is your first guess?");
			String guess3 = sc.nextLine();
			String guess4 = "";
		
			if ((guess3.equals("Pink")) || (guess3.equals("pink"))) {
				System.out.println("Congratulations! You guessed the word!");
			}	
			else if ((!guess3.equals("Pink")) && (!guess3.equals("pink"))) {
				System.out.println("Sadly, that was not the word. Here is your next hint:");
				System.out.println("The color is not in the rainbow.");
				System.out.println("What is your final guess?");
				guess4 = sc.nextLine();
			}
			if ((guess4.equals("Pink")) || (guess4.equals("pink"))){
				System.out.println("Congratulations! You won!");
			}
			else if ((!guess4.equals("Pink")) && (!guess4.equals("pink")) && (!guess3.equals("Pink")) && (!guess3.equals("pink"))) {
				System.out.println("You lost the game.");
			}
		}	
		
		else if (game == 3) {
		
			System.out.println("The goal of this game is to guess a word with two hints!");
			System.out.println("Here is your first hint:");
			System.out.println("The word is a household object.");
			System.out.println("What is your first guess?");
			String guess5 = sc.nextLine();
			String guess6 = "";
		
			if ((guess5.equals("Microwave")) || (guess5.equals("microwave"))) {
				System.out.println("Congratulations! You guessed the word!");
			}
			else if ((!guess5.equals("Microwave")) && (!guess5.equals("microwave"))) {
				System.out.println("Sadly, that was not the word. Here is your next hint:");
				System.out.println("The object is found in the kitchen.");
				System.out.println("What is your final guess?");
				guess6 = sc.nextLine();
			}
			if ((guess6.equals("Microwave")) || (guess6.equals("microwave"))){
				System.out.println("Congratulations! You won!");
			}
			else if ((!guess6.equals("Microwave")) && (!guess6.equals("microwave")) && (!guess5.equals("Microwave")) && (!guess5.equals("microwave"))) {
				System.out.println("You lost the game.");
			}
		}
		
	}
}
