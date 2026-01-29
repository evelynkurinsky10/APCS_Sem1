/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	static Scanner sc = new Scanner(System.in);
	public static int pow(int a, int b) {
		int result = 1;
		while (b!=0) {
			result *= a;
			b--;
		}
		return result;
	}
	public static void main(String args[]) {
		System.out.println("Input two numbers");
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println(pow(a, b));
	}
}
