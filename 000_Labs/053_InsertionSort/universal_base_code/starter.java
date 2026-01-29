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

        insertionSort(arr);

        System.out.println("AFTER:");
        printArray(arr);

        sc.close();
    }

    public static int[] insertionSort(int[] arr) {

	int inner, outer, key;
	
	for (outer = 1; outer < arr.length; outer++) {
		key = arr[outer];
		inner = outer-1;
		
		while(inner >= 0 && arr[inner] > key) {
			arr[inner+1] = arr[inner];
			inner = inner - 1;
		}
		arr[inner+1] = key;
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
