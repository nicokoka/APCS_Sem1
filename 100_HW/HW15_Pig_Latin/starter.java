/*
   * Author:
   * Date:
   * Collaborator(s):
*/

import java.util.*;

public class starter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter a sentence:");
        String input = scanner.nextLine();
        System.out.println("Here is your sentence written in pig latin:");
        String pigLatinSentence = "";
        String currentWord = "";

        for (int i = 0; i < input.length(); i++) {
            String dih = String.valueOf(input.charAt(i));

            if (dih.equals(" ")) {
                if (!currentWord.isEmpty()) {
                    pigLatinSentence += toPigLatin(currentWord) + " ";
                    currentWord = "";
                }
            } else {
                currentWord += dih;
            }
        }

        if (!currentWord.isEmpty()) {
            pigLatinSentence += toPigLatin(currentWord);
        }

        System.out.println(pigLatinSentence.trim());
    }

    public static String toPigLatin(String word) {
        if (word.length() == 0) {
            return word;
        }

        String vowels = "aeiouAEIOU";
        String firstLetter = word.substring(0,1);

        if (vowels.indexOf(firstLetter) != -1) {
            return word + "ay";
        }

        return word.substring(1) + "-" + firstLetter + "ay";
    }
}