/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}
	
	public static void main(String args[]) {
		String name1 = randName();
		String name2 = randName();
		String name3 = randName();
		String name4 = randName();
		String name5 = randName();
		String name6 = randName();
		String name7 = randName();
		PooleDwarf first = new PooleDwarf(name1, (int)(Math.random()*100+1));
		PooleDwarf second = new PooleDwarf(name2, (int)(Math.random()*100+1));
		PooleDwarf third = new PooleDwarf(name3, (int)(Math.random()*100+1));
		PooleDwarf fourth = new PooleDwarf(name4, (int)(Math.random()*100+1));
		PooleDwarf fifth = new PooleDwarf(name5, (int)(Math.random()*100+1));
		PooleDwarf sixth = new PooleDwarf(name6, (int)(Math.random()*100+1));
		PooleDwarf seventh = new PooleDwarf(name7, (int)(Math.random()*100+1));
		int duplicate = 1;
		first.setName(name1);
		
		if (first.isSameName(name2)==true) {
			duplicate++;
		}
		if (first.isSameName(name3)==true) {
			duplicate++;
		}
		if (first.isSameName(name4)==true) {
			duplicate++;
		}
		if (first.isSameName(name5)==true) {
			duplicate++;
		}
		if (first.isSameName(name6)==true) {
			duplicate++;
		}
		if (first.isSameName(name7)==true) {
			duplicate++;
		}

		if (duplicate!=0) {
			System.out.println("There were "+duplicate+" duplicates");
			System.out.println("The name that was a duplicate was "+first.getName());
		}	
		else if (duplicate==0) {
			System.out.println("There were no duplicates");
		}
	}
	
}
