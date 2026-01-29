/*
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;
import java.util.Random;

// sympathy , chapter , recomendation
class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("The goal of the game is to guess the word with the 2 hints provided.");
		
		//questions = 0,1,2
		int questionAsked = (int) (Math.random()*3);
		String answer0 = "sympathy";
		String answer1 = "chapter";
		String answer2 = "recommendation";

//QUESTION 000000000000000000000000
		
		if (questionAsked == 0) {
    System.out.println("\n Your first hint is: when your friend gets scammed in steal a brainrot, what do you feel for him.");
    String guess = sc.nextLine().toLowerCase();
    if (guess.equals(answer0)) {
        System.out.println("Wow you actually got it. You win nothing. See you next time.");
    } else {
        System.out.println("\n terrible try. Your next hint is: When you feel bad for them, you feel _______.");
        guess = sc.nextLine().toLowerCase();
        if (guess.equals(answer0)) {
            System.out.println("ok NOW you got it, you just needed a lil extra help huh. well congrats ig. come again.");
        } else {
            System.out.println("INCORRECT. you are out of guesses. restart to try again.");
        }
    }
}

//QUESTION 1111111111111111111111111111111111111

if (questionAsked == 1) {
    System.out.println("\n Your first hint is: It’s a part of something bigger… like a piece in a long story.");
    String guess = sc.nextLine().toLowerCase();
    if (guess.equals(answer1)) {
        System.out.println("Wow you actually got it. You win nothing. See you next time.");
    } else {
        System.out.println("\n terrible try. Your next hint is: Books are divided into these, often with numbers or titles at the top.");
        guess = sc.nextLine().toLowerCase();
        if (guess.equals(answer1)) {
            System.out.println("ok NOW you got it, you just needed a lil extra help huh. well congrats ig. come again.");
        } else {
            System.out.println("INCORRECT. you are out of guesses. restart to try again.");
        }
    }
}

//QUESTION 22222222222222222222222

if (questionAsked == 2) {
    System.out.println("\n Your first hint is: It’s something people give when they want to help guide your choices.");
    String guess = sc.nextLine().toLowerCase();
    if (guess.equals(answer2)) {
        System.out.println("Wow you actually got it. You win nothing. See you next time.");
    } else {
        System.out.println("\n terrible try. Your next hint is: Before watching a show or applying for a job, you might ask someone for this.");
        guess = sc.nextLine().toLowerCase();
        if (guess.equals(answer2)) {
            System.out.println("ok NOW you got it, you just needed a lil extra help huh. well congrats ig. come again.");
        } else {
            System.out.println("INCORRECT. you are out of guesses. restart to try again.");
        }
    }
}




		
		
		
	
	}
}
