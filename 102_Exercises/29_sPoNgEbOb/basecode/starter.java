/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please input a sentence or phrase");
		String sentence = sc.nextLine();
		String newSentence = " ";
		
		for (int i = 0; i<sentence.length(); i++) {
			String letter = sentence.substring(i, i+1);
			if (i%2!=0) {
				letter = letter.toUpperCase();
			} 
			else {
				letter = letter.toLowerCase();
			}
			newSentence = newSentence + letter;
		}
		
		System.out.print(newSentence);
	

	}
}
