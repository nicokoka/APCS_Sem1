/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		
	Scanner sc = new Scanner(System.in);
	ArrayList <String> arr = new ArrayList<>();
	System.out.println("Hello to the cookie store. How many cookies would you like?");
	int num = sc.nextInt;


	for (i = 0; i < num; i++) {
		System.out.println("What would you like your first cookie to be?");
		String cookie = sc.nextLine();
		arr.add(i, cookie);
	
	}


	System.out.println("Here is your list of " + num + " cookies: ");
	
        for (String name : arr) {
            System.out.println(name);
        }

	}
}
