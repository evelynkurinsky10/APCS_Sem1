/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter a number:");
	int number = sc.nextInt();
	System.out.println("Here are the next 5 numbers:");
	System.out.print(number+1+", ");
	System.out.print(number+2+", ");
	System.out.print(number+3+", ");
	System.out.print(number+4+", ");
	System.out.println(number+5);
	
	System.out.println("Here are the next 5 multiples of your number:");
	System.out.print(number*2+", ");
	System.out.print(number*3+", ");
	System.out.print(number*4+", ");
	System.out.print(number*5+", ");
	System.out.println(number*6);
	
	System.out.println("This is your number divided by 100:");
	double doubleNumber = number;
	System.out.println(doubleNumber/100);
	
	System.out.println("This is your number divided by 10:");
	System.out.print(doubleNumber/10);

	}
}
