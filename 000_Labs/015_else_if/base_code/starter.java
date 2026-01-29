/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner (System.in);
	
	System.out.print("Enter a number 1-1000 and see if its bigger than mine: ");
	int num1 = sc.nextInt();
	
	int num2 = (int) (Math.random()*1000);
	
	
	if (num1 == num2) {
		System.out.println("woah thats actually like crazy bro how did we get the same number wth");
	}
	
	
	if (num1 < num2) {
		System.out.println("Dang, that's crazy. " + num1 + " is NOT bigger than " + num2 + ", loser.");
	}
	else {
		System.out.println("Woah, " + num1 + " IS actually bigger than " + num2);
	}


	}
}
