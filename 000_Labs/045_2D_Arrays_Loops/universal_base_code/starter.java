/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


public class starter {
	

	
    public static void main(String[] args) {
    	
    Scanner sc = new Scanner(System.in);
	System.out.println("How many columns would you like?");
	int columns = sc.nextInt();
	System.out.println("How many rows would you like?");
	int rows = sc.nextInt();
	
        int[][] numbers = new int[rows][columns];
        
        for (i = 0; i < numbers.length; i++) {
        	for (int x = 0; x < numbers[row].length; x++) {
        		numbers[x][i] = (int)(Math.Random * 10) + 1;
        	}
        	
        	
        	
        	
        }


        int total = 0;
        int count = 0;
	//finds average
        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                total += numbers[row][col];
                count++;
            }
        }

        double average = (double) total / count;
        System.out.println("Average of all numbers: " + average);
    }
}

