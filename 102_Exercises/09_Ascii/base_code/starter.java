/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Would you like to print out an animal, object, or face?");
		String art = sc.nextLine();
		String animal;
		String object;
		String face;
		
		if ((art.equals("Animal")) || (art.equals("animal"))) {
			System.out.println("       X                     X        ");
			System.out.println("       XXX                   XXX   ");
			System.out.println("      XX XX                 XX XX   ");
			System.out.println("     XX   XX XXXXXXXXXXXXX XX   XX     ");
			System.out.println("  XXX     XXX           XXX     XXX  ");
			System.out.println(" XX                               XX ");
			System.out.println(" XX         XXXX       XXXX         XX ");
			System.out.println("XX          XXXX       XXXX           X");
			System.out.println("X           XXXX       XXXX           X");
			System.out.println("X                                     X");
			System.out.println("X         XXXXX XXXXXXX XXXXX         X");
			System.out.println("X         XXXXX   XXX   XXXXX         X");
			System.out.println("XX                XX                 XX");
			System.out.println(" XX          XX  XXXX   X           XX ");
			System.out.println("  XX          XXXX  XXXXX          XX  ");
			System.out.println("  XX                             XX   ");
			System.out.println("    XXXXXX                 XXXXXX  ");
			System.out.println("         XXXXXXXXXXXXXXXXXXX    ");
		}
		else if ((art.equals("object")) || (art.equals("Object"))) {
			System.out.println(" _       _");
			System.out.println("(_'-----'_)");
			System.out.println("(_'-----'_)");
		}
		else if ((art.equals("face")) || (art.equals("Face"))) {
			System.out.println(" XXXXXXXXXXX ");
			System.out.println("X           X");
			System.out.println("X  XX   XX  X");
			System.out.println("X     X     X");
			System.out.println("X  X     X  X");
			System.out.println("X   XXXXX   X");
			System.out.println(" XXXXXXXXXXX ");
		}
		while (((!art.equals("Animal")) && (!art.equals("animal"))) || ((!art.equals("object")) && (!art.equals("Object"))) || ((!art.equals("face")) && (!art.equals("Face")))){
			System.out.println("You did not enter one of the options. Please try again.");
			art = sc.nextLine();
		}
	}
}