/*
 *	Author:
 *  Date:
 * 	Collaborator: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input your first number:");
		int number1 = sc.nextInt();
		System.out.println("Input your second number:");
		int number2 = sc.nextInt();
		
		int answer1 = number1%2;
		int answer2 = number2%2;
		
		int tres1 = number1%3;
		int tres2 = number2%3;
		
		int cuatro1 = number1%4;
		int cuatro2 = number2%4;
		
		int cinco1 = number1%5;
		int cinco2 = number2%5;
		
		
		if (answer1>0){
			System.out.println("The first integer is odd.");
		}
		else {
			System.out.println("The first integer is even.");
		}
		if (answer2>0){
			System.out.println("The second integer is odd.");
		}
		else {
			System.out.println("The second integer is even.");
		}
		
		
		if (tres1>0){
			System.out.println("The first integer is not divisable by three.");
		}
		else {
			System.out.println("The first integer is divisable by three.");
		}
		if (tres2>0){
			System.out.println("The second integer is not divisable by three.");
		}
		else {
			System.out.println("The second integer is divisable by three.");
		}
		
		
		if (cuatro1>0){
			System.out.println("The first integer is not divisable by four.");
		}
		else {
			System.out.println("The first integer is divisable by four.");
		}
		if (cuatro2>0){
			System.out.println("The second integer is not divisable by four.");
		}
		else {
			System.out.println("The second integer is divisable by four.");
		}
		
		
		if (cinco1>0){
			System.out.println("The first integer is not divisable by five.");
		}
		else {
			System.out.println("The first integer is divisable by five.");
		}
		if (cinco2>0){
			System.out.println("The second integer is not divisable by five.");
		}
		else {
			System.out.println("The second integer is divisable by five.");
		}
		
		
		if (tres1>0 && cuatro1>0 && cinco1>0){
			System.out.println("The first integer is not divisable by three, four, or five.");
		}
		if (tres2>0 && cuatro2>0 && cinco2>0){
			System.out.println("The second integer is not divisable by three, four, or five.");
		}
		
		
	}
}
