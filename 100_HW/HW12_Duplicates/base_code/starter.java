/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

public class starter {
    public static void main(String[] args) {
        int[] abc = new int[20];

        //populates array
        for (int i = 0; i < abc.length; i++) {
            abc[i] = (int)(Math.random() * 10) + 1;
        }

        System.out.println("Array: " + Arrays.toString(abc));

        int targetNum = (int)(Math.random() * 10) + 1;
        System.out.println("Target number: " + targetNum);

        // duplicate counter
        int duplicates = 0;
        for (int i = 0; i < abc.length; i++) {
            if (abc[i] == targetNum) {
                duplicates++;
            }
        }

        // store index
        int[] indexNums = new int[duplicates];
        int index = 0;
        for (int i = 0; i < abc.length; i++) {
            if (abc[i] == targetNum) {
                indexNums[index] = i;
                index++;
            }
        }

        // printing loops
        
        System.out.println("Total duplicates: " + duplicates);
        
        if (duplicates > 0) {
            System.out.println("Indexes of duplicates: " + Arrays.toString(indexNums));
        } else {
            System.out.println("No duplicates of " + targetNum + " found.");
        }

        

        // find consecutives
        boolean foundConsecutive = false;
        for (int i = 0; i < abc.length - 1; i++) {
            if (abc[i] == abc[i + 1]) {
                System.out.println("Consecutive " + abc[i] + " found at indexes " + i + " and " + (i + 1));
                foundConsecutive = true;
            }
        }

        if (!foundConsecutive) {
            System.out.println("No consecutive equal numbers found.");
        }
    }
}

