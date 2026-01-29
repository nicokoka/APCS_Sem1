/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {

Scanner sc = new Scanner(System.in);
int myNum = 1;

while (true) {

System.out.println("Try to guess my number, 0-1000");
int guess = sc.nextInt();

if (guess > myNum) {
	System.out.println("Your number was too big. Try again.");
}
else if (guess < myNum) {
System.out.println("Your number was too small. Try again.");
}
else if (guess == myNum) {
	System.out.println("Zang bro you got it.");
	break;
}


}
//Scanner.close();
	}
}
