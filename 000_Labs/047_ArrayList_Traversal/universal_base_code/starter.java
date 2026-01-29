public class exercise31 {

    public static void main(String[] args) {
        
        String[][] array = {
            {"The quick dog eats pizza"},
            {"My lazy cat chases homework"},
            {"Our happy student studies code"},
            {"A curious robot builds dreams"},
            {"The quick robot studies pizza"},
            {"My happy robot dog eats homework"}
        };


	        for (String[] row : array) { 
            for (String word : row) { 
                System.out.print(word + " "); 
            }
            System.out.println(); 
        }
		







}

}