/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner (System.in);
		
		System.out.print("Please input any interger: ");
		int num1 = sc.nextInt();
		
		System.out.print("Please select another inerger (make sure its bigger than the first one) : ");
		int num2 = sc.nextInt();
		
		while (num1 > num2) {
			System.out.print("Bruh i said make it BIGGER than the first number. do it again : ");
			num2 = sc.nextInt();
		}
		
			System.out.println("Aight good good, Your range of numbers is " + num1 + " to " + num2);
			System.out.println("here are 5 randomly generated integers within that range");
			
			int random1 = (int) (Math.random() * (num2-num1) + num1);
			int random2 = (int) (Math.random() * (num2-num1) + num1);
			int random3 = (int) (Math.random() * (num2-num1) + num1);
			int random4 = (int) (Math.random() * (num2-num1) + num1);
			int random5 = (int) (Math.random() * (num2-num1) + num1);
			
			System.out.println(random1 + ", " + random2 + ", " + random3 + ", " + random4 + ", " + random5);
			
			
			
			
			
		
		
		
	}
}
