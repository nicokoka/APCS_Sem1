import java.util.Scanner;
import java.util.Random;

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
        printArray(arr);

        selectionSort(arr);

        System.out.println("AFTER:");
        printArray(arr);

        sc.close();
    }

    public static int[] selectionSort(int[] arr) {
        int outer, inner, min_index;
        for (outer = 0; outer < arr.length - 1; outer++) {
            min_index = outer;
            for (inner = outer + 1; inner < arr.length; inner++) {
                if (arr[inner] < arr[min_index]) {
                    min_index = inner;
                }
            }
            int temp = arr[outer];
            arr[outer] = arr[min_index];
            arr[min_index] = temp;
        }
        return arr;
    }
    
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
