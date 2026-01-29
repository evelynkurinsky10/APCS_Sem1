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
	public BankAccount(String a) {
		isActive = true;
		balance = 0;
		accountNumber = nextAccountNumber;
		nextAccountNumber++;
		owner = a;
		
	}
	public BankAccount(String b, double c) {
		isActive = true;
		balance = c;
		accountNumber = nextAccountNumber;
		nextAccountNumber++;
		owner = b;
	}

	// -------METHODS-------
	public void displayAccountInfo() {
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
	
	public void checkBalance() {
		System.out.println("The balance on this account is : $"+balance);
	}
	
}