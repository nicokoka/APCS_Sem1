import java.util.Scanner;

class starter {
	public static void main(String args[]) {

Scanner sc = new Scanner(System.in);
System.out.println("What be yer name?");
String name = sc.nextLine().trim().toLowerCase();

System.out.println("Hello " + name + "!");
System.out.println("Pick a nummer");
int number = sc.nextInt();

System.out.println("Here is " + name + " written " + number + " times:");
for (int i = 0; i < number; i++) {
	System.out.println(name);
}
	}
}
