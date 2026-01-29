import pkg.*;
import java.util.*;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        System.out.println("How many values would you like?");
        int num = sc.nextInt();

        int[] arr = new int[num];
        for (int i = 0; i < arr.length; i++) {
 
            arr[i] = random.nextInt(1, 101);
        }

        System.out.println("BEFORE:");
        for (int x : arr) {
            System.out.print (x + ", ");
        }
        System.out.println();

        bubbleSort(arr); 

        System.out.println("AFTER:");
        for (int x : arr) {
            System.out.print (x + ", ");
        }
        System.out.println();
    }

    public static int[] bubbleSort(int[] arr) {
        for (int outer = 0; outer < arr.length - 1; outer++) {
            for(int inner = 0; inner < arr.length - outer - 1; inner++) {
                if (arr[inner] > arr[inner+1]) {
                    int temp = arr[inner];
                    arr[inner] = arr[inner+1];
                    arr[inner+1] = temp;
                }
            }
        }

        return arr;
    }
}
