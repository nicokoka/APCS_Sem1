/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Please input a number: ");
		double number1 = sc.nextDouble();
		System.out.println("");
	
		
		if (number1 == 67){
			System.out.println("pack it up bro ur not funny 🥀");
			System.out.println("");
		}
		System.out.println("Peculiar, here are the next five numbers: ");
			System.out.println((number1+1) + ", " + (number1+2) + ", " + (number1+3) + ", " + (number1+4) + ", " + (number1+5) + " !!!");
		
		System.out.println("Here are the next five multiples of " + number1 + ": ");
			System.out.println((number1*2) + ", " + (number1*3) + ", " + (number1*4) + ", " + (number1*5) + ", " + (number1*6) + " !!!");
			
		System.out.println("Here is " + number1 + " divided by 100: ");
			System.out.println(number1 / 100);
			
		System.out.println("Here is " + number1 + " divided by 10: ");
			System.out.println(number1 / 10);
	
		


	}
}
