/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user*/
			System.out.println("Please enter a word");
			String word = sc.nextLine();
			/*
			2. Create a 2D String array with a size of 5 larger than the word size in both directions*/
			String [][] arr = new String[word.length()+5][word.length()+5];
			
					String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
    		 };
    		 
    		 int choice = (int)(Math.random()*3+1);
    		 //1 = vertical, 2 = horizontal, 3 = diagonal
    		 
    		 int posY = (int)(Math.random()*arr.length);
    		 int posX = (int)(Math.random()*arr[0].length);
    		 
    		 arr[posY][posX] = word.substring(0,1);
    		 
    		 for (int r = 0; r<arr.length; r++) {
    		 	for (int c = 0; c<arr[0].length; c++) {
    		 		int x = (int)(Math.random()*letters.length);
    		 		arr[r][c] = letters[x];
    		 	}
    		 }
    		 
    		 if (choice == 1) {
    		 		if (posY+word.length()<arr.length) {
    		 			for (int c = posX; c-1>posX; c--) {
    		 				for (int r = posY+1; r<arr.length; r++) {
    		 					int x = 1;
    		 					if (x+1<word.length()) {
    		 						arr[r][c] = word.substring(x,x+1);
    		 					}
    		 					else if (x==word.length()-1) {
    		 						arr[r][c] = word.substring(x);
    		 						break;
    		 					}
    		 					x++;
    		 				}
    		 			}
    		 		}
    		 		else {
    		 			arr[posY][posX] = "a";
    		 			posY = (int)(Math.random()*arr.length);
    					posX = (int)(Math.random()*arr[0].length);
    					arr[posY][posX] = word.substring(0,1);
    		 		}
    		 }
    		 
    		 else if (choice == 2) {
    		 		if (posX+word.length()<arr[0].length) {
    		 			for (int r = posY; r-1>posY; r--) {
    		 				for (int c = posX+1; c<word.length(); c++) {
    		 					int x = 1;
    		 					if (x+1<word.length()) {
    		 						arr[r][c] = word.substring(x,x+1);
    		 					}
    		 					else if (x==word.length()-1) {
    		 						arr[r][c] = word.substring(x);
    		 					}
    		 					x++;
    		 				}
    		 			}
    		 		}
    		 		else {
    		 			arr[posY][posX] = "a";
    		 			posY = (int)(Math.random()*arr.length);
    					posX = (int)(Math.random()*arr[0].length);
    					arr[posY][posX] = word.substring(0,1);
    		 		}
    		 }
    		 else {
    		 	if (posX+word.length()<arr[0].length && posY+word.length()<arr.length) {
    		 		for (int r = posY+1; r<arr.length; r++) {
    		 			for (int c = posX+1; c<arr[0].length; c++) {
    		 				int x = 1;
    		 				if (x+1<word.length()) {
    		 					arr[r][c] = word.substring(x, x+1);
    		 				}
    		 				else if (x ==word.length()-1) {
    		 					arr[r][c] = word.substring(x);
    		 				}
    		 				x++;
    		 			}
    		 		}
    		 	}
    		 	else if (posX-word.length()<arr[0].length && posY+word.length()<arr.length) {
    				for (int r = posY+1; r<arr.length; r++) {
    					for (int c = posX+1; c>=0; c--) {
    						int x = 1;
    						if (x+1<word.length()) {
    							arr[r][c] = word.substring(x, x+1);
    						}
    						else if (x==word.length()-1) {
    							arr[r][c] = word.substring(x);
    						}
    						x++;
    					}
    				}
    		 	}
    		 	else {
    		 		arr[posY][posX] = "a";
    		 		posY = (int)(Math.random()*arr.length);
    				posX = (int)(Math.random()*arr[0].length);
    				arr[posY][posX] = word.substring(0,1);
    		 	}
    		 }
    		 
    		 for (int r = 0; r<arr.length; r++) {
    		 	for (int c = 0; c<arr[0].length; c++) {
    		 		System.out.print(arr[r][c]+" ");
    		 	}
    		 	System.out.println();
    		 }
    	

			/*
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			
				
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
			*/
		
	}
}
