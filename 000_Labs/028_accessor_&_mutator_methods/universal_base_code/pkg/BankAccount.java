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
	double deposit = 0;
	double withdraw = 0;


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
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
	public double getBalance() {
		return balance;
	}
	public void closeAccount() {
		isActive = false;
	}
	public void isActive(boolean isActive) {
		this.isActive = isActive;
	}
	public void deposit(double deposit) {
		if (isActive == true) {
			this.deposit = deposit;
		}
		balance = balance + deposit;
	}
	public void withdraw(double withdraw) {
		if (isActive == true) {
			if (withdraw<=balance) {
				this.withdraw = withdraw;
				balance = balance -withdraw;
			}
		}
	}
}