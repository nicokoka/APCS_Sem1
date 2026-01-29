/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Please input a number: ");
		double number1 = sc.nextDouble();
		System.out.println("");
		
		System.out.println("Please select your next number: ");
		double number2 = sc.nextDouble();
		
		if (number1 == number2){
			System.out.println("Your numbers ARE the same!");
			System.out.println("");
		}
		
		if (number1 != number2){
			System.out.println("Your numbers are NOT the same!");
			System.out.println("");
		}
		
		
	}
}
