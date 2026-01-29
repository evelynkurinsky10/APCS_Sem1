import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int number = (int)(Math.random()*1001);
		System.out.print("Guess a number 1-1000:");
		int guess = sc.nextInt();
		if (number == guess) {
			System.out.println("This number is correct!");
		}
		else if (guess>number){
			System.out.println("Your guess is a higher number than the number");
		}
		else if (guess<number) {
			System.out.print("Your guess is lower than the number.");
		}
	}
}