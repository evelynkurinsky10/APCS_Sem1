/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Warrior[] warrior = new Warrior[100];
		Wizard[] wizard = new Wizard[100];
		for (int i = 0; i<warrior.length; i++) {
			warrior[i] = new Warrior();
		}
		for (int i = 0; i<wizard.length; i++) {
			wizard[i] = new Wizard();
		}
		int wiz = 0;
		int leftWiz = wizard.length;
		int leftWar = warrior.length;
		int war = 0;
		while (wiz<wizard.length&&war<warrior.length) {
			wizard[wiz].attack(warrior[war]);
			if (warrior[war].isDead()) {
					war++;
					leftWar--;
				if (war==warrior.length){
					break;
				}
			}
			warrior[war].attack(wizard[wiz]);
			if (wizard[wiz].isDead()) {
				wiz++;
				leftWiz--;
			}
		}
		if (leftWar==0) {
			System.out.println("The wizards have won! They have "+leftWiz+" wizards left!");
		}
		else if (leftWiz==0) {
			System.out.println("The warriors have won! They have "+leftWar+" warriors left!");
		}
		
	}
}
