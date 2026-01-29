/*
	Author: 
	Date: 
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

public class starter {
	public static void main(String[] args){
		// Create 4 Spidermen as requested
		Spiderman s1 = new Spiderman("AIKAYPE", 160, "NICO"); 
		Spiderman s2 = new Spiderman("Tobey Maguire", 48, "Green Goblin");
		Spiderman s3 = new Spiderman("Andrew Garfield", 40, "Electro");
		Spiderman s4 = new Spiderman("Tom Holland", 27, "The Vulture");

		// Print details to verify
		Spiderman.printSpider(s1);
		Spiderman.printSpider(s2);
		Spiderman.printSpider(s3);
		Spiderman.printSpider(s4);
		
		System.out.println("");
		s1.fight();
	s1.printArt();
	}

	
}
