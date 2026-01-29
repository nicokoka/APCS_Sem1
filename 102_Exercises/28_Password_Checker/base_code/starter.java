import java.io.*;
import java.util.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords

        String specialThings = "!@#$%^&*";
        int level1 = 0;
        int level2 = 0;
        int level3 = 0;
        int ahhPassword = 0;

        for (String password : passwords) {
            boolean hasSpecialThingamabob = false;
            for (int j = 0; j < specialThings.length(); j++) {
                if (password.indexOf(specialThings.substring(j, j + 1)) >= 0) {
                    hasSpecialThingamabob = true;
                    break;
                }
            }
            
            if (hasSpecialThingamabob && password.length() > 8) {
                level3++;
            } else if (hasSpecialThingamabob) {
                level2++;
            } else if (password.length() > 8) {
                level1++;
            } else {
                ahhPassword++;
            }
        }

        System.out.println("Passwords with 8 or more characters: " + level1);
        System.out.println("Passwords with a special character: " + level2);
        System.out.println("Passwords with both: " + level3);
        System.out.println("Awful Passwords with NONE: " + ahhPassword);

		
	}
}
