/*
 * This code is abdolutely FOOLPROOF! try breaking it i dare you.
 * I also sacrificed my physics and math periods today to write this code so it better work.
*/

import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        //character selection
        System.out.println("What is your name: ");
        String name = sc.nextLine();

        System.out.println("What is your title? (ex. King of Frogs) : ");
        String title = sc.nextLine();

        //role selection
        String role = "";
        boolean validRole = false;

       
        while (!validRole) {
           
            System.out.println("Would you like to be a Sentinel, Duelist, Controller, or Initiator? : ");
            role = sc.nextLine().toLowerCase();

            if (role.equals("sentinel") || role.equals("duelist") || role.equals("controller") || role.equals("initiator")) {
                validRole = true;
            } else {
                System.out.println("I said pick one of the 4 roles. Try again.");
            }
        }

        System.out.println("");
        System.out.println("Oh you picked " + role + ". How interesting!");
        System.out.println("You have 20 points to assign to any of these skills: Strength, Speed, Intelligence, and Rizz.");
        System.out.println("");

        //skill point selection
        int pointsAvailable = 20;
        int strength = 0;
        int speed = 0;
        int intelligence = 0;
        int rizz = 0;
        boolean checkIfStated = false;    

        //strength
        while (true) {
            System.out.println("Strength (1-10). You have " + pointsAvailable + " points left:");
            if (sc.hasNextInt()) {
                strength = sc.nextInt();
                if (strength < 1 || strength > 10) {
                    System.out.println("Please enter a number between 1 and 10.");
                } else if (strength > pointsAvailable) {
                    System.out.println("bruh you don't have enough points left for that. Try again.");
                } else {
                    pointsAvailable -= strength;
                    break;
                }
            } else {
                System.out.println("That is NOT a number lil bro. Try again.");
                sc.next(); 
            }
        }

        System.out.println("Great. You now have " + pointsAvailable + " points left to spend.");

        //speed
        while (true) {
            System.out.println("");
            System.out.println("Speed (1-10). You have " + pointsAvailable + " points left:");
            if (sc.hasNextInt()) {
                speed = sc.nextInt();
              
                if (speed < 1 || speed > 10) {
                    System.out.println("Please enter a number between 1 and 10.");
                } else if (speed > pointsAvailable) {
                    System.out.println("You don't have enough points left for that lil homie. Try again.");
                } else {
                    pointsAvailable -= speed;
                    break;
                }
            } else {
                System.out.println("That is NOT a number lil homie. Try again.");
                sc.next();
            }
         
        }

        System.out.println("Interesting choice. You now have " + pointsAvailable + " points left to spend.");

        //intelligence
        while (true) {
            if (pointsAvailable == 0) {
                System.out.println("Oops. Looks like you have no points left over. Unlucky.");
                checkIfStated = true;
                break;
            }
            else {
                System.out.println("");
                System.out.println("Intelligence (1-10). You have " + pointsAvailable + " points left:");
            }
            if (sc.hasNextInt()) {
                intelligence = sc.nextInt();
                if (intelligence < 1 || intelligence > 10) {
                    System.out.println("Please enter a number between 1 and 10.");
                } else if (intelligence > pointsAvailable) {
                    System.out.println("You don't have enough points left for that buddy. Try again.");
                } else {
                    pointsAvailable -= intelligence;
                    break;
                }
            } else {
                System.out.println("BRO PUT A NUMBER.");
                sc.next();
            }
        }
        if (pointsAvailable != 0) {
        System.out.println("Ok sure. You now have " + pointsAvailable + " points left to spend.");
        }

        //rizz
        while (true) {
            if (pointsAvailable == 0) {
                if (checkIfStated) {
                    break;
                }
                else {
                System.out.println("Oops. Looks like you have no points left over. Unlucky.");
                break;
                }
            }
            else {
                System.out.println("");
                System.out.println("Rizz (1-10). You have " + pointsAvailable + " points left:");
            }
            if (sc.hasNextInt()) {
                rizz = sc.nextInt();
                if (rizz < 1 || rizz > 10) {
                    System.out.println("I said enter a number between 1 and 10.");
                } else if (rizz > pointsAvailable) {
                    System.out.println("You don't have enough points left for that. Try again.");
                } else {
                    pointsAvailable -= rizz;
                    break;
                }
            } else {
                System.out.println("im finna crash out on you if you dont put a flipping number. try. again.");
                sc.next();
            }
        }
        //ending
        System.out.println("---------------------------------------------------");
        System.out.println("\nYou are " + name + ", the " + title);
        System.out.println("You are a " + role + " with the following stats: ");
        System.out.println("Strength: " + strength);
        System.out.println("Speed: " + speed);
        System.out.println("Intelligence: " + intelligence);
        System.out.println("Rizz: " + rizz);
        System.out.println("Points left unspent: " + pointsAvailable);
        System.out.println("Goodluck in your ranked games.");
    }
}
