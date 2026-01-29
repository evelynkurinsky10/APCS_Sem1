/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input one integer and I will check if it is a prime number:");
		int integer = sc.nextInt();
		System.out.println(checkPrime(integer));
		System.out.println("Input one integer and I will print out every prime number less than it:");
		int integer2 = sc.nextInt();
		printPrimes(integer2);
		
	}
	public static boolean checkPrime(int a){
		int num = a-1;
		int yesPrime = 0;
		int noPrime = 0;
		boolean isPrime = false;
		while (num>=2){
			if (a%num==0) {
				noPrime++;
			}
			else {
				yesPrime++;
			}
			num--;
		}
		if (noPrime>0) {
			isPrime = false;
		}
		else if (noPrime==0 && num!=0)  {
			isPrime = true;
		}
		return isPrime;
	}
	
	public static void printPrimes(int a) {
		int num1;
		while (a>2) {
			num1 = a - 1;
			checkPrime(num1);
			if (checkPrime(num1)==true) {
				System.out.println(num1);
			}
			a--;
		}
	}
}
