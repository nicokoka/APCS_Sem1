/*
 *	Author:  
 *  Date: 
*/

import java.io.*;
import java.util.*;
import java.time.*;
import java.time.format.*;

class starter {
	static long startTime = 0;
	static ArrayList<String> arr = new ArrayList<String>();

	public static void main(String args[]) throws InterruptedException {

		Scanner sc = new Scanner(System.in);
		System.out.println("The current time is: " + getTime());
		System.out.println("Welcome to the Typing Speed Test!");
		System.out.println("Please select an option:");
		System.out.println("1. Play Random Sentence");
		System.out.println("2. Play Specific Sentence");
		System.out.println("3. Exit");
		int choice = sc.nextInt();
		int index = 0;
		
		sc.nextLine(); // consume newline

		while (true) {

		switch (choice) {
			case 1:

		countdown();
		startTimer();
				break;
			
			case 2:
			System.out.println("Please enter a number between 0 and 99:");
			index = sc.nextInt();
			sc.nextLine();
			while (true) {
			if(index < 0 || index > 99){
				System.out.println("Invalid number.");
				index = sc.nextInt();
				sc.nextLine();
			} else {
				break;
			}
			
		}
			// prepare to play the specific sentence
			countdown();
			startTimer();
			break;
			case 3:
			System.out.println("Goodbye!");
			sc.close();
			return;
			
			
			default:
				System.out.println("Invalid choice. Please select 1, 2, or 3:");
				choice = sc.nextInt();
				sc.nextLine(); // consume newline
				continue;	
		}
		break;
		}
		
		String sentence;
		if (choice == 2) {
			sentence = getSentence(index);
		} else {
			sentence = getSentence();
		}
		System.out.println("Type the following sentence as fast as you can:");
		System.out.println(sentence);
		String typed = sc.nextLine();
		double time = endTimer();
		int letters = lettersInSentence(sentence);
		int words = wordsInSentence(sentence);
		int errors = compareSentences(sentence, typed);
		double wpm = (words/(time/60.0)) - (errors*2);
		if(wpm < 0) wpm = 0;
		System.out.println("Time: " + time + " seconds");
		System.out.println("Letters: " + letters);
		System.out.println("Words: " + words);
		System.out.println("Errors: " + errors);
		System.out.printf("WPM: %.2f\n", wpm);
		sc.close();
		
	}

		
	}

	// This method returns the local current time as a String
	public static String getTime(){
		LocalTime now = LocalTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("hh:mm:ss a");
        return now.format(format);
	}

	// This method starts a clock that can be used throughout the program
	public static void startTimer(){
		startTime = System.nanoTime();
	}

	// This method stops the timer clock and returns a double of the seconds and milliseconds of the stopwatch
	public static double endTimer() throws InterruptedException{
		long endTime = System.nanoTime();
		long timeSeconds = ((endTime - startTime)/1000000);
		double decSeconds = timeSeconds/1000.0;
		return decSeconds;
	}

	// This method does a 3 second countdown and prints it to the terminal
	public static void countdown(){
		System.out.println("Starting countdown...");
		for (int i = 0; i < 3; i++) {
			System.out.println(3-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
		}
		System.out.println("Go!");
	}

	// This method sets up a list of sentences to be called from. 
	// This should only be called once prior to getting sentences.
	private static void populateArrayList(){
		File f = new File("sentences.txt");
		try(Scanner fsc = new Scanner(f)){
			while(fsc.hasNextLine()){
				arr.add(fsc.nextLine());
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
	}

	// This chooses 1 of the 100 sentences in the list to return.
	public static String getSentence(){
		populateArrayList();
		int rand = (int)(Math.random()*100);
		return arr.get(rand);
	}

	// This returns the same sentence for the same integer given.
	public static String getSentence(int index){
		populateArrayList();
		return arr.get(index%100);
	}

	//  This returns the number of letters, spaces, and punctuations in a sentence.
	public static int lettersInSentence(String sent){
		return sent.length();
	}
	
	// This returns the number of words in a sentence
	public static int wordsInSentence(String sent){
		int spaceCount = 0;
		while(sent.indexOf(" ") > -1){
			spaceCount++;
			sent = sent.substring(sent.indexOf(" ")+1);
		}
		return ++spaceCount;
	}

	// This method does a letter by letter comparison of each word and returns the number of errors.
	public static int compareSentences(String given, String typed){
		int errors = 0;
		while(given.length() > 0 && typed.length() > 0){
			if(!given.substring(0,1).equals(typed.substring(0,1)))
				errors++;
			given = given.substring(1);
			typed = typed.substring(1);
		}
		return errors;
	}

}
}
	