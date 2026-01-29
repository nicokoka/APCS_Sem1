/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		Random random = new Random();

		System.out.println("How many values would you like?");
		int num = sc.nextInt();

		int[] A = new int[num];

		for (int i = 0; i < num; i++) {
    		A[i] = random.nextInt(1, 101);
		}

		System.out.println("ORIGINAL ARRAY:");
		printArray(A);

		mergeSort(A, 0, A.length - 1);

		System.out.println("SORTED ARRAY:");
		printArray(A);

		sc.close();



	}
	
	
	void mergeSort(int A[], int first, int last) {

    if (first >= last) {
        return;
    }

    int mid = (first + last) / 2;

    mergeSort(A, first, mid);

    mergeSort(A, mid + 1, last);

    merge(A, first, mid, last);
}


	void merge(int A[], int first, int mid, int last) {

    int[] temp = new int[last - first + 1];
    int i = first;     
    int j = mid + 1; 
    int k = 0;         

    while (i <= mid && j <= last) {
        if (A[i] <= A[j]) {
            temp[k] = A[i];
            i++;
        } else {
            temp[k] = A[j];
            j++;
        }
        k++;
    }

    while (i <= mid) {
        temp[k] = A[i];
        i++;
        k++;
    }

    while (j <= last) {
        temp[k] = A[j];
        j++;
        k++;
    }

    for (int m = 0; m < temp.length; m++) {
        A[first + m] = temp[m];
    }
}
}
