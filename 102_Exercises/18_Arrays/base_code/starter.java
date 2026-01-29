/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		 int [] array = new int[15];
		 int i = 0;
		 int num = 3;
		 while (i<array.length) {
		 	array[i] = num; 
		 	System.out.println(num);
		 	i++;
		 	num = num+3;
		 }
		 int [] array2 = new int [15];
		 i = 0;
		 num = 1000;
		 while (i<array2.length) {
		 	array2[i] = num;
		 	System.out.println(num);
		 	num--;
		 	i++;
		 }
	}
}
