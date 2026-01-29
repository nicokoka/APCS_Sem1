/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

public class starter {

    // public static class Account {
    //     public String owner;
    //     public int accountNumber;
    //     public double balance;
    //     public String status;

    //     public Account(String owner, int accountNumber, double balance, String status) {
    //         this.owner = owner;
    //         this.accountNumber = accountNumber;
    //         this.balance = balance;
    //         this.status = status;
    //     }
    // }

    public static Account gatherInfo() {
        Scanner sc = new Scanner(System.in);
        System.out.println("We are going to make a bank account. Select what information is already known:\n 1. Nothing \n 2. Owner \n 3. Owner and deposit");
        String choice = sc.nextLine().trim().toLowerCase();

        Random rand = new Random();
        int account = rand.nextInt(999);
        String owner = "";
        double balance = 0.0;
        String status = "Inactive";

        
        switch (choice) {
            case "1":
            case "nothing":
                System.out.println("No information provided. Creating an empty account.");
                break;
            case "2":
            case "owner":
                System.out.println("Please enter the owner's name:");
                owner = sc.nextLine().trim();
                System.out.println("Account created for " + owner + " with account number " + account + ".");
                break;
            case "3":
            case "owner and deposit":
                System.out.println("Please enter the owner's name:");
                owner = sc.nextLine().trim();
                System.out.println("Please enter the initial deposit amount:");
                while (true) {
                    try {
                        balance = Double.parseDouble(sc.nextLine().trim());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Try again:");
                    }
                }
                System.out.println("Account created for " + owner + " with account number " + account + " and initial deposit of $" + balance + ".");
                break;
            default:
                System.out.println("Invalid choice.. Creating empty account.");
            
        }

        if (balance > 0) status = "Active";
        sc.close();
        return new Account(owner, account, balance, status);
    }

    public static void printInfo(Account acc) {
        System.out.println("----- Account Info -----");
        System.out.println("Owner: " + (acc.owner == null || acc.owner.isEmpty() ? "unknown" : acc.owner));
        System.out.println("Account Number: " + acc.accountNumber);
        System.out.println("Balance: $" + acc.balance);
        System.out.println("Status: " + acc.status);
        System.out.println("------------------------");
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Bank Account Creator!");
        Account acc = gatherInfo();
        printInfo(acc);
    }

}


