/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("give word: ");
		String word = sc.nextLine().toLowerCase().trim();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println("----------Crossword Puzzle----------");
        int size = word.length() + 5;
        int row;
        int col;
        
        /* Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/

        String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"};

		String[][] puzzle = new String[size][size];
		for(int r = 0; r < size; r++) {
			for(int c = 0; c < size; c++) {
				puzzle[r][c] = " ";
			}
		}

		int direction = (int) (Math.random()*3);
		
		if (direction == 0) {
			row = (int) (Math.random()*6);
			col = (int) (Math.random()*6);
			
			for(int i = 0; i < word.length(); i++) {
				puzzle[row][col + i] = word.substring(i, i + 1);
			}
		} else if (direction == 1) {
			row = (int) (Math.random()*6);
			col = (int) (Math.random()*6);
			
			for(int i = 0; i < word.length(); i++) {
				puzzle[row + i][col] = word.substring(i, i + 1);
		}
		
		
		} else {
			row = (int) (Math.random()*6);
			col = (int) (Math.random()*6);
			
			for(int i = 0; i < word.length(); i++) {
				puzzle[row + i][col + i] = word.substring(i, i + 1);
				
			}
		}
		
		
		for(int r = 0; r < size; r++){
            for(int c = 0; c < size; c++){
                if(puzzle[r][c].equals(" ")){
                    puzzle[r][c] = letters[(int)(Math.random()*letters.length)];
                }
            }
        }
        
        
        
        for(int r = 0; r < size; r++){
            for(int c = 0; c < size; c++){
                System.out.print(puzzle[r][c] + " ");
            }
            System.out.println();
        }
	
	
}



}