/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	static Scanner sc = new Scanner(System.in);
	public static void toString(String a) {
		System.out.println(a);
		return;
	}
	public static void toStringCombined(String a, String b) {
		System.out.println(a+" "+b);
		return;
	}
	public static void main(String args[]) {
		System.out.println("Input two words:");
		String a = sc.nextLine();
		String b = sc.nextLine();
		toString(a);
		toStringCombined(a, b);
		
		
	}
}
