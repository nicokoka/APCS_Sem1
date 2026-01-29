/*
 *	Author:  NICOLAS RASE
 *  Date: 9/4
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		System.out.println("I love to learn coding remotely."); 
		double answer1 = Math.max (13 - 6 * 11, 30 % 7 * (-2));
		System.out.println(answer1);
		double answer2 = Math.sqrt (3 * 8 + 31 % 7);
		System.out.println(answer2);
		double answer3 = Math.pow (37 / 3, 35 % 21);
		System.out.println(answer3);
		double answerX = Math.pow ( 2,14%3);
		double answerY = Math.sqrt ( 2*6);
		double answerZ = Math.max (answerX,answerY);
		System.out.println(answerZ);
	}
}
