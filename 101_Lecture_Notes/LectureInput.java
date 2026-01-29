/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        
        double RV = 1775;
        double SC = 2665;
        double XK = 3550;
        double ABH = 4350;
        System.out.println("yo gang welcom to the valorant shop 🌹🔋");
        System.out.println("Here is your daily items: 🏪");
        System.out.println("1. Reaver Vandal 👻: $VP " + RV);
        System.out.println("2. Spectrum Classic 🎶: $VP " + SC);
        System.out.println("3. Xenohunter Knife 🔪: $VP " + XK);
        System.out.println("4. Araxys Bio Harvester 👾: $VP " + ABH);
        System.out.println();
        
        
        System.out.println("What is the username for the order?");
        String name = sc.nextLine();
        System.out.println();
        
        System.out.println("Would you like to purchase the item: Reaver Vandal? Type 1 if yes, 0 if no.");
        int quantityRV = sc.nextInt();
        System.out.println("Would you like to purchase the item: Spectrum classic? Type 1 if yes, 0 if no.");
        int quantitySC = sc.nextInt();
        System.out.println("Would you like to purchase the item: Xenohunter Knife? Type 1 if yes, 0 if no.");
        int quantityXK = sc.nextInt();
        System.out.println("Would you like to purchase the item: Araxys Bio Harvester? Type 1 if yes, 0 if no");
        int quantityABH = sc.nextInt();
        
        double total1 = RV * quantityRV;
        double total2 = SC * quantitySC;
        double total3 = XK * quantityXK;
        double total4 = ABH * quantityABH;
        double currentTotal = total1 + total2 + total3+ total4;
        System.out.println("Your current total is: $VP " + currentTotal);
        
        System.out.println("What percent would you like to tip?");
        double tipPercent = sc.nextDouble();
        double tip = currentTotal * (tipPercent/100);
        double grandTotal = currentTotal + tip;
        
        System.out.println("🤑💲💸" + name + "'s " + "Receipt: 🤑💲💸");
        System.out.println(quantityRV + " x Reaver Vandal = $VP " + total1);
        System.out.println(quantitySC + " x Spectrum Classic = $VP " + total2);
        System.out.println(quantityXK + " x Xenohunter Knife = $VP " + total3);
        System.out.println(quantityABH + " x Araxys Bio Harvester = $VP " + total4);
        
        System.out.println("----------------");
        System.out.println("Grand Total = $VP " + grandTotal);
        System.out.println("----------------");
        System.out.println("Thank you for wasting your money on our virtual item!");
        
        
	}
}
