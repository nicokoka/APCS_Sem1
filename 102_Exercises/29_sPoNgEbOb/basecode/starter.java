/*
 * Author:
 * Date:
*/

import java.util.*;
public class starter {

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String sentance = scanner.nextLine().toLowerCase();
    String result = "";
    boolean lowercase = true;
    for (int i = 0; i < sentance.length(); i++) {
        String character = sentance.substring(i, i+1);
        if (character.equals(" ")) {
            result += character;
            lowercase = true;
        } else if (lowercase) {
            result += character.toLowerCase();
            lowercase = false;
        } else {
            result += character.toUpperCase();
            lowercase = true;
        }
    
}

    System.out.println(result);






}

}