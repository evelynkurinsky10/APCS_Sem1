/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a phrase");
		String phrase = sc.nextLine();
		String answer = " ";
		String word = " ";
		int space = 0;
		while(phrase.indexOf(" ")!=-1) {
			space = phrase.indexOf(" ");
			word = phrase.substring(0, space);
			phrase = phrase.substring(space+1);
			answer = word+" "+answer;
		}
		if (phrase.indexOf(" ")==-1) {
			word = phrase.substring(0);
			answer = word+" "+answer;
		}
		System.out.print(answer);
	}
}

