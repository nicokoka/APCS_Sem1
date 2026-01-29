/*
 *	Author:
 *  Date:
 * 	Collaborator: 
*/

import java.util.Scanner;

public class NumberCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter da first integer: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter da second integer: ");
        int num2 = scanner.nextInt();

        if (num1 % 2 == 0) {
            System.out.println(num1 + " is EVEN!!!.");
        } else {
            System.out.println(num1 + " is ODD !?!?!?.");
        }

        if (num2 % 2 == 0) {
            System.out.println(num2 + " is EVEN!!!.");
        } else {
            System.out.println(num2 + " is ODD !?!?!?.");
        }

        boolean divBy3_num1 = (num1 % 3 == 0);
        boolean divBy4_num1 = (num1 % 4 == 0);
        boolean divBy5_num1 = (num1 % 5 == 0);

        if (!divBy3_num1 && !divBy4_num1 && !divBy5_num1) {
            System.out.println(num1 + " is NOT divisible by 3, 4, or 5.");
        } else {
            if (divBy3_num1) {
                System.out.println(num1 + " IS divisible by 3.");
            }
            if (divBy4_num1) {
                System.out.println(num1 + " IS divisible by 4.");
            }
            if (divBy5_num1) {
                System.out.println(num1 + " IS divisible by 5.");
            }
        }

        boolean divBy3_num2 = (num2 % 3 == 0);
        boolean divBy4_num2 = (num2 % 4 == 0);
        boolean divBy5_num2 = (num2 % 5 == 0);

        if (!divBy3_num2 && !divBy4_num2 && !divBy5_num2) {
            System.out.println(num2 + " is NOT divisible by 3, 4, or 5.");
        } else {
            if (divBy3_num2) {
                System.out.println(num2 + " IS divisible by 3.");
            }
            if (divBy4_num2) {
                System.out.println(num2 + " IS divisible by 4.");
            }
            if (divBy5_num2) {
                System.out.println(num2 + " IS divisible by 5.");
            }
        }

    }
}
