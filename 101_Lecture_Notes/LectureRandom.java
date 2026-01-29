/*
    Lecture note example - Random!!
*/

class LectureRandom{
    public static void main(String args[]) {
   
    double num1 = Math.random()*5;
    System.out.println(num1);
    
    double num2 = Math.random()*20 + 15;
    System.out.println(num2);
    
    double num3 = Math.random()*10001 + 5234;
    System.out.println(num3);
    
    int a = (int)(Math.random()*(80-30)+30);
    int b = (int)(Math.random()*(140-90)+90);
    int c = (int)(Math.random()*(a-b)+b);
    System.out.println(c);
    
	}
}
