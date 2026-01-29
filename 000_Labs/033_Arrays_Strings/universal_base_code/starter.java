/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		String [] songLyrics = new String [10];
		songLyrics[0] = "Sometimes it feels like it's a dream";
		songLyrics[1] = "Everything is not as it seems";
		songLyrics[2] = "If only I could find a pair of glasses";
		songLyrics[3] = "To help me see the ones who truly be";
		songLyrics[4] = "They live and we sleep";
		songLyrics[5] = "Pray my days will never hit one";
		songLyrics[6] = "Take me far away from the sun";
		songLyrics[7] = "If only I could find my way through space-time";
		songLyrics[8] = "Back to when I was happy being me";
		songLyrics[9] = "They live and we-";
		int num = 0;
		while (num<songLyrics.length) {
			System.out.println(songLyrics[num]);
			num++;
			
		}

		
	}
}
