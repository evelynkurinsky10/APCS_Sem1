/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();
        
        if(diff == 1){
            int i = 1;
            while(i>=1) {
                System.out.println("-------------------------------------");
                String word = getColorWord();
                String []colors = new String[i];
                
                for (int a = 0; a<i; a++) {
                    colors[a] = getColorWord();
                    System.out.println(colors[a]);
                }
                
                System.out.println("");
                System.out.println("-------------------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have: ");
                delay(5);
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                
                System.out.println("Please enter the word(s) you saw on a seperate line.");
                String []answers = new String[i];
                
                for (int b = 0; b<answers.length; b++) {
                    answers[b] = sc.nextLine();
                }
                
                int correct = 0;
                for (int l = 0; l<colors.length; l++) {
                    if (answers[l].equals(colors[l])) {
                        correct++;
                    } 
                }
                
                if (correct==colors.length) {
                    System.out.println("You got it! Onto the next level!");
                    i++;
                }
                else {
                    System.out.println("You got it wrong.. Try again!");
                    System.out.print("WORDS: ");
                    for (int m = 0; m<colors.length;m++) {
                        System.out.print(colors[m]+" ");
                    }
                    break;
                }

            }    
        }
        else if(diff == 2){
            int i = 1;
            while (i>=1) {
            System.out.println("-------------------------------------");
            String []colors = new String[i];
            String []words = new String[i];
            
            for (int a = 0; a<i; a++) {
                colors[a] = getColorWord();
                words[a] = getColorWord();
                Colors.println(colors[a], words[a]);
            }
            
            System.out.println("");
            System.out.println("-------------------------------------");
            System.out.println("Memorize the phrase above!");
            System.out.print("You have: ");
            delay(5);
            System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            int chance = (int)(Math.random()*2+1);
            if (chance == 1) {
                System.out.println("Please enter the word(s) you saw on seperate lines.");
                String []answers = new String[i];
                for (int b = 0; b<answers.length; b++) {
                    answers[b] = sc.nextLine();
                }
            
                int correct = 0;
                for (int l = 0; l<colors.length; l++) {
                    if (answers[l].equals(colors[l])) {
                        correct++;
                    } 
                }
            
                if (correct==colors.length) {
                    System.out.println("You got it! Onto the next level!");
                    i++;
                }
                else {
                    System.out.println("You got it wrong.. Try again!");
                    System.out.print("WORDS: ");
                    for (int m = 0; m<colors.length;m++) {
                        System.out.print(colors[m]+" ");
                    }
                    System.exit(0);
                }
            
            }
            else if (chance == 2) {
                System.out.println("Please enter the color(s) of the words you saw on seperate lines.");
                String answers1[] = new String[i];
                 for (int b = 0; b<answers1.length; b++) {
                    answers1[b] = sc.nextLine();
                }
                int correct1 = 0;
                for (int l = 0; l<words.length; l++) {
                    if (answers1[l].equals(words[l])) {
                        correct1++;
                    } 
                }
            
                if (correct1==words.length) {
                    System.out.println("You got it! Onto the next level!");
                    i++;
                }
                else if (correct1!=words.length) {
                    System.out.println("You got it wrong.. Try again!");
                    System.out.print("WORDS: ");
                    for (int m = 0; m<words.length;m++) {
                        System.out.print(words[m]+" ");
                    }
                    System.exit(0);
                }
            }
            
        }          
        }    

        if(diff==3){
            int i = 1;
            while (i>=1) {
                System.out.println("-------------------------------------");
                String []colors = new String[i];
                String []words = new String[i];
                String []backgrounds = new String[i];
            
                for (int a = 0; a<i; a++) {
                    colors[a] = getColorWord();
                    words[a] = getColorWord();
                    backgrounds[a] = getColorWord();
                    Colors.println(colors[a], words[a], backgrounds[a]);
                }
            
                System.out.println("");
                System.out.println("-------------------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have: ");
                delay(5);
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                int chance = (int)(Math.random()*3+1);
                if (chance == 1) {
                    System.out.println("Please enter the word(s) you saw on seperate lines.");
                    String []answers = new String[i];
                    for (int b = 0; b<answers.length; b++) {
                        answers[b] = sc.nextLine();
                    }
            
                    int correct = 0;
                    for (int l = 0; l<colors.length; l++) {
                        if (answers[l].equals(colors[l])) {
                            correct++;
                        } 
                    }
            
                    if (correct==colors.length) {
                        System.out.println("You got it! Onto the next level!");
                        i++;
                    }
                    else {
                        System.out.println("You got it wrong.. Try again!");
                        System.out.print("WORDS: ");
                        for (int m = 0; m<colors.length;m++) {
                            System.out.print(colors[m]+" ");
                        }
                        System.exit(0);
                    }
            
                }
                else if (chance == 2) {
                    System.out.println("Please enter the color(s) of the words you saw on seperate lines.");
                    String answers1[] = new String[i];
                    for (int b = 0; b<answers1.length; b++) {
                        answers1[b] = sc.nextLine();
                    }
                    int correct1 = 0;
                    for (int l = 0; l<words.length; l++) {
                        if (answers1[l].equals(words[l])) {
                            correct1++;
                        } 
                    }
            
                    if (correct1==words.length) {
                        System.out.println("You got it! Onto the next level!");
                        i++;
                    }
                    else if (correct1!=words.length) {
                        System.out.println("You got it wrong.. Try again!");
                        System.out.print("WORDS: ");
                        for (int m = 0; m<words.length;m++) {
                            System.out.print(words[m]+" ");
                        }
                        System.exit(0);
                    }
                }
                else if (chance == 3) {
                    System.out.println("Please enter the background(s) of the words you saw on seperate lines.");
                    String answers1[] = new String[i];
                    for (int b = 0; b<answers1.length; b++) {
                        answers1[b] = sc.nextLine();
                    }
                    int correct1 = 0;
                    for (int l = 0; l<backgrounds.length; l++) {
                        if (answers1[l].equals(backgrounds[l])) {
                            correct1++;
                        } 
                    }
            
                    if (correct1==backgrounds.length) {
                        System.out.println("You got it! Onto the next level!");
                        i++;
                    }
                    else if (correct1!=backgrounds.length) {
                        System.out.println("You got it wrong.. Try again!");
                        System.out.print("WORDS: ");
                        for (int m = 0; m<backgrounds.length;m++) {
                            System.out.print(backgrounds[m]+" ");
                        }
                        System.exit(0);
                    }
                }
            
            }          
            }   
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}
