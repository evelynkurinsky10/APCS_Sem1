/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	String owner;
	public static int nextAccountNumber = (int)(Math.random()*50+50);
	int accountNumber;
	double balance;
	boolean isActive;


	// -------CONSTRUCTORS-------
	public BankAccount() {
		owner = "unknown";
		isActive = true;
		accountNumber = nextAccountNumber;
		nextAccountNumber++;
		balance = 0;
	}
	public BankAccount(boolean a, double b, String c) {
		isActive = a;
		balance = b;
		accountNumber = nextAccountNumber;
		nextAccountNumber++;
		owner = c;
		
	}
	public BankAccount(String d, double x, boolean o) {
		isActive = o;
		balance = x;
		accountNumber = nextAccountNumber;
		nextAccountNumber++;
		owner = d;
	}

	// -------METHODS-------
	public void printAccount() {
		System.out.println("Account Number : "+accountNumber);
		System.out.println("Owner : "+owner);
		System.out.println("Balance : $"+balance);
		System.out.print("Account Status : ");
			if (isActive==true) {
				System.out.println("Active");
			}
			else {
				System.out.println("Inactive");
			}
	}
}