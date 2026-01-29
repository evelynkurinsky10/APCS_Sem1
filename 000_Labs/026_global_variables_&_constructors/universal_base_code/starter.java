/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BankAccount a = new BankAccount();
		BankAccount b = new BankAccount(true, 232413.21, "James Johnson");
		BankAccount c = new BankAccount(true, 10000.23, "Jessica Joven");
		BankAccount d = new BankAccount("Jamie Jones", 1230321.123, false);
		
		a.printAccount();
		System.out.println("------------------------------------");
		System.out.println(" ");
		b.printAccount();
		System.out.println("------------------------------------");
		System.out.println(" ");
		c.printAccount();
		System.out.println("------------------------------------");
		System.out.println(" ");
		d.printAccount();

		
		
	}
}

