/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input a sentence/phrase");
		String sentence = sc.nextLine();
		System.out.print(getPig(sentence));
		
	}
	
	
	
	
	public static String getPig(String sentence) {
		String answer = " ";
		String word = " ";
		String special = " ";
		while(sentence.indexOf(" ")!=-1) {
			int space = sentence.indexOf(" ");
			word = sentence.substring(0, space);
			if (word.substring(0,1).equalsIgnoreCase("a") || word.substring(0,1).equalsIgnoreCase("e") || word.substring(0,1).equalsIgnoreCase("i") || word.substring(0,1).equalsIgnoreCase("o") || word.substring(0,1).equalsIgnoreCase("u")){
				word = word+"-way";
				answer = answer+" "+word;
				word = " ";
				sentence = sentence.substring(space+1);
			}
			else if (!(word.substring(0,1).equalsIgnoreCase("a") || word.substring(0,1).equalsIgnoreCase("e") || word.substring(0,1).equalsIgnoreCase("i") || word.substring(0,1).equalsIgnoreCase("o") || word.substring(0,1).equalsIgnoreCase("u"))) {
				if (word.length() <= 2) {
					if  (word.substring(1).equalsIgnoreCase("a") || word.substring(1).equalsIgnoreCase("e") || word.substring(1).equalsIgnoreCase("i") || word.substring(1).equalsIgnoreCase("o") || word.substring(1).equalsIgnoreCase("u")) {
						String firstOne = sentence.substring(0,1);
						word = sentence.substring(1,space);
						word = word+"-"+firstOne+"ay";
						answer = answer+" "+word;
						sentence = sentence.substring(space+1);
					}
					else if (!(word.substring(1).equalsIgnoreCase("a") || word.substring(1).equalsIgnoreCase("e") || word.substring(1).equalsIgnoreCase("i") || word.substring(1).equalsIgnoreCase("o") || word.substring(1).equalsIgnoreCase("u"))) {
						String firstTwo = sentence.substring(0,2);
						word = sentence.substring(2,space);
						word = word+"-"+firstTwo+"ay";
						answer = answer+" "+word;
						sentence = sentence.substring(space+1);
					}
				}
				else if (word.length()>2) {
					if  (word.substring(1,2).equalsIgnoreCase("a") || word.substring(1,2).equalsIgnoreCase("e") || word.substring(1,2).equalsIgnoreCase("i") || word.substring(1,2).equalsIgnoreCase("o") || word.substring(1,2).equalsIgnoreCase("u")) {
						String firstOne = sentence.substring(0,1);
						word = sentence.substring(1, space);
						word = word+"-"+firstOne+"ay";
						answer = answer+" "+word;
						sentence = sentence.substring(space+1);
					}
					else if (!(word.substring(1,2).equalsIgnoreCase("a") || word.substring(1,2).equalsIgnoreCase("e") || word.substring(1,2).equalsIgnoreCase("i") || word.substring(1,2).equalsIgnoreCase("o") || word.substring(1,2).equalsIgnoreCase("u"))) {
						String firstTwo = sentence.substring(0,2);
						word = sentence.substring(2,space);
						word = word+"-"+firstTwo+"ay";
						answer = answer+" "+word;
						sentence = sentence.substring(space+1);
					}
				}
				word = " ";
			}
		}
		
		if (sentence.indexOf(" ")==-1) {
			word = sentence.substring(0);
			if (word.substring(0,1).equalsIgnoreCase("a") || word.substring(0,1).equalsIgnoreCase("e") || word.substring(0,1).equalsIgnoreCase("i") || word.substring(0,1).equalsIgnoreCase("o") || word.substring(0,1).equalsIgnoreCase("u")){
				word = word+"-way";
				answer = answer+" "+word;
				word = " ";
			}
			else if (!(word.substring(0,1).equalsIgnoreCase("a") || word.substring(0,1).equalsIgnoreCase("e") || word.substring(0,1).equalsIgnoreCase("i") || word.substring(0,1).equalsIgnoreCase("o") || word.substring(0,1).equalsIgnoreCase("u"))) {
				if (word.length() <= 2) {
					if  (word.substring(1).equalsIgnoreCase("a") || word.substring(1).equalsIgnoreCase("e") || word.substring(1).equalsIgnoreCase("i") || word.substring(1).equalsIgnoreCase("o") || word.substring(1).equalsIgnoreCase("u")) {
						String firstOne = sentence.substring(0,1);
						word = sentence.substring(1);
						word = word+"-"+firstOne+"ay";
						answer = answer+" "+word+special;
					}
					else if (!(word.substring(1).equalsIgnoreCase("a") || word.substring(1).equalsIgnoreCase("e") || word.substring(1).equalsIgnoreCase("i") || word.substring(1).equalsIgnoreCase("o") || word.substring(1).equalsIgnoreCase("u"))) {
						String firstTwo = sentence.substring(0,2);
						word = sentence.substring(2);
						word = word+"-"+firstTwo+"ay";
						answer = answer+" "+word+special;
					}
				}
				else if (word.length()>2) {
					if  (word.substring(1,2).equalsIgnoreCase("a") || word.substring(1,2).equalsIgnoreCase("e") || word.substring(1,2).equalsIgnoreCase("i") || word.substring(1,2).equalsIgnoreCase("o") || word.substring(1,2).equalsIgnoreCase("u")) {
						String firstOne = sentence.substring(0,1);
						word = sentence.substring(1);
						word = word+"-"+firstOne+"ay";
						answer = answer+" "+word+special;
					}
					else if (!(word.substring(1,2).equalsIgnoreCase("a") || word.substring(1,2).equalsIgnoreCase("e") || word.substring(1,2).equalsIgnoreCase("i") || word.substring(1,2).equalsIgnoreCase("o") || word.substring(1,2).equalsIgnoreCase("u"))) {
						String firstTwo = sentence.substring(0,2);
						word = sentence.substring(2);
						word = word+"-"+firstTwo+"ay";
						answer = answer+" "+word+special;
					}
				}
				word = " ";
			}
		}
		return answer;
	}
}	
