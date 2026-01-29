package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		// What's the actors name?
	int age;			// What's the age of the actor?
	String villain;		// Who's the arch nemesis of this Spiderman?

	// Create constructors for each combination of actor/age/villain. Use the defaults above if not an input parameter.
	// Default constructor! 				Actor - Unknown, Age - 0, Villain - Unknown
	// String Actor constructor! 			Age - 0, Villain Unknown 
	// int Age constructor! 				Actor - Unknown, Villain Unknown
	// String Actor, int Age constructor! 	Villain Unknown
	// String Actor, int Age, String Villain constructor!		
	
	// ---------------------------------------
	// ---------------------------------------
	// Create accessor and mutator methods for actor, age, and villain (6 total methods)
	// Ex: getAge and setAge

	// Default constructor
	public Spiderman(){
		this.actor = "Unknown";
		this.age = 0;
		this.villain = "Unknown";
	}

	// String actor constructor
	public Spiderman(String actor){
		this.actor = actor;
		this.age = 0;
		this.villain = "Unknown";
	}

	// int age constructor
	public Spiderman(int age){
		this.actor = "Unknown";
		this.age = age;
		this.villain = "Unknown";
	}

	// String actor, int age constructor
	public Spiderman(String actor, int age){
		this.actor = actor;
		this.age = age;
		this.villain = "Unknown";
	}

	// String actor, int age, String villain constructor
	public Spiderman(String actor, int age, String villain){
		this.actor = actor;
		this.age = age;
		this.villain = villain;
	}

	// Accessors (getters)
	public String getActor(){
		return this.actor;
	}

	public int getAge(){
		return this.age;
	}

	public String getVillain(){
		return this.villain;
	}

	// Mutators
	public void setActor(String actor){
		this.actor = actor;
	}

	public void setAge(int age){
		this.age = age;
	}

	public void setVillain(String villain){
		this.villain = villain;
	}
	


	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){				// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
	
	
	public static void printSpider(Spiderman s){
		System.out.println("Actor: " + s.getActor() + ", Age: " + s.getAge() + ", Villain: " + s.getVillain());
	}
	
	
}




