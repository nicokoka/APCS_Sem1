/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		
		int number1 = (int) (Math.random()*10);
		System.out.println("Your random number between 0 and 9 is: " + number1);
		int number2 = (int) (Math.random()*100+1);
		System.out.println("Your random number between 1 and 100 is: " + number2);
		double number3 = (Math.random() + 2.5);
		System.out.println("Your random number between 2.5 and 3.5 is: " + number3);

		
	}
}
