/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Dog one = new Dog("Lola");
		one.setAge(6);
		Dog two = new Dog("Joey", "Weiner Dog");
		
		if (one.isSleeping()==true) {
			System.out.println(one.getName()+" is asleep!");
		}
		else if (one.isSleeping()==false) {
			System.out.println(one.getName()+" is not asleep!");
			one.bark();
			if (two.isSleeping()==true) {
				System.out.println(two.getName()+" was asleep, but "+one.getName()+" woke him up!");
				two.bark();
			}
			else {
				System.out.println(two.getName()+" wants to join "+one.getName()+"!");
				two.bark();
			}
		}
	}
}
