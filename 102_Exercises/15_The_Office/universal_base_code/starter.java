/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee michael = new Employee();
		Employee dwight = new Employee(1987, "Dwight", "Schrute", 4416.66);
		Employee jim = new Employee(2474, "Jim", "Halpert", 4416.66);
		Employee pam = new Employee(2011, "Pam", "Beesly", 2250);
		Employee evelyn = new Employee(2345, "Evelyn", "Kurinsky", 9999.23);
		
		michael.raiseSalary(12);
		dwight.raiseSalary(8);
		jim.raiseSalary(37);
		pam.raiseSalary(293);
		evelyn.raiseSalary(146);
		
		
		michael.employeeToString();
		dwight.employeeToString();
		jim.employeeToString();
		pam.employeeToString();
		evelyn.employeeToString();
		
		System.out.println("Michael's salary is: $"+ michael.getSalary());
		System.out.println("Dwight's salary is: $"+ dwight.getSalary());
		System.out.println("Jim's salary is: $"+ jim.getSalary());
		System.out.println("Pam's salary is: $"+ pam.getSalary());
		System.out.println("Evelyn's salary is: $"+ evelyn.getSalary());
		System.out.println("-----------------------------------------");
		
		System.out.println("Michael's annual salary is: $"+ michael.getAnnualSalary());
		System.out.println("Dwight's annual salary is: $"+ dwight.getAnnualSalary());
		System.out.println("Jim's annual salary is: $"+ jim.getAnnualSalary());
		System.out.println("Pam's annual salary is: $"+ pam.getAnnualSalary());
		System.out.println("Evelyn's annual salary is: $"+evelyn.getAnnualSalary());
	}
}
